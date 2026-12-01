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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b76(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 20;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Type inference failed for: r9v0, types: [r94] */
    /* JADX WARN: Type inference failed for: r9v2, types: [hz0] */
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
        byte b = 7;
        byte b2 = 6;
        byte b3 = 4;
        byte b4 = 3;
        r94 r94Var = null;
        byte b5 = 1;
        switch (this.a) {
            case 0:
                p76 p76Var = (p76) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i2 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                tb9 tb9Var = p76Var.j1;
                ArrayList arrayList2 = p76Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = p76Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i3));
                }
                p76Var.z2 = false;
                p76Var.A2.b(p76Var.e2 + 4);
                int i4 = 0;
                while (true) {
                    if (i4 >= tb9Var.getChildCount()) {
                        i = 0;
                    } else if (tb9Var.getChildAt(i4) instanceof n76) {
                        i = tb9Var.getChildAt(i4).getTop();
                    } else {
                        i4++;
                    }
                }
                p76Var.s1();
                if (p76Var.c2 >= 0 && i != 0) {
                    ((b86) tb9Var.getLayoutManager()).g1(p76Var.c2 + 1, i);
                }
                if (p76Var.D2 == null) {
                    p76Var.D2 = p76.a1(p76Var.Y1, p76Var.a);
                }
                int max = Math.max(arrayList3.size(), p76Var.D2.e);
                m76 m76Var = p76Var.o2;
                if (m76Var != null) {
                    m76Var.j(max, false);
                    p76Var.o2.setBagePosition(max / p76Var.D2.f);
                    m76 m76Var2 = p76Var.o2;
                    m76Var2.I = true;
                    m76Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                dd6 dd6Var = (dd6) this.c;
                int i5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (dd6Var.w) {
                    return;
                }
                if (!dd6Var.F && i5 == dd6Var.E) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(dd6Var.E))) {
                            dd6Var.v();
                        } else {
                            dd6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        fg7.s1(dd6Var.e).j4(groupcall.users, false);
                        fg7.s1(dd6Var.e).c4(groupcall.chats, false);
                        dd6Var.s = groupcall.call;
                        nr7.f(dd6Var.e).k(nr7.F2, Long.valueOf(dd6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            ae4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            gl.d3(new bd6(dd6Var, b2));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            gl.d3(new bd6(dd6Var, b));
                        }
                    }
                }
                if (dd6Var.I) {
                    Runnable runnable = dd6Var.J;
                    if (runnable != null) {
                        gl.r(runnable);
                    }
                    bd6 bd6Var = new bd6(dd6Var, (byte) 8);
                    dd6Var.J = bd6Var;
                    gl.e3(bd6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((ve6) this.c).f((se6) this.d, null, true, this.b, (kd7) this.e);
                return;
            case 3:
                ov6 ov6Var = (ov6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i6 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = ov6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = ov6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 4:
                w27 w27Var = (w27) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i7 = this.b;
                dfa dfaVar = (dfa) this.e;
                v07 v07Var = w27Var.b;
                v07Var.F0();
                b07 O = v07Var.O(iBinder);
                xt2 xt2Var = O != null ? (xt2) ((os) v07Var.c).get(O) : null;
                r9 = xt2Var != null ? xt2Var.b : 0;
                if (r9 != 0) {
                    synchronized (r9.c) {
                        gda gdaVar = (gda) ((os) r9.d).remove(Integer.valueOf(i7));
                        if (gdaVar != null) {
                            if (gdaVar.r.getClass() == dfa.class) {
                                gdaVar.l(dfaVar);
                            } else {
                                ald.f("SequencedFutureManager", "Type mismatch, expected " + gdaVar.r.getClass() + ", but was " + dfa.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                w27 w27Var2 = (w27) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                s27 s27Var = (s27) this.e;
                int i8 = this.b;
                b07 O2 = w27Var2.b.O(iBinder2);
                if (O2 != null) {
                    s27Var.a(O2, i8);
                    return;
                }
                return;
            case 6:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((fg7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                fg7 fg7Var = (fg7) this.c;
                gl6 gl6Var = (gl6) this.d;
                gl6 gl6Var2 = (gl6) this.e;
                int i9 = this.b;
                fg7Var.M1 = false;
                if (gl6Var == null && gl6Var2 == null) {
                    fg7Var.N1 = 0;
                    fg7Var.O1 = null;
                    fg7Var.P1 = null;
                    return;
                }
                fg7Var.N1 = i9;
                fg7Var.O1 = gl6Var;
                fg7Var.P1 = gl6Var2;
                if (fg7Var.Q1 != null) {
                    Utilities.d.a(fg7Var.Q1);
                    fg7Var.Q1 = null;
                }
                if (fg7Var.G(false)) {
                    return;
                }
                fg7Var.Q1 = new ae7(fg7Var, b);
                Utilities.d.d(fg7Var.Q1, Math.abs(fg7Var.getConnectionsManager().getCurrentTime() - fg7Var.N1) * 1000);
                return;
            case 11:
                fg7 fg7Var2 = (fg7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i10 = this.b;
                if7 if7Var = (if7) this.e;
                if (!(tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    if7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                fg7Var2.c4(tL_chatlists_chatlistUpdates.chats, false);
                fg7Var2.j4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = fg7Var2.d0;
                if7 if7Var2 = new if7();
                if7Var2.a = false;
                if7Var2.b = System.currentTimeMillis();
                if7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i10, if7Var2);
                fg7Var2.getNotificationCenter().k(nr7.C5, Integer.valueOf(i10));
                return;
            case 12:
                vi7 vi7Var = (vi7) this.c;
                int i11 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    vi7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i11).stepThis().dispose();
                    sQLiteCursor = vi7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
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
                                                vi7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                vi7Var.p(e, true);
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
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i12 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof trb)) {
                    notificationsCustomSettingsActivity.p0(true);
                    return;
                }
                String M0 = ve6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i12 >= 0 && i12 < arrayList4.size()) {
                    ((xt7) arrayList4.get(i12)).f = M0;
                }
                ((trb) view).c(ve6.M0(2131743261, "Vibrate"), M0, true, true);
                return;
            case 14:
                boolean[] zArr = (boolean[]) this.c;
                cw0 cw0Var = (cw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i13 = this.b;
                bv7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (cw0Var != null) {
                    boolean z = cw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    cw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i13).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 15:
                hwa hwaVar = (hwa) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str4 = (String) this.e;
                int i14 = this.b;
                hwaVar.run();
                px7.v(tL_starGiftUnique, ve6.a0(null, null, 2131749465, str4));
                String str5 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                gl.e3(new iw1(i14, 0, 0L, str5, false), px7.b[0]);
                return;
            case 16:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str6 = (String) this.e;
                int i15 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = ve6.M0(2131747364, null);
                alertDialog$Builder.a.U = ve6.M0(2131747365, null);
                alertDialog$Builder.j(ve6.M0(2131751555, null), new zm((Object) passkeysActivity, (Object) passkey, (Object) str6, i15, (byte) 6));
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 17:
                Context context = (Context) this.c;
                int i16 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                lhc lhcVar = (lhc) this.e;
                hd hdVar = new hd(3, null, context);
                hdVar.q(500L);
                hdVar.setOnCancelListener(new bq2(i16, ConnectionsManager.getInstance(i16).sendRequestTyped(registerpasskey, new hc(r11 ? (byte) 1 : (byte) 0), new td7(hdVar, lhcVar, b2)), lhcVar, b5));
                return;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                mq5 mq5Var = (mq5) this.d;
                int i17 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        q94 q94Var = new q94(a.b);
                        q94Var.g(0);
                        q94Var.f(0);
                        q94Var.b = false;
                        r94Var = q94Var.a();
                        if (r94Var.c.k()) {
                            vn3 vn3Var = new vn3((byte) 4);
                            Bitmap bitmap = mq5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            vn3Var.d = bitmap;
                            bd0 bd0Var = (bd0) vn3Var.b;
                            bd0Var.a = width;
                            bd0Var.b = height;
                            bd0Var.c = i17;
                            gl.d3(new zu6((Object) photoViewer, (Object) str7, r94Var.h(vn3Var).size() != 0, (byte) 13));
                        } else {
                            if (r11.a) {
                                ae4.d("face detection is not operational");
                            }
                            gl.d3(new pa8(photoViewer, mq5Var, str7, b4));
                        }
                    } catch (Exception e7) {
                        ae4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    r94Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r9.d();
                    }
                    throw th4;
                }
            case 19:
                fg8 fg8Var = (fg8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                gl6 gl6Var3 = (gl6) this.e;
                p31.v(fg8Var.S2.E, null, frameLayout, gl6Var3.m(), gl6Var3.m() == 1 ? ((TLRPC.Dialog) gl6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 20:
                ij.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 21:
                ((x49) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 22:
                x49 x49Var = (x49) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i18 = this.b;
                x49Var.W4 = false;
                if (x49Var.X4 == null) {
                    x49Var.X4 = bitmap2;
                    x49Var.Y4 = iArr2;
                    x49Var.Z4 = i18;
                    return;
                }
                return;
            case 23:
                r59 r59Var = (r59) this.c;
                ArrayList arrayList5 = r59Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str8 = (String) this.e;
                int i19 = this.b;
                int i20 = r59Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    q59 c = r59Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        q59 q59Var = new q59();
                        q59Var.a = message.quick_reply_shortcut_id;
                        q59Var.d = message.id;
                        a87 a87Var = new a87(i20, message, false, true);
                        q59Var.e = a87Var;
                        a87Var.r0(false);
                        if (str8 != null) {
                            q59Var.b = str8;
                            r59Var.a(str8);
                        }
                        q59Var.e.l(i19, str8);
                        q59Var.f = 1;
                        arrayList5.add(q59Var);
                        for (int i21 = 0; i21 < arrayList5.size(); i21++) {
                            ((q59) arrayList5.get(i21)).c = i21;
                        }
                        vi7 a0 = vi7.a0(i20);
                        a0.a.c(new f49(a0, q59Var, b2));
                        nr7.f(i20).k(nr7.F1, new Object[0]);
                    } else {
                        int i22 = c.d;
                        int i23 = message.id;
                        if (i22 == i23) {
                            c.d = i23;
                            a87 a87Var2 = new a87(i20, message, false, true);
                            c.e = a87Var2;
                            a87Var2.r0(false);
                            r59Var.l();
                            nr7.f(i20).k(nr7.F1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            r59Var.l();
                            nr7.f(i20).k(nr7.F1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i19 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    vi7.a0(i20).k1(arrayList6, true, true, false, tr3.q(i20).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = bgc.h(i20).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new a87(i20, message, true, true));
                    fg7.s1(i20).z5(5, e8, arrayList7);
                    return;
                }
                return;
            case 24:
                j1a.c(((j1a) this.c).getContext(), this.b, ((g1a) this.d).a.g(), (ysb) this.e);
                return;
            case 25:
                q2a q2aVar = (q2a) this.c;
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
                q2aVar.getMessagesStorage().c2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                gl.d3(new q79(q2aVar, message2, i24, b3));
                return;
            case 26:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                ku0 ku0Var = (ku0) this.d;
                int i25 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    ku0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    lha.b(i25, user, userFull, ku0Var);
                    return;
                }
            case 27:
                uha uhaVar = (uha) this.c;
                qha qhaVar = (qha) this.e;
                int i26 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = uhaVar.c;
                boolean z2 = qhaVar != null;
                uhaVar.d = z2;
                if (!z2 || i26 < 0 || i26 >= arrayList9.size()) {
                    uhaVar.i = arrayList8;
                } else {
                    uhaVar.a++;
                    ((tha) arrayList9.get(i26)).c++;
                    uhaVar.g.edit().putInt(mm9.j(i26, "score"), ((tha) arrayList9.get(i26)).c).putInt("scoreall", uhaVar.a).apply();
                    uhaVar.i = null;
                }
                uhaVar.e.a(qhaVar);
                return;
            case 28:
                qja qjaVar = (qja) this.c;
                int i27 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str9 = (String) this.e;
                HashMap hashMap = qjaVar.w;
                if (i27 != qjaVar.E) {
                    return;
                }
                qjaVar.y = 0;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    fg7.s1(qjaVar.c).j4(webpagepreview.users, false);
                    fg7.s1(qjaVar.c).c4(webpagepreview.chats, false);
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
                            qjaVar.x = webPage;
                            qja.a(qjaVar.a[0], webPage, str9);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            qjaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            qjaVar.x = null;
                            if (qjaVar.b != 0) {
                                qjaVar.b = (byte) 0;
                                pja pjaVar = qjaVar.I;
                                if (pjaVar != null) {
                                    ((di3) pjaVar).f(0);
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
            default:
                ij.c0(this.b, (TLRPC.TL_error) this.d, ((eoa) this.c).y1, (TLRPC.TL_messages_editMessage) this.e, new Object[0]);
                return;
        }
    }

    public /* synthetic */ b76(uha uhaVar, qha qhaVar, int i, ArrayList arrayList) {
        this.a = (byte) 27;
        this.c = uhaVar;
        this.e = qhaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ b76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ b76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ b76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
