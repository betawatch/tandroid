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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cb6(int i, TLRPC.TL_error tL_error, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        dv0 dv0Var = (dv0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            dv0Var.a(Boolean.FALSE, "cancelled");
        } else {
            wna.b(this.b, user, userFull, dv0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v0, types: [fb4] */
    /* JADX WARN: Type inference failed for: r10v6, types: [a01] */
    /* JADX WARN: Type inference failed for: r10v7, types: [a01] */
    /* JADX WARN: Type inference failed for: r2v37, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_messages_stickerSet] */
    /* JADX WARN: Type inference failed for: r2v61, types: [int] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v65, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v67, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v38, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r4v21, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        byte b = 7;
        byte b2 = 6;
        fb4 fb4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                qb6 qb6Var = (qb6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                bi9 bi9Var = qb6Var.j1;
                ArrayList arrayList2 = qb6Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = qb6Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i4));
                }
                qb6Var.z2 = false;
                qb6Var.A2.b(qb6Var.e2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= bi9Var.getChildCount()) {
                        i = 0;
                    } else if (bi9Var.getChildAt(i5) instanceof ob6) {
                        i = bi9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                qb6Var.t1();
                if (qb6Var.c2 >= 0 && i != 0) {
                    ((cc6) bi9Var.getLayoutManager()).g1(qb6Var.c2 + 1, i);
                }
                if (qb6Var.D2 == null) {
                    qb6Var.D2 = qb6.b1(qb6Var.Y1, qb6Var.a);
                }
                int max = Math.max(arrayList3.size(), qb6Var.D2.e);
                nb6 nb6Var = qb6Var.o2;
                if (nb6Var != null) {
                    nb6Var.j(max, false);
                    qb6Var.o2.setBagePosition(max / qb6Var.D2.f);
                    nb6 nb6Var2 = qb6Var.o2;
                    nb6Var2.I = true;
                    nb6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                eh6 eh6Var = (eh6) this.c;
                int i6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (eh6Var.w) {
                    return;
                }
                if (!eh6Var.F && i6 == eh6Var.E) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(eh6Var.E))) {
                            eh6Var.v();
                        } else {
                            eh6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        pk7.u1(eh6Var.e).m4(groupcall.users, false);
                        pk7.u1(eh6Var.e).f4(groupcall.chats, false);
                        eh6Var.s = groupcall.call;
                        xw7.f(eh6Var.e).k(xw7.H2, Long.valueOf(eh6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            zf4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            bm.g3(new ch6(eh6Var, b2));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            bm.g3(new ch6(eh6Var, b));
                        }
                    }
                }
                if (eh6Var.I) {
                    Runnable runnable = eh6Var.J;
                    if (runnable != null) {
                        bm.r(runnable);
                    }
                    ch6 ch6Var = new ch6(eh6Var, (byte) 8);
                    eh6Var.J = ch6Var;
                    bm.h3(ch6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((wi6) this.c).f((ti6) this.d, null, true, this.b, (vh7) this.e);
                return;
            case 3:
                uz6 uz6Var = (uz6) this.c;
                ?? r2 = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (r2 != null) {
                        SQLitePreparedStatement executeFast = uz6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(r2.getObjectSize());
                        r2.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i7);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = uz6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 4:
                c77 c77Var = (c77) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                mla mlaVar = (mla) this.e;
                b57 b57Var = c77Var.b;
                b57Var.C0();
                g47 N = b57Var.N(iBinder);
                iv2 iv2Var = N != null ? (iv2) ((pt) b57Var.c).get(N) : null;
                r10 = iv2Var != null ? iv2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.c) {
                        ija ijaVar = (ija) ((pt) r10.d).remove(Integer.valueOf(i8));
                        if (ijaVar != null) {
                            if (ijaVar.r.getClass() == mla.class) {
                                ijaVar.l(mlaVar);
                            } else {
                                rtd.f("SequencedFutureManager", "Type mismatch, expected " + ijaVar.r.getClass() + ", but was " + mla.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                c77 c77Var2 = (c77) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                y67 y67Var = (y67) this.e;
                int i9 = this.b;
                g47 N2 = c77Var2.b.N(iBinder2);
                if (N2 != null) {
                    y67Var.a(N2, i9);
                    return;
                }
                return;
            case 6:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((pk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLMethod_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                pk7 pk7Var = (pk7) this.c;
                kp6 kp6Var = (kp6) this.d;
                kp6 kp6Var2 = (kp6) this.e;
                int i10 = this.b;
                pk7Var.O1 = false;
                if (kp6Var == null && kp6Var2 == null) {
                    pk7Var.P1 = 0;
                    pk7Var.Q1 = null;
                    pk7Var.R1 = null;
                    return;
                }
                pk7Var.P1 = i10;
                pk7Var.Q1 = kp6Var;
                pk7Var.R1 = kp6Var2;
                if (pk7Var.S1 != null) {
                    Utilities.d.a(pk7Var.S1);
                    pk7Var.S1 = null;
                }
                if (pk7Var.G(false)) {
                    return;
                }
                pk7Var.S1 = new ai7(pk7Var, b2);
                Utilities.d.c(pk7Var.S1, Math.abs(pk7Var.getConnectionsManager().getCurrentTime() - pk7Var.P1) * 1000);
                return;
            case 11:
                pk7 pk7Var2 = (pk7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i11 = this.b;
                rj7 rj7Var = (rj7) this.e;
                if (!(tLObject3 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    rj7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject3;
                pk7Var2.f4(tL_chatlists_chatlistUpdates.chats, false);
                pk7Var2.m4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = pk7Var2.f0;
                rj7 rj7Var2 = new rj7();
                rj7Var2.a = false;
                rj7Var2.b = System.currentTimeMillis();
                rj7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i11, rj7Var2);
                pk7Var2.getNotificationCenter().k(xw7.H5, Integer.valueOf(i11));
                return;
            case 12:
                en7 en7Var = (en7) this.c;
                ?? r22 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        en7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r22).stepThis().dispose();
                        r22 = en7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                        try {
                            try {
                                if (r22.next()) {
                                    try {
                                        byteBufferValue = r22.byteBufferValue(0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        tLObject = null;
                                    }
                                    if (byteBufferValue != null) {
                                        int readInt32 = byteBufferValue.readInt32(false);
                                        tLObject = readInt32 == 911761060 ? TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false) : TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                        try {
                                            byteBufferValue.reuse();
                                        } catch (Exception e3) {
                                            e = e3;
                                            try {
                                                en7Var.p(e, true);
                                                r22.dispose();
                                                r4.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                en7Var.p(e, true);
                                                r4.run(tLObject, null);
                                                if (r22 != 0) {
                                                    r22.dispose();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        r22.dispose();
                                        r4.run(tLObject, null);
                                        return;
                                    }
                                }
                                tLObject = null;
                                r22.dispose();
                                r4.run(tLObject, null);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                r3 = 0;
                                r4.run(r3, null);
                                if (r22 != 0) {
                                    r22.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e6) {
                    e = e6;
                    r22 = 0;
                    tLObject = null;
                } catch (Throwable th3) {
                    th = th3;
                    r22 = 0;
                    r3 = 0;
                }
            case 13:
                TLObject tLObject4 = (TLObject) this.c;
                int i12 = this.b;
                TLMethod_feed_setInterestCategories tLMethod_feed_setInterestCategories = (TLMethod_feed_setInterestCategories) this.d;
                ov7 ov7Var = (ov7) this.e;
                boolean z2 = tLObject4 instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList4 = tLMethod_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = kv7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        kv7.e(i12).r(i12);
                    }
                }
                ov7Var.a(Boolean.valueOf(z2));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof fzb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    return;
                }
                String M0 = wi6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i13 >= 0 && i13 < arrayList5.size()) {
                    ((dz7) arrayList5.get(i13)).f = M0;
                }
                ((fzb) view).c(wi6.M0(2131743091, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                vw0 vw0Var = (vw0) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                h08.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (vw0Var != null) {
                    boolean z3 = vw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    vw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tLMethod_messages_requestUrlAuth == null || TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                    return;
                }
                TLMethod_messages_declineUrlAuth tLMethod_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
                tLMethod_messages_declineUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i14).sendRequest(tLMethod_messages_declineUrlAuth, null);
                return;
            case 16:
                y2b y2bVar = (y2b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i15 = this.b;
                y2bVar.run();
                l38.x(tL_starGiftUnique, wi6.a0(null, null, 2131749403, str3), null);
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                bm.h3(new uw1(i15, 0, 0L, str4, false), l38.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = wi6.M0(2131747238, null);
                alertDialog$Builder.a.U = wi6.M0(2131747239, null);
                alertDialog$Builder.j(wi6.M0(2131751554, null), new ao((Object) passkeysActivity, (Object) passkey, (Object) str5, i16, (byte) 6));
                alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i17 = this.b;
                TLMethod_account_registerPasskey tLMethod_account_registerPasskey = (TLMethod_account_registerPasskey) this.d;
                vpc vpcVar = (vpc) this.e;
                de deVar = new de(3, null, context);
                deVar.r(500L);
                deVar.setOnCancelListener(new hr2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped(tLMethod_account_registerPasskey, new tc((byte) 0), new ji7(deVar, vpcVar, b2)), vpcVar, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                iu5 iu5Var = (iu5) this.d;
                int i18 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    try {
                        eb4 eb4Var = new eb4(a.b);
                        eb4Var.g(0);
                        eb4Var.f(0);
                        eb4Var.b = false;
                        fb4Var = eb4Var.a();
                        if (fb4Var.c.k()) {
                            ue3 ue3Var = new ue3((byte) 5);
                            Bitmap bitmap = iu5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            ue3Var.d = bitmap;
                            ae0 ae0Var = (ae0) ue3Var.b;
                            ae0Var.a = width;
                            ae0Var.b = height;
                            ae0Var.c = i18;
                            bm.g3(new kz6((Object) photoViewer, (Object) str6, fb4Var.h(ue3Var).size() != 0, (byte) 13));
                        } else {
                            if (l21.a) {
                                zf4.d("face detection is not operational");
                            }
                            bm.g3(new w38((Object) photoViewer, (Object) iu5Var, (Object) str6, (byte) 14));
                        }
                    } catch (Exception e7) {
                        zf4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    fb4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r10.d();
                    }
                    throw th4;
                }
            case 20:
                dm8 dm8Var = (dm8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                kp6 kp6Var3 = (kp6) this.e;
                j41.v(dm8Var.S2.E, null, frameLayout, kp6Var3.m(), kp6Var3.m() == 1 ? ((TLRPC.Dialog) kp6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                dk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLMethod_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((hb9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                hb9 hb9Var = (hb9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i19 = this.b;
                hb9Var.W4 = false;
                if (hb9Var.X4 == null) {
                    hb9Var.X4 = bitmap2;
                    hb9Var.Y4 = iArr2;
                    hb9Var.Z4 = i19;
                    return;
                }
                return;
            case 24:
                bc9 bc9Var = (bc9) this.c;
                ArrayList arrayList6 = bc9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i20 = this.b;
                int i21 = bc9Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    ac9 c = bc9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        ac9 ac9Var = new ac9();
                        ac9Var.a = message.quick_reply_shortcut_id;
                        ac9Var.d = message.id;
                        fc7 fc7Var = new fc7(i21, message, false, true);
                        ac9Var.e = fc7Var;
                        fc7Var.s0(false);
                        if (str7 != null) {
                            ac9Var.b = str7;
                            bc9Var.a(str7);
                        }
                        ac9Var.e.l(i20, str7);
                        ac9Var.f = 1;
                        arrayList6.add(ac9Var);
                        for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                            ((ac9) arrayList6.get(i22)).c = i22;
                        }
                        en7 a0 = en7.a0(i21);
                        a0.a.b(new d09(a0, ac9Var, (byte) 26));
                        xw7.f(i21).k(xw7.H1, new Object[0]);
                    } else {
                        int i23 = c.d;
                        int i24 = message.id;
                        if (i23 == i24) {
                            c.d = i24;
                            fc7 fc7Var2 = new fc7(i21, message, false, true);
                            c.e = fc7Var2;
                            fc7Var2.s0(false);
                            bc9Var.l();
                            xw7.f(i21).k(xw7.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            bc9Var.l();
                            xw7.f(i21).k(xw7.H1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i20 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    en7.a0(i21).n1(arrayList7, true, true, false, ot3.q(i21).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = znc.h(i21).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new fc7(i21, message, true, true));
                    pk7.u1(i21).C5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                wn9 wn9Var = (wn9) this.c;
                int i25 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                String str8 = (String) this.e;
                HashMap hashMap = wn9Var.o;
                HashMap hashMap2 = wn9Var.q;
                HashMap hashMap3 = wn9Var.p;
                ArrayList arrayList9 = wn9Var.j;
                ArrayList arrayList10 = wn9Var.i;
                ArrayList arrayList11 = wn9Var.h;
                cqc cqcVar = wn9Var.d;
                int i26 = wn9Var.a;
                ArrayList arrayList12 = wn9Var.e;
                if (i25 == wn9Var.C) {
                    wn9Var.B = -1;
                    if (!(tLObject5 instanceof TL_stars.resaleStarGifts)) {
                        wn9Var.z = false;
                        wn9Var.A = true;
                        if (cqcVar != null) {
                            cqcVar.a(Boolean.valueOf(TextUtils.isEmpty(str8)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject5;
                    pk7.u1(i26).m4(resalestargifts.users, false);
                    pk7.u1(i26).f4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str8)) {
                        arrayList12.clear();
                        wn9Var.g = 0;
                        wn9Var.w = 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    ArrayList<TL_stars.StarGift> arrayList13 = resalestargifts.gifts;
                    int size = arrayList13.size();
                    while (i2 < size) {
                        TL_stars.StarGift starGift = arrayList13.get(i2);
                        i2++;
                        String str9 = str8;
                        TL_stars.StarGift starGift2 = starGift;
                        boolean z4 = z;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift2;
                            if (o6b.D1(i26, tL_starGiftUnique2) || (wn9Var.x && l38.p(tL_starGiftUnique2))) {
                                wn9Var.w++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str8 = str9;
                        z = z4;
                    }
                    String str10 = str8;
                    boolean z5 = z;
                    wn9Var.f = Math.max(arrayList12.size(), resalestargifts.count - wn9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        wn9Var.g = resalestargifts.unlisted_count;
                    }
                    wn9Var.A = arrayList12.size() >= wn9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    wn9Var.s = resalestargifts.next_offset;
                    wn9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(a9b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList10.addAll(a9b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList9.addAll(a9b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        wn9Var.k = resalestargifts.attributes_hash;
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str10)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList15 = resalestargifts.counters;
                        int size2 = arrayList15.size();
                        int i27 = 0;
                        while (i27 < size2) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList15.get(i27);
                            i27++;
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
                    if (cqcVar != null) {
                        cqcVar.a(Boolean.valueOf(z5));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                k7a.c(((k7a) this.c).getContext(), this.b, ((h7a) this.d).a.g(), (k0c) this.e);
                return;
            case 27:
                q8a q8aVar = (q8a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i28 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                q8aVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                bm.g3(new b29(q8aVar, message2, i28, b));
                return;
            case 28:
                a();
                return;
            default:
                goa goaVar = (goa) this.c;
                coa coaVar = (coa) this.e;
                int i29 = this.b;
                ArrayList arrayList16 = (ArrayList) this.d;
                ArrayList arrayList17 = goaVar.c;
                boolean z6 = coaVar != null;
                goaVar.d = z6;
                if (!z6 || i29 < 0 || i29 >= arrayList17.size()) {
                    goaVar.i = arrayList16;
                } else {
                    goaVar.a++;
                    ((foa) arrayList17.get(i29)).c++;
                    goaVar.g.edit().putInt(nu9.k(i29, "score"), ((foa) arrayList17.get(i29)).c).putInt("scoreall", goaVar.a).apply();
                    goaVar.i = null;
                }
                goaVar.e.a(coaVar);
                return;
        }
    }

    public /* synthetic */ cb6(goa goaVar, coa coaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = goaVar;
        this.e = coaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ cb6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ cb6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ cb6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
