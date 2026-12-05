// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g86(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Type inference failed for: r9v0, types: [ka4] */
    /* JADX WARN: Type inference failed for: r9v2, types: [uz0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        SQLiteCursor sQLiteCursor;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        TLRPC.WebPage webPage;
        byte b = 8;
        byte b2 = 6;
        byte b3 = 5;
        ka4 ka4Var = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                u86 u86Var = (u86) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i2 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                td9 td9Var = u86Var.j1;
                ArrayList arrayList2 = u86Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = u86Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i3));
                }
                u86Var.z2 = false;
                u86Var.A2.b(u86Var.e2 + 4);
                int i4 = 0;
                while (true) {
                    if (i4 >= td9Var.getChildCount()) {
                        i = 0;
                    } else if (td9Var.getChildAt(i4) instanceof s86) {
                        i = td9Var.getChildAt(i4).getTop();
                    } else {
                        i4++;
                    }
                }
                u86Var.s1();
                if (u86Var.c2 >= 0 && i != 0) {
                    ((g96) td9Var.getLayoutManager()).g1(u86Var.c2 + 1, i);
                }
                if (u86Var.D2 == null) {
                    u86Var.D2 = u86.a1(u86Var.Y1, u86Var.a);
                }
                int max = Math.max(arrayList3.size(), u86Var.D2.e);
                r86 r86Var = u86Var.o2;
                if (r86Var != null) {
                    r86Var.j(max, false);
                    u86Var.o2.setBagePosition(max / u86Var.D2.f);
                    r86 r86Var2 = u86Var.o2;
                    r86Var2.I = true;
                    r86Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                ie6 ie6Var = (ie6) this.c;
                int i5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (ie6Var.w) {
                    return;
                }
                if (!ie6Var.F && i5 == ie6Var.E) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(ie6Var.E))) {
                            ie6Var.v();
                        } else {
                            ie6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        kh7.s1(ie6Var.e).k4(groupcall.users, false);
                        kh7.s1(ie6Var.e).d4(groupcall.chats, false);
                        ie6Var.s = groupcall.call;
                        rt7.f(ie6Var.e).k(rt7.H2, Long.valueOf(ie6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            ef4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            pl.e3(new ge6(ie6Var, b2));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            pl.e3(new ge6(ie6Var, (byte) 7));
                        }
                    }
                }
                if (ie6Var.I) {
                    Runnable runnable = ie6Var.J;
                    if (runnable != null) {
                        pl.r(runnable);
                    }
                    ge6 ge6Var = new ge6(ie6Var, b);
                    ie6Var.J = ge6Var;
                    pl.f3(ge6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((ag6) this.c).f((xf6) this.d, null, true, this.b, (re7) this.e);
                return;
            case 3:
                sw6 sw6Var = (sw6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i6 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = sw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i6);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = sw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 4:
                a47 a47Var = (a47) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i7 = this.b;
                aha ahaVar = (aha) this.e;
                z17 z17Var = a47Var.b;
                z17Var.F0();
                f17 O = z17Var.O(iBinder);
                qu2 qu2Var = O != null ? (qu2) ((ct) z17Var.c).get(O) : null;
                r9 = qu2Var != null ? qu2Var.b : 0;
                if (r9 != 0) {
                    synchronized (r9.c) {
                        dfa dfaVar = (dfa) ((ct) r9.d).remove(Integer.valueOf(i7));
                        if (dfaVar != null) {
                            if (dfaVar.r.getClass() == aha.class) {
                                dfaVar.l(ahaVar);
                            } else {
                                qnd.f("SequencedFutureManager", "Type mismatch, expected " + dfaVar.r.getClass() + ", but was " + aha.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                a47 a47Var2 = (a47) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                w37 w37Var = (w37) this.e;
                int i8 = this.b;
                f17 O2 = a47Var2.b.O(iBinder2);
                if (O2 != null) {
                    w37Var.a(O2, i8);
                    return;
                }
                return;
            case 6:
                ((kh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((kh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((kh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((kh7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                kh7 kh7Var = (kh7) this.c;
                lm6 lm6Var = (lm6) this.d;
                lm6 lm6Var2 = (lm6) this.e;
                int i9 = this.b;
                kh7Var.O1 = false;
                if (lm6Var == null && lm6Var2 == null) {
                    kh7Var.P1 = 0;
                    kh7Var.Q1 = null;
                    kh7Var.R1 = null;
                    return;
                }
                kh7Var.P1 = i9;
                kh7Var.Q1 = lm6Var;
                kh7Var.R1 = lm6Var2;
                if (kh7Var.S1 != null) {
                    Utilities.d.a(kh7Var.S1);
                    kh7Var.S1 = null;
                }
                if (kh7Var.G(false)) {
                    return;
                }
                kh7Var.S1 = new ye7(kh7Var, b);
                Utilities.d.c(kh7Var.S1, Math.abs(kh7Var.getConnectionsManager().getCurrentTime() - kh7Var.P1) * 1000);
                return;
            case 11:
                kh7 kh7Var2 = (kh7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i10 = this.b;
                ng7 ng7Var = (ng7) this.e;
                if (!(tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    ng7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                kh7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                kh7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = kh7Var2.f0;
                ng7 ng7Var2 = new ng7();
                ng7Var2.a = false;
                ng7Var2.b = System.currentTimeMillis();
                ng7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i10, ng7Var2);
                kh7Var2.getNotificationCenter().k(rt7.E5, Integer.valueOf(i10));
                return;
            case 12:
                ak7 ak7Var = (ak7) this.c;
                int i11 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    ak7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i11).stepThis().dispose();
                    sQLiteCursor = ak7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
                    try {
                        try {
                            if (sQLiteCursor.next()) {
                                try {
                                    byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    tLObject = null;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    tLObject = readInt32 == 911761060 ? TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false) : TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                    try {
                                        try {
                                            byteBufferValue.reuse();
                                        } catch (Exception e3) {
                                            e = e3;
                                            try {
                                                ak7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                ak7Var.p(e, true);
                                                requestDelegate.run(tLObject, null);
                                                if (sQLiteCursor != null) {
                                                    sQLiteCursor.dispose();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        sQLiteCursor.dispose();
                                        requestDelegate.run(tLObject, null);
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        requestDelegate.run(tLObject, null);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            }
                            tLObject = null;
                            sQLiteCursor.dispose();
                            requestDelegate.run(tLObject, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        tLObject = null;
                        requestDelegate.run(tLObject, null);
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor = null;
                    tLObject = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                    tLObject = null;
                }
            case 13:
                ((lr7) this.c).e1((TLObject) this.d, (hr7) this.e, this.b);
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i12 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof bub)) {
                    notificationsCustomSettingsActivity.q0(true);
                    return;
                }
                String M0 = ag6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i12 >= 0 && i12 < arrayList4.size()) {
                    ((yv7) arrayList4.get(i12)).f = M0;
                }
                ((bub) view).c(ag6.M0(2131743210, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                pw0 pw0Var = (pw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i13 = this.b;
                bx7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (pw0Var != null) {
                    boolean z = pw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    pw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i13).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 16:
                pya pyaVar = (pya) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str4 = (String) this.e;
                int i14 = this.b;
                pyaVar.run();
                pz7.w(tL_starGiftUnique, ag6.a0(null, null, 2131749465, str4));
                String str5 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                pl.f3(new vw1(i14, 0, 0L, str5, false), pz7.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str6 = (String) this.e;
                int i15 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = ag6.M0(2131747319, null);
                alertDialog$Builder.a.U = ag6.M0(2131747320, null);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new nn((Object) passkeysActivity, (Object) passkey, (Object) str6, i15, (byte) 6));
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i16 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                yjc yjcVar = (yjc) this.e;
                qd qdVar = new qd(3, null, context);
                qdVar.q(500L);
                qdVar.setOnCancelListener(new pq2(i16, ConnectionsManager.getInstance(i16).sendRequestTyped(registerpasskey, new qc(r11 ? (byte) 1 : (byte) 0), new xe7(qdVar, yjcVar, b2)), yjcVar, b4));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                or5 or5Var = (or5) this.d;
                int i17 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        ja4 ja4Var = new ja4(a.b);
                        ja4Var.g(0);
                        ja4Var.f(0);
                        ja4Var.b = false;
                        ka4Var = ja4Var.a();
                        if (ka4Var.c.k()) {
                            oo3 oo3Var = new oo3((byte) 4);
                            Bitmap bitmap = or5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            oo3Var.d = bitmap;
                            pd0 pd0Var = (pd0) oo3Var.b;
                            pd0Var.a = width;
                            pd0Var.b = height;
                            pd0Var.c = i17;
                            pl.e3(new dw6((Object) photoViewer, (Object) str7, ka4Var.h(oo3Var).size() != 0, (byte) 13));
                        } else {
                            if (e21.a) {
                                ef4.d("face detection is not operational");
                            }
                            pl.e3(new bc8(photoViewer, or5Var, str7, b3));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r9.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    ef4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                ka4Var.d();
                return;
            case 20:
                di8 di8Var = (di8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                lm6 lm6Var3 = (lm6) this.e;
                c41.v(di8Var.S2.E, null, frameLayout, lm6Var3.m(), lm6Var3.m() == 1 ? ((TLRPC.Dialog) lm6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                rj.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((z69) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                z69 z69Var = (z69) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i18 = this.b;
                z69Var.W4 = false;
                if (z69Var.X4 == null) {
                    z69Var.X4 = bitmap2;
                    z69Var.Y4 = iArr2;
                    z69Var.Z4 = i18;
                    return;
                }
                return;
            case 24:
                u79 u79Var = (u79) this.c;
                ArrayList arrayList5 = u79Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str8 = (String) this.e;
                int i19 = this.b;
                int i20 = u79Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    t79 c = u79Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        t79 t79Var = new t79();
                        t79Var.a = message.quick_reply_shortcut_id;
                        t79Var.d = message.id;
                        e97 e97Var = new e97(i20, message, false, true);
                        t79Var.e = e97Var;
                        e97Var.r0(false);
                        if (str8 != null) {
                            t79Var.b = str8;
                            u79Var.a(str8);
                        }
                        t79Var.e.l(i19, str8);
                        t79Var.f = 1;
                        arrayList5.add(t79Var);
                        for (int i21 = 0; i21 < arrayList5.size(); i21++) {
                            ((t79) arrayList5.get(i21)).c = i21;
                        }
                        ak7 a0 = ak7.a0(i20);
                        a0.a.b(new qy8(a0, t79Var, (byte) 17));
                        rt7.f(i20).k(rt7.H1, new Object[0]);
                    } else {
                        int i22 = c.d;
                        int i23 = message.id;
                        if (i22 == i23) {
                            c.d = i23;
                            e97 e97Var2 = new e97(i20, message, false, true);
                            c.e = e97Var2;
                            e97Var2.r0(false);
                            u79Var.l();
                            rt7.f(i20).k(rt7.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            u79Var.l();
                            rt7.f(i20).k(rt7.H1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i19 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    ak7.a0(i20).l1(arrayList6, true, true, false, os3.q(i20).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = nic.h(i20).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new e97(i20, message, true, true));
                    kh7.s1(i20).A5(5, e8, arrayList7);
                    return;
                }
                return;
            case 25:
                g3a.c(((g3a) this.c).getContext(), this.b, ((d3a) this.d).a.g(), (hvb) this.e);
                return;
            case 26:
                p4a p4aVar = (p4a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i24 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                p4aVar.getMessagesStorage().d2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                pl.e3(new a69(p4aVar, message2, i24, b3));
                return;
            case 27:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                xu0 xu0Var = (xu0) this.d;
                int i25 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    xu0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    ija.b(i25, user, userFull, xu0Var);
                    return;
                }
            case 28:
                sja sjaVar = (sja) this.c;
                oja ojaVar = (oja) this.e;
                int i26 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = sjaVar.c;
                boolean z2 = ojaVar != null;
                sjaVar.d = z2;
                if (!z2 || i26 < 0 || i26 >= arrayList9.size()) {
                    sjaVar.i = arrayList8;
                } else {
                    sjaVar.a++;
                    ((rja) arrayList9.get(i26)).c++;
                    sjaVar.g.edit().putInt(io9.j(i26, "score"), ((rja) arrayList9.get(i26)).c).putInt("scoreall", sjaVar.a).apply();
                    sjaVar.i = null;
                }
                sjaVar.e.a(ojaVar);
                return;
            default:
                nla nlaVar = (nla) this.c;
                int i27 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str9 = (String) this.e;
                HashMap hashMap = nlaVar.w;
                if (i27 != nlaVar.E) {
                    return;
                }
                nlaVar.y = 0;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    kh7.s1(nlaVar.c).k4(webpagepreview.users, false);
                    kh7.s1(nlaVar.c).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str9, webPage);
                            nlaVar.x = webPage;
                            nla.a(nlaVar.a[0], webPage, str9);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            nlaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            nlaVar.x = null;
                            if (nlaVar.b != 0) {
                                nlaVar.b = (byte) 0;
                                mla mlaVar = nlaVar.I;
                                if (mlaVar != null) {
                                    ((wi3) mlaVar).h(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                webPage = null;
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                }
        }
    }

    public /* synthetic */ g86(sja sjaVar, oja ojaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = sjaVar;
        this.e = ojaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ g86(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ g86(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ g86(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
