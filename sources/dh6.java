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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dh6(int i, TLRPC.TL_error tL_error, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        uw0 uw0Var = (uw0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            uw0Var.a(Boolean.FALSE, "cancelled");
        } else {
            mva.b(this.b, user, userFull, uw0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0683  */
    /* JADX WARN: Type inference failed for: r9v0, types: [zf4] */
    /* JADX WARN: Type inference failed for: r9v8, types: [s11] */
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
        zf4 zf4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                rh6 rh6Var = (rh6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                uo9 uo9Var = rh6Var.m1;
                ArrayList arrayList2 = rh6Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = rh6Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i4));
                }
                rh6Var.C2 = false;
                rh6Var.D2.b(rh6Var.h2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= uo9Var.getChildCount()) {
                        i = 0;
                    } else if (uo9Var.getChildAt(i5) instanceof ph6) {
                        i = uo9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                rh6Var.t1();
                if (rh6Var.f2 >= 0 && i != 0) {
                    ((di6) uo9Var.getLayoutManager()).g1(rh6Var.f2 + 1, i);
                }
                if (rh6Var.G2 == null) {
                    rh6Var.G2 = rh6.b1(rh6Var.b2, rh6Var.a);
                }
                int max = Math.max(arrayList3.size(), rh6Var.G2.b);
                oh6 oh6Var = rh6Var.r2;
                if (oh6Var != null) {
                    oh6Var.j(max, false);
                    rh6Var.r2.setBagePosition(max / rh6Var.G2.c);
                    oh6 oh6Var2 = rh6Var.r2;
                    oh6Var2.L = true;
                    oh6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                fn6 fn6Var = (fn6) this.c;
                int i6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (fn6Var.w) {
                    return;
                }
                if (!fn6Var.I && i6 == fn6Var.H) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(fn6Var.H))) {
                            fn6Var.v();
                        } else {
                            fn6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        pq7.v1(fn6Var.e).o4(groupcall.users, false);
                        pq7.v1(fn6Var.e).h4(groupcall.chats, false);
                        fn6Var.s = groupcall.call;
                        j38.f(fn6Var.e).k(j38.H2, Long.valueOf(fn6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            tk4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            cn.g3(new dn6(fn6Var, b));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            cn.g3(new dn6(fn6Var, b2));
                        }
                    }
                }
                if (fn6Var.L) {
                    Runnable runnable = fn6Var.M;
                    if (runnable != null) {
                        cn.r(runnable);
                    }
                    dn6 dn6Var = new dn6(fn6Var, (byte) 8);
                    fn6Var.M = dn6Var;
                    cn.h3(dn6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((xo6) this.c).f((uo6) this.d, null, true, this.b, (xn7) this.e);
                return;
            case 3:
                x57 x57Var = (x57) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = x57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = x57Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 4:
                cd7 cd7Var = (cd7) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                cta ctaVar = (cta) this.e;
                bb7 bb7Var = cd7Var.b;
                bb7Var.I0();
                ha7 R = bb7Var.R(iBinder);
                tx2 tx2Var = R != null ? (tx2) ((ru) bb7Var.c).get(R) : null;
                r9 = tx2Var != null ? tx2Var.b : 0;
                if (r9 != 0) {
                    synchronized (r9.c) {
                        ara araVar = (ara) ((ru) r9.d).remove(Integer.valueOf(i8));
                        if (araVar != null) {
                            if (araVar.r.getClass() == cta.class) {
                                araVar.l(ctaVar);
                            } else {
                                j3e.g("SequencedFutureManager", "Type mismatch, expected " + araVar.r.getClass() + ", but was " + cta.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                cd7 cd7Var2 = (cd7) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                yc7 yc7Var = (yc7) this.e;
                int i9 = this.b;
                ha7 R2 = cd7Var2.b.R(iBinder2);
                if (R2 != null) {
                    yc7Var.a(R2, i9);
                    return;
                }
                return;
            case 6:
                ((pq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((pq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((pq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((pq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                pq7 pq7Var = (pq7) this.c;
                mv6 mv6Var = (mv6) this.d;
                mv6 mv6Var2 = (mv6) this.e;
                int i10 = this.b;
                pq7Var.R1 = false;
                if (mv6Var == null && mv6Var2 == null) {
                    pq7Var.S1 = 0;
                    pq7Var.T1 = null;
                    pq7Var.U1 = null;
                    return;
                }
                pq7Var.S1 = i10;
                pq7Var.T1 = mv6Var;
                pq7Var.U1 = mv6Var2;
                if (pq7Var.V1 != null) {
                    Utilities.d.a(pq7Var.V1);
                    pq7Var.V1 = null;
                }
                if (pq7Var.G(false)) {
                    return;
                }
                pq7Var.V1 = new co7(pq7Var, b);
                Utilities.d.c(pq7Var.V1, Math.abs(pq7Var.getConnectionsManager().getCurrentTime() - pq7Var.S1) * 1000);
                return;
            case 11:
                pq7 pq7Var2 = (pq7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i11 = this.b;
                rp7 rp7Var = (rp7) this.e;
                if (!(tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    rp7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                pq7Var2.h4(tL_chatlists_chatlistUpdates.chats, false);
                pq7Var2.o4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = pq7Var2.i0;
                rp7 rp7Var2 = new rp7();
                rp7Var2.a = false;
                rp7Var2.b = System.currentTimeMillis();
                rp7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i11, rp7Var2);
                pq7Var2.getNotificationCenter().k(j38.I5, Integer.valueOf(i11));
                return;
            case 12:
                et7 et7Var = (et7) this.c;
                int i12 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    et7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i12).stepThis().dispose();
                    sQLiteCursor = et7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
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
                                                et7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                et7Var.p(e, true);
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
                                        }
                                        throw th;
                                    }
                                }
                            }
                            tLObject = null;
                            sQLiteCursor.dispose();
                            requestDelegate.run(tLObject, null);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            tLObject = null;
                            requestDelegate.run(tLObject, null);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        tLObject = null;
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
                y18 y18Var = (y18) this.e;
                boolean z2 = tLObject4 instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList4 = tLMethod_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = u18.f(i13);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        u18.e(i13).r(i13);
                    }
                }
                y18Var.a(Boolean.valueOf(z2));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i14 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof b7c)) {
                    notificationsCustomSettingsActivity.y0(true);
                    return;
                }
                String M0 = xo6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i14 >= 0 && i14 < arrayList5.size()) {
                    ((q58) arrayList5.get(i14)).f = M0;
                }
                ((b7c) view).c(xo6.M0(2131743060, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                my0 my0Var = (my0) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                int i15 = this.b;
                t68.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (my0Var != null) {
                    boolean z3 = my0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    my0Var.v("oauth_result_failed", jSONObject);
                }
                if (tLMethod_messages_requestUrlAuth == null || TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                    return;
                }
                TLMethod_messages_declineUrlAuth tLMethod_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
                tLMethod_messages_declineUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i15).sendRequest(tLMethod_messages_declineUrlAuth, null);
                return;
            case 16:
                tab tabVar = (tab) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                tabVar.run();
                z98.x(tL_starGiftUnique, xo6.a0(null, null, 2131749370, str4), null);
                String str5 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                cn.h3(new az1(i16, 0, 0L, str5, false), z98.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str6 = (String) this.e;
                int i17 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = xo6.M0(2131747207, null);
                alertDialog$Builder.a.X = xo6.M0(2131747208, null);
                alertDialog$Builder.j(xo6.M0(2131751521, null), new cp((Object) passkeysActivity, (Object) passkey, (Object) str6, i17, (byte) 6));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i18 = this.b;
                TLMethod_account_registerPasskey tLMethod_account_registerPasskey = (TLMethod_account_registerPasskey) this.d;
                dyc dycVar = (dyc) this.e;
                ef efVar = new ef(3, null, context);
                efVar.r(500L);
                efVar.setOnCancelListener(new rt2(i18, ConnectionsManager.getInstance(i18).sendRequestTyped(tLMethod_account_registerPasskey, new oc((byte) 0), new nn7(efVar, dycVar, (byte) 8)), dycVar, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                zz5 zz5Var = (zz5) this.d;
                int i19 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    try {
                        yf4 yf4Var = new yf4(a.b);
                        yf4Var.g(0);
                        yf4Var.f(0);
                        yf4Var.b = false;
                        zf4Var = yf4Var.a();
                        if (zf4Var.c.k()) {
                            b73 b73Var = new b73((byte) 9);
                            Bitmap bitmap = zz5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            b73Var.d = bitmap;
                            lf0 lf0Var = (lf0) b73Var.b;
                            lf0Var.a = width;
                            lf0Var.b = height;
                            lf0Var.c = i19;
                            cn.g3(new f57((Object) photoViewer, (Object) str7, zf4Var.h(b73Var).size() != 0, (byte) 14));
                        } else {
                            if (g41.a) {
                                tk4.d("face detection is not operational");
                            }
                            cn.g3(new r98((Object) photoViewer, (Object) zz5Var, (Object) str7, (byte) 15));
                        }
                    } catch (Exception e7) {
                        tk4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    zf4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r9.d();
                    }
                    throw th4;
                }
            case 20:
                rs8 rs8Var = (rs8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                mv6 mv6Var3 = (mv6) this.e;
                d61.v(rs8Var.V2.H, null, frameLayout, mv6Var3.m(), mv6Var3.m() == 1 ? ((TLRPC.Dialog) mv6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                el.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLMethod_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((bi9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                bi9 bi9Var = (bi9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                bi9Var.Z4 = false;
                if (bi9Var.a5 == null) {
                    bi9Var.a5 = bitmap2;
                    bi9Var.b5 = iArr2;
                    bi9Var.c5 = i20;
                    return;
                }
                return;
            case 24:
                vi9 vi9Var = (vi9) this.c;
                ArrayList arrayList6 = vi9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str8 = (String) this.e;
                int i21 = this.b;
                int i22 = vi9Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    ui9 c = vi9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        ui9 ui9Var = new ui9();
                        ui9Var.a = message.quick_reply_shortcut_id;
                        ui9Var.d = message.id;
                        fi7 fi7Var = new fi7(i22, message, false, true);
                        ui9Var.e = fi7Var;
                        fi7Var.s0(false);
                        if (str8 != null) {
                            ui9Var.b = str8;
                            vi9Var.a(str8);
                        }
                        ui9Var.e.l(i21, str8);
                        ui9Var.f = 1;
                        arrayList6.add(ui9Var);
                        for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                            ((ui9) arrayList6.get(i23)).c = i23;
                        }
                        et7 a0 = et7.a0(i22);
                        a0.a.b(new bh9(a0, ui9Var, (byte) 8));
                        j38.f(i22).k(j38.H1, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            fi7 fi7Var2 = new fi7(i22, message, false, true);
                            c.e = fi7Var2;
                            fi7Var2.s0(false);
                            vi9Var.l();
                            j38.f(i22).k(j38.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            vi9Var.l();
                            j38.f(i22).k(j38.H1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i21 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    et7.a0(i22).n1(arrayList7, true, true, false, ix3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = hwc.h(i22).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new fi7(i22, message, true, true));
                    pq7.v1(i22).E5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                pu9 pu9Var = (pu9) this.c;
                int i26 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                String str9 = (String) this.e;
                HashMap hashMap = pu9Var.o;
                HashMap hashMap2 = pu9Var.q;
                HashMap hashMap3 = pu9Var.p;
                ArrayList arrayList9 = pu9Var.j;
                ArrayList arrayList10 = pu9Var.i;
                ArrayList arrayList11 = pu9Var.h;
                kyc kycVar = pu9Var.d;
                int i27 = pu9Var.a;
                ArrayList arrayList12 = pu9Var.e;
                if (i26 == pu9Var.C) {
                    pu9Var.B = -1;
                    if (!(tLObject5 instanceof TL_stars.resaleStarGifts)) {
                        pu9Var.z = false;
                        pu9Var.A = true;
                        if (kycVar != null) {
                            kycVar.a(Boolean.valueOf(TextUtils.isEmpty(str9)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject5;
                    pq7.v1(i27).o4(resalestargifts.users, false);
                    pq7.v1(i27).h4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList12.clear();
                        pu9Var.g = 0;
                        pu9Var.w = 0;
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
                            if (meb.D1(i27, tL_starGiftUnique2) || (pu9Var.x && z98.p(tL_starGiftUnique2))) {
                                pu9Var.w++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str9 = str10;
                        z = z4;
                    }
                    String str11 = str9;
                    boolean z5 = z;
                    pu9Var.f = Math.max(arrayList12.size(), resalestargifts.count - pu9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        pu9Var.g = resalestargifts.unlisted_count;
                    }
                    pu9Var.A = arrayList12.size() >= pu9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    pu9Var.s = resalestargifts.next_offset;
                    pu9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(ygb.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList10.addAll(ygb.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList9.addAll(ygb.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        pu9Var.k = resalestargifts.attributes_hash;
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
                    if (kycVar != null) {
                        kycVar.a(Boolean.valueOf(z5));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                uea.c(((uea) this.c).getContext(), this.b, ((rea) this.d).a.g(), (h8c) this.e);
                return;
            case 27:
                bga bgaVar = (bga) this.c;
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
                bgaVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                cn.g3(new s89(bgaVar, message2, i29, b2));
                return;
            case 28:
                a();
                return;
            default:
                wva wvaVar = (wva) this.c;
                sva svaVar = (sva) this.e;
                int i30 = this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = wvaVar.c;
                boolean z6 = svaVar != null;
                wvaVar.d = z6;
                if (!z6 || i30 < 0 || i30 >= arrayList17.size()) {
                    wvaVar.i = arrayList16;
                } else {
                    wvaVar.a++;
                    ((vva) arrayList17.get(i30)).c++;
                    wvaVar.g.edit().putInt(dg9.m(i30, "score"), ((vva) arrayList17.get(i30)).c).putInt("scoreall", wvaVar.a).apply();
                    wvaVar.i = null;
                }
                wvaVar.e.a(svaVar);
                return;
        }
    }

    public /* synthetic */ dh6(wva wvaVar, sva svaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = wvaVar;
        this.e = svaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ dh6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ dh6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ dh6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
