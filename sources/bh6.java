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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_account_registerPasskey;
import org.telegram.tlgen.TLMethod_feed_setInterestCategories;
import org.telegram.tlgen.TLMethod_messages_declineUrlAuth;
import org.telegram.tlgen.TLMethod_messages_getHistory;
import org.telegram.tlgen.TLMethod_messages_getPeerDialogs;
import org.telegram.tlgen.TLMethod_messages_getReplies;
import org.telegram.tlgen.TLMethod_messages_getSavedHistory;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bh6(int i, TLRPC.TL_error tL_error, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        tw0 tw0Var = (tw0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            tw0Var.a(Boolean.FALSE, "cancelled");
        } else {
            mua.b(this.b, user, userFull, tw0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x067f  */
    /* JADX WARN: Type inference failed for: r9v0, types: [xf4] */
    /* JADX WARN: Type inference failed for: r9v2, types: [r11] */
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
        boolean z;
        byte b = 6;
        byte b2 = 7;
        xf4 xf4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ph6 ph6Var = (ph6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                un9 un9Var = ph6Var.m1;
                ArrayList arrayList2 = ph6Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = ph6Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i4));
                }
                ph6Var.C2 = false;
                ph6Var.D2.b(ph6Var.h2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= un9Var.getChildCount()) {
                        i = 0;
                    } else if (un9Var.getChildAt(i5) instanceof nh6) {
                        i = un9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                ph6Var.t1();
                if (ph6Var.f2 >= 0 && i != 0) {
                    ((bi6) un9Var.getLayoutManager()).g1(ph6Var.f2 + 1, i);
                }
                if (ph6Var.G2 == null) {
                    ph6Var.G2 = ph6.b1(ph6Var.b2, ph6Var.a);
                }
                int max = Math.max(arrayList3.size(), ph6Var.G2.b);
                mh6 mh6Var = ph6Var.r2;
                if (mh6Var != null) {
                    mh6Var.j(max, false);
                    ph6Var.r2.setBagePosition(max / ph6Var.G2.c);
                    mh6 mh6Var2 = ph6Var.r2;
                    mh6Var2.L = true;
                    mh6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                cn6 cn6Var = (cn6) this.c;
                int i6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (cn6Var.w) {
                    return;
                }
                if (!cn6Var.I && i6 == cn6Var.H) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(cn6Var.H))) {
                            cn6Var.v();
                        } else {
                            cn6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        cq7.w1(cn6Var.e).p4(groupcall.users, false);
                        cq7.w1(cn6Var.e).i4(groupcall.chats, false);
                        cn6Var.s = groupcall.call;
                        v28.f(cn6Var.e).k(v28.H2, Long.valueOf(cn6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            rk4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            cn.g3(new an6(cn6Var, b));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            cn.g3(new an6(cn6Var, b2));
                        }
                    }
                }
                if (cn6Var.L) {
                    Runnable runnable = cn6Var.M;
                    if (runnable != null) {
                        cn.r(runnable);
                    }
                    an6 an6Var = new an6(cn6Var, (byte) 8);
                    cn6Var.M = an6Var;
                    cn.h3(an6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((uo6) this.c).f((ro6) this.d, null, true, this.b, (jn7) this.e);
                return;
            case 3:
                i57 i57Var = (i57) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = i57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i7);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = i57Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 4:
                nc7 nc7Var = (nc7) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                csa csaVar = (csa) this.e;
                ma7 ma7Var = nc7Var.b;
                ma7Var.J0();
                s97 R = ma7Var.R(iBinder);
                rx2 rx2Var = R != null ? (rx2) ((ru) ma7Var.c).get(R) : null;
                r9 = rx2Var != null ? rx2Var.b : 0;
                if (r9 != 0) {
                    synchronized (r9.c) {
                        aqa aqaVar = (aqa) ((ru) r9.d).remove(Integer.valueOf(i8));
                        if (aqaVar != null) {
                            if (aqaVar.r.getClass() == csa.class) {
                                aqaVar.l(csaVar);
                            } else {
                                b2e.g("SequencedFutureManager", "Type mismatch, expected " + aqaVar.r.getClass() + ", but was " + csa.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                nc7 nc7Var2 = (nc7) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                jc7 jc7Var = (jc7) this.e;
                int i9 = this.b;
                s97 R2 = nc7Var2.b.R(iBinder2);
                if (R2 != null) {
                    jc7Var.a(R2, i9);
                    return;
                }
                return;
            case 6:
                ((cq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((cq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((cq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((cq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                cq7 cq7Var = (cq7) this.c;
                jv6 jv6Var = (jv6) this.d;
                jv6 jv6Var2 = (jv6) this.e;
                int i10 = this.b;
                cq7Var.R1 = false;
                if (jv6Var == null && jv6Var2 == null) {
                    cq7Var.S1 = 0;
                    cq7Var.T1 = null;
                    cq7Var.U1 = null;
                    return;
                }
                cq7Var.S1 = i10;
                cq7Var.T1 = jv6Var;
                cq7Var.U1 = jv6Var2;
                if (cq7Var.V1 != null) {
                    Utilities.d.a(cq7Var.V1);
                    cq7Var.V1 = null;
                }
                if (cq7Var.G(false)) {
                    return;
                }
                cq7Var.V1 = new on7(cq7Var, b);
                Utilities.d.c(cq7Var.V1, Math.abs(cq7Var.getConnectionsManager().getCurrentTime() - cq7Var.S1) * 1000);
                return;
            case 11:
                cq7 cq7Var2 = (cq7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i11 = this.b;
                ep7 ep7Var = (ep7) this.e;
                if (!(tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    ep7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                cq7Var2.i4(tL_chatlists_chatlistUpdates.chats, false);
                cq7Var2.p4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = cq7Var2.i0;
                ep7 ep7Var2 = new ep7();
                ep7Var2.a = false;
                ep7Var2.b = System.currentTimeMillis();
                ep7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i11, ep7Var2);
                cq7Var2.getNotificationCenter().k(v28.I5, Integer.valueOf(i11));
                return;
            case 12:
                qs7 qs7Var = (qs7) this.c;
                int i12 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    qs7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i12).stepThis().dispose();
                    sQLiteCursor = qs7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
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
                                                qs7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                qs7Var.p(e, true);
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
                TLObject tLObject4 = (TLObject) this.c;
                int i13 = this.b;
                TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = (TLMethod_feed_setInterestCategories) this.d;
                k18 k18Var = (k18) this.e;
                boolean z2 = tLObject4 instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList4 = tLMethod_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = g18.f(i13);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        g18.e(i13).r(i13);
                    }
                }
                k18Var.a(Boolean.valueOf(z2));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i14 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof u5c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    return;
                }
                String M0 = uo6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i14 >= 0 && i14 < arrayList5.size()) {
                    ((c58) arrayList5.get(i14)).f = M0;
                }
                ((u5c) view).c(uo6.M0(2131743063, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                ly0 ly0Var = (ly0) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                int i15 = this.b;
                f68.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (ly0Var != null) {
                    boolean z3 = ly0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    ly0Var.v("oauth_result_failed", jSONObject);
                }
                if (tLMethod_messages_requestUrlAuth == null || TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                    return;
                }
                TLMethod_messages_declineUrlAuth tLMethod_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
                tLMethod_messages_declineUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i15).sendRequest(tLMethod_messages_declineUrlAuth, null);
                return;
            case 16:
                u9b u9bVar = (u9b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                u9bVar.run();
                b98.x(tL_starGiftUnique, uo6.a0(null, null, 2131749373, str4), null);
                String str5 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                cn.h3(new yy1(i16, 0, 0L, str5, false), b98.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str6 = (String) this.e;
                int i17 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = uo6.M0(2131747210, null);
                alertDialog$Builder.a.X = uo6.M0(2131747211, null);
                alertDialog$Builder.j(uo6.M0(2131751521, null), new cp((Object) passkeysActivity, (Object) passkey, (Object) str6, i17, (byte) 6));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i18 = this.b;
                TLMethod_account_registerPasskey tLMethod_account_registerPasskey = (TLMethod_account_registerPasskey) this.d;
                vwc vwcVar = (vwc) this.e;
                ef efVar = new ef(3, null, context);
                efVar.r(500L);
                efVar.setOnCancelListener(new pt2(i18, ConnectionsManager.getInstance(i18).sendRequestTyped(tLMethod_account_registerPasskey, new oc((byte) 0), new ym7(efVar, vwcVar, (byte) 8)), vwcVar, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                vz5 vz5Var = (vz5) this.d;
                int i19 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    try {
                        wf4 wf4Var = new wf4(a.b);
                        wf4Var.g(0);
                        wf4Var.f(0);
                        wf4Var.b = false;
                        xf4Var = wf4Var.a();
                        byte b3 = 14;
                        if (xf4Var.c.k()) {
                            z63 z63Var = new z63((byte) 9);
                            Bitmap bitmap = vz5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            z63Var.d = bitmap;
                            lf0 lf0Var = (lf0) z63Var.b;
                            lf0Var.a = width;
                            lf0Var.b = height;
                            lf0Var.c = i19;
                            cn.g3(new r47(photoViewer, str7, xf4Var.h(z63Var).size() != 0, b3));
                        } else {
                            if (e41.a) {
                                rk4.d("face detection is not operational");
                            }
                            cn.g3(new m98(photoViewer, vz5Var, str7, b3));
                        }
                    } catch (Exception e7) {
                        rk4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    xf4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r9.d();
                    }
                    throw th4;
                }
            case 20:
                rr8 rr8Var = (rr8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                jv6 jv6Var3 = (jv6) this.e;
                b61.v(rr8Var.V2.H, null, frameLayout, jv6Var3.m(), jv6Var3.m() == 1 ? ((TLRPC.Dialog) jv6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                el.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLMethod_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((bh9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                bh9 bh9Var = (bh9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                bh9Var.Z4 = false;
                if (bh9Var.a5 == null) {
                    bh9Var.a5 = bitmap2;
                    bh9Var.b5 = iArr2;
                    bh9Var.c5 = i20;
                    return;
                }
                return;
            case 24:
                vh9 vh9Var = (vh9) this.c;
                ArrayList arrayList6 = vh9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str8 = (String) this.e;
                int i21 = this.b;
                int i22 = vh9Var.a;
                byte b4 = 5;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    uh9 c = vh9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        uh9 uh9Var = new uh9();
                        uh9Var.a = message.quick_reply_shortcut_id;
                        uh9Var.d = message.id;
                        qh7 qh7Var = new qh7(i22, message, false, true);
                        uh9Var.e = qh7Var;
                        qh7Var.s0(false);
                        if (str8 != null) {
                            uh9Var.b = str8;
                            vh9Var.a(str8);
                        }
                        uh9Var.e.l(i21, str8);
                        uh9Var.f = 1;
                        arrayList6.add(uh9Var);
                        for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                            ((uh9) arrayList6.get(i23)).c = i23;
                        }
                        qs7 a0 = qs7.a0(i22);
                        a0.a.b(new jg9(a0, uh9Var, b4));
                        v28.f(i22).k(v28.H1, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            qh7 qh7Var2 = new qh7(i22, message, false, true);
                            c.e = qh7Var2;
                            qh7Var2.s0(false);
                            vh9Var.l();
                            v28.f(i22).k(v28.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            vh9Var.l();
                            v28.f(i22).k(v28.H1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i21 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    qs7.a0(i22).n1(arrayList7, true, true, false, gx3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = yuc.h(i22).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new qh7(i22, message, true, true));
                    cq7.w1(i22).F5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                ot9 ot9Var = (ot9) this.c;
                int i26 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                String str9 = (String) this.e;
                HashMap hashMap = ot9Var.o;
                HashMap hashMap2 = ot9Var.q;
                HashMap hashMap3 = ot9Var.p;
                ArrayList arrayList9 = ot9Var.j;
                ArrayList arrayList10 = ot9Var.i;
                ArrayList arrayList11 = ot9Var.h;
                cxc cxcVar = ot9Var.d;
                int i27 = ot9Var.a;
                ArrayList arrayList12 = ot9Var.e;
                if (i26 == ot9Var.C) {
                    ot9Var.B = -1;
                    if (!(tLObject5 instanceof TL_stars.resaleStarGifts)) {
                        ot9Var.z = false;
                        ot9Var.A = true;
                        if (cxcVar != null) {
                            cxcVar.a(Boolean.valueOf(TextUtils.isEmpty(str9)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject5;
                    cq7.w1(i27).p4(resalestargifts.users, false);
                    cq7.w1(i27).i4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList12.clear();
                        ot9Var.g = 0;
                        ot9Var.w = 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    ArrayList<TL_stars.StarGift> arrayList13 = resalestargifts.gifts;
                    int size = arrayList13.size();
                    while (i2 < size) {
                        TL_stars.StarGift starGift = arrayList13.get(i2);
                        i2++;
                        String str10 = str9;
                        TL_stars.StarGift starGift2 = starGift;
                        boolean z4 = z;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift2;
                            if (ndb.D1(i27, tL_starGiftUnique2) || (ot9Var.x && b98.p(tL_starGiftUnique2))) {
                                ot9Var.w++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str9 = str10;
                        z = z4;
                    }
                    String str11 = str9;
                    boolean z5 = z;
                    ot9Var.f = Math.max(arrayList12.size(), resalestargifts.count - ot9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        ot9Var.g = resalestargifts.unlisted_count;
                    }
                    ot9Var.A = arrayList12.size() >= ot9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    ot9Var.s = resalestargifts.next_offset;
                    ot9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(zfb.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList10.addAll(zfb.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList9.addAll(zfb.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        ot9Var.k = resalestargifts.attributes_hash;
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str11)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList15 = resalestargifts.counters;
                        int size2 = arrayList15.size();
                        int i28 = 0;
                        while (i28 < size2) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList15.get(i28);
                            i28++;
                            TL_stars.starGiftAttributeCounter stargiftattributecounter2 = stargiftattributecounter;
                            TL_stars.StarGiftAttributeId starGiftAttributeId = stargiftattributecounter2.attribute;
                            if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdBackdrop) {
                                hashMap3.put(Integer.valueOf(starGiftAttributeId.backdrop_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdPattern) {
                                hashMap2.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdModel) {
                                hashMap.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            }
                        }
                    }
                    if (cxcVar != null) {
                        cxcVar.a(Boolean.valueOf(z5));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                uda.c(((uda) this.c).getContext(), this.b, ((rda) this.d).a.g(), (z6c) this.e);
                return;
            case 27:
                bfa bfaVar = (bfa) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i29 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                bfaVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                cn.g3(new v79(bfaVar, message2, i29, b2));
                return;
            case 28:
                a();
                return;
            default:
                wua wuaVar = (wua) this.c;
                sua suaVar = (sua) this.e;
                int i30 = this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = wuaVar.c;
                boolean z6 = suaVar != null;
                wuaVar.d = z6;
                if (!z6 || i30 < 0 || i30 >= arrayList17.size()) {
                    wuaVar.i = arrayList16;
                } else {
                    wuaVar.a++;
                    ((vua) arrayList17.get(i30)).c++;
                    wuaVar.g.edit().putInt(bxb.i(i30, "score"), ((vua) arrayList17.get(i30)).c).putInt("scoreall", wuaVar.a).apply();
                    wuaVar.i = null;
                }
                wuaVar.e.a(suaVar);
                return;
        }
    }

    public /* synthetic */ bh6(wua wuaVar, sua suaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = wuaVar;
        this.e = suaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ bh6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ bh6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ bh6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
