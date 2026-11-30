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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d66 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d66(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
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
    /* JADX WARN: Type inference failed for: r9v0, types: [v84] */
    /* JADX WARN: Type inference failed for: r9v2, types: [wy0] */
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
        v84 v84Var = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                s66 s66Var = (s66) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i2 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                ra9 ra9Var = s66Var.n1;
                ArrayList arrayList2 = s66Var.v2;
                arrayList2.clear();
                ArrayList arrayList3 = s66Var.u2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i3));
                }
                s66Var.D2 = false;
                s66Var.E2.b(s66Var.i2 + 4);
                int i4 = 0;
                while (true) {
                    if (i4 >= ra9Var.getChildCount()) {
                        i = 0;
                    } else if (ra9Var.getChildAt(i4) instanceof q66) {
                        i = ra9Var.getChildAt(i4).getTop();
                    } else {
                        i4++;
                    }
                }
                s66Var.y1();
                if (s66Var.g2 >= 0 && i != 0) {
                    ((e76) ra9Var.getLayoutManager()).g1(s66Var.g2 + 1, i);
                }
                if (s66Var.H2 == null) {
                    s66Var.H2 = s66.g1(s66Var.c2, s66Var.a);
                }
                int max = Math.max(arrayList3.size(), s66Var.H2.e);
                p66 p66Var = s66Var.s2;
                if (p66Var != null) {
                    p66Var.j(max, false);
                    s66Var.s2.setBagePosition(max / s66Var.H2.f);
                    p66 p66Var2 = s66Var.s2;
                    p66Var2.I = true;
                    p66Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                fc6 fc6Var = (fc6) this.c;
                int i5 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (fc6Var.w) {
                    return;
                }
                if (!fc6Var.F && i5 == fc6Var.E) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(fc6Var.E))) {
                            fc6Var.v();
                        } else {
                            fc6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        ef7.s1(fc6Var.e).j4(groupcall.users, false);
                        ef7.s1(fc6Var.e).c4(groupcall.chats, false);
                        fc6Var.s = groupcall.call;
                        lq7.f(fc6Var.e).k(lq7.F2, Long.valueOf(fc6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            ed4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            hl.d3(new dc6(fc6Var, b2));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            hl.d3(new dc6(fc6Var, b));
                        }
                    }
                }
                if (fc6Var.I) {
                    Runnable runnable = fc6Var.J;
                    if (runnable != null) {
                        hl.r(runnable);
                    }
                    dc6 dc6Var = new dc6(fc6Var, (byte) 8);
                    fc6Var.J = dc6Var;
                    hl.e3(dc6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((xd6) this.c).f((ud6) this.d, null, true, this.b, (jc7) this.e);
                return;
            case 3:
                qu6 qu6Var = (qu6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i6 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = qu6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = qu6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 4:
                x17 x17Var = (x17) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i7 = this.b;
                zda zdaVar = (zda) this.e;
                wz6 wz6Var = x17Var.b;
                wz6Var.B0();
                cz6 M = wz6Var.M(iBinder);
                et2 et2Var = M != null ? (et2) ((ps) wz6Var.c).get(M) : null;
                r9 = et2Var != null ? et2Var.b : 0;
                if (r9 != 0) {
                    synchronized (r9.c) {
                        cca ccaVar = (cca) ((ps) r9.d).remove(Integer.valueOf(i7));
                        if (ccaVar != null) {
                            if (ccaVar.r.getClass() == zda.class) {
                                ccaVar.l(zdaVar);
                            } else {
                                xjd.f("SequencedFutureManager", "Type mismatch, expected " + ccaVar.r.getClass() + ", but was " + zda.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                x17 x17Var2 = (x17) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                t17 t17Var = (t17) this.e;
                int i8 = this.b;
                cz6 M2 = x17Var2.b.M(iBinder2);
                if (M2 != null) {
                    t17Var.a(M2, i8);
                    return;
                }
                return;
            case 6:
                ((ef7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((ef7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((ef7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((ef7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                ef7 ef7Var = (ef7) this.c;
                ik6 ik6Var = (ik6) this.d;
                ik6 ik6Var2 = (ik6) this.e;
                int i9 = this.b;
                ef7Var.M1 = false;
                if (ik6Var == null && ik6Var2 == null) {
                    ef7Var.N1 = 0;
                    ef7Var.O1 = null;
                    ef7Var.P1 = null;
                    return;
                }
                ef7Var.N1 = i9;
                ef7Var.O1 = ik6Var;
                ef7Var.P1 = ik6Var2;
                if (ef7Var.Q1 != null) {
                    Utilities.d.a(ef7Var.Q1);
                    ef7Var.Q1 = null;
                }
                if (ef7Var.G(false)) {
                    return;
                }
                ef7Var.Q1 = new zc7(ef7Var, b);
                Utilities.d.d(ef7Var.Q1, Math.abs(ef7Var.getConnectionsManager().getCurrentTime() - ef7Var.N1) * 1000);
                return;
            case 11:
                ef7 ef7Var2 = (ef7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i10 = this.b;
                he7 he7Var = (he7) this.e;
                if (!(tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    he7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                ef7Var2.c4(tL_chatlists_chatlistUpdates.chats, false);
                ef7Var2.j4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = ef7Var2.d0;
                he7 he7Var2 = new he7();
                he7Var2.a = false;
                he7Var2.b = System.currentTimeMillis();
                he7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i10, he7Var2);
                ef7Var2.getNotificationCenter().k(lq7.C5, Integer.valueOf(i10));
                return;
            case 12:
                uh7 uh7Var = (uh7) this.c;
                int i11 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    uh7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i11).stepThis().dispose();
                    sQLiteCursor = uh7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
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
                                                uh7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                uh7Var.p(e, true);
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
                if (!(view instanceof oqb)) {
                    notificationsCustomSettingsActivity.p0(true);
                    return;
                }
                String M0 = xd6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i12 >= 0 && i12 < arrayList4.size()) {
                    ((ts7) arrayList4.get(i12)).f = M0;
                }
                ((oqb) view).c(xd6.M0(2131743261, "Vibrate"), M0, true, true);
                return;
            case 14:
                boolean[] zArr = (boolean[]) this.c;
                rv0 rv0Var = (rv0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i13 = this.b;
                xt7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (rv0Var != null) {
                    boolean z = rv0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    rv0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i13).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 15:
                dva dvaVar = (dva) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str4 = (String) this.e;
                int i14 = this.b;
                dvaVar.run();
                lw7.v(tL_starGiftUnique, xd6.a0(null, null, 2131749465, str4));
                String str5 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                hl.e3(new wv1(i14, 0, 0L, str5, false), lw7.b[0]);
                return;
            case 16:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str6 = (String) this.e;
                int i15 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = xd6.M0(2131747364, null);
                alertDialog$Builder.a.U = xd6.M0(2131747365, null);
                alertDialog$Builder.j(xd6.M0(2131751555, null), new an((Object) passkeysActivity, (Object) passkey, (Object) str6, i15, (byte) 6));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 17:
                Context context = (Context) this.c;
                int i16 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                ggc ggcVar = (ggc) this.e;
                id idVar = new id(3, null, context);
                idVar.q(500L);
                idVar.setOnCancelListener(new ip2(i16, ConnectionsManager.getInstance(i16).sendRequestTyped(registerpasskey, new ic(r11 ? (byte) 1 : (byte) 0), new sc7(idVar, ggcVar, b2)), ggcVar, b4));
                return;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                pp5 pp5Var = (pp5) this.d;
                int i17 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        u84 u84Var = new u84(a.b);
                        u84Var.g(0);
                        u84Var.f(0);
                        u84Var.b = false;
                        v84Var = u84Var.a();
                        if (v84Var.c.k()) {
                            cn3 cn3Var = new cn3((byte) 4);
                            Bitmap bitmap = pp5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            cn3Var.d = bitmap;
                            rc0 rc0Var = (rc0) cn3Var.b;
                            rc0Var.a = width;
                            rc0Var.b = height;
                            rc0Var.c = i17;
                            hl.d3(new bu6((Object) photoViewer, (Object) str7, v84Var.h(cn3Var).size() != 0, (byte) 13));
                        } else {
                            if (g11.a) {
                                ed4.d("face detection is not operational");
                            }
                            hl.d3(new h98(photoViewer, pp5Var, str7, b3));
                        }
                    } catch (Exception e7) {
                        ed4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    v84Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r9.d();
                    }
                    throw th4;
                }
            case 19:
                bf8 bf8Var = (bf8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                ik6 ik6Var3 = (ik6) this.e;
                e31.v(bf8Var.W2.E, null, frameLayout, ik6Var3.m(), ik6Var3.m() == 1 ? ((TLRPC.Dialog) ik6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 20:
                jj.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 21:
                ((v39) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 22:
                v39 v39Var = (v39) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i18 = this.b;
                v39Var.W4 = false;
                if (v39Var.X4 == null) {
                    v39Var.X4 = bitmap2;
                    v39Var.Y4 = iArr2;
                    v39Var.Z4 = i18;
                    return;
                }
                return;
            case 23:
                p49 p49Var = (p49) this.c;
                ArrayList arrayList5 = p49Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str8 = (String) this.e;
                int i19 = this.b;
                int i20 = p49Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    o49 c = p49Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        o49 o49Var = new o49();
                        o49Var.a = message.quick_reply_shortcut_id;
                        o49Var.d = message.id;
                        a77 a77Var = new a77(i20, message, false, true);
                        o49Var.e = a77Var;
                        a77Var.r0(false);
                        if (str8 != null) {
                            o49Var.b = str8;
                            p49Var.a(str8);
                        }
                        o49Var.e.l(i19, str8);
                        o49Var.f = 1;
                        arrayList5.add(o49Var);
                        for (int i21 = 0; i21 < arrayList5.size(); i21++) {
                            ((o49) arrayList5.get(i21)).c = i21;
                        }
                        uh7 a0 = uh7.a0(i20);
                        a0.a.c(new c39(a0, o49Var, b2));
                        lq7.f(i20).k(lq7.F1, new Object[0]);
                    } else {
                        int i22 = c.d;
                        int i23 = message.id;
                        if (i22 == i23) {
                            c.d = i23;
                            a77 a77Var2 = new a77(i20, message, false, true);
                            c.e = a77Var2;
                            a77Var2.r0(false);
                            p49Var.l();
                            lq7.f(i20).k(lq7.F1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            p49Var.l();
                            lq7.f(i20).k(lq7.F1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i19 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    uh7.a0(i20).k1(arrayList6, true, true, false, yq3.q(i20).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = wec.h(i20).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new a77(i20, message, true, true));
                    ef7.s1(i20).z5(5, e8, arrayList7);
                    return;
                }
                return;
            case 24:
                g0a.c(((g0a) this.c).getContext(), this.b, ((d0a) this.d).a.g(), (trb) this.e);
                return;
            case 25:
                o1a o1aVar = (o1a) this.c;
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
                o1aVar.getMessagesStorage().c2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                hl.d3(new o69(o1aVar, message2, i24, b3));
                return;
            case 26:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                yt0 yt0Var = (yt0) this.d;
                int i25 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    yt0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    hga.b(i25, user, userFull, yt0Var);
                    return;
                }
            case 27:
                qga qgaVar = (qga) this.c;
                mga mgaVar = (mga) this.e;
                int i26 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = qgaVar.c;
                boolean z2 = mgaVar != null;
                qgaVar.d = z2;
                if (!z2 || i26 < 0 || i26 >= arrayList9.size()) {
                    qgaVar.i = arrayList8;
                } else {
                    qgaVar.a++;
                    ((pga) arrayList9.get(i26)).c++;
                    qgaVar.g.edit().putInt(jl9.j(i26, "score"), ((pga) arrayList9.get(i26)).c).putInt("scoreall", qgaVar.a).apply();
                    qgaVar.i = null;
                }
                qgaVar.e.a(mgaVar);
                return;
            case 28:
                lia liaVar = (lia) this.c;
                int i27 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str9 = (String) this.e;
                HashMap hashMap = liaVar.w;
                if (i27 != liaVar.E) {
                    return;
                }
                liaVar.y = 0;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    ef7.s1(liaVar.c).j4(webpagepreview.users, false);
                    ef7.s1(liaVar.c).c4(webpagepreview.chats, false);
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
                            liaVar.x = webPage;
                            lia.a(liaVar.a[0], webPage, str9);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            liaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            liaVar.x = null;
                            if (liaVar.b != 0) {
                                liaVar.b = (byte) 0;
                                kia kiaVar = liaVar.I;
                                if (kiaVar != null) {
                                    ((jh3) kiaVar).f(0);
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
                jj.c0(this.b, (TLRPC.TL_error) this.d, ((yma) this.c).y1, (TLRPC.TL_messages_editMessage) this.e, new Object[0]);
                return;
        }
    }

    public /* synthetic */ d66(qga qgaVar, mga mgaVar, int i, ArrayList arrayList) {
        this.a = (byte) 27;
        this.c = qgaVar;
        this.e = mgaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ d66(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ d66(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ d66(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
