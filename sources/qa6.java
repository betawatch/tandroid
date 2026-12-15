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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qa6(int i, wl4 wl4Var, xl7 xl7Var, ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = i;
        this.c = wl4Var;
        this.e = xl7Var;
        this.d = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v0, types: [ib4] */
    /* JADX WARN: Type inference failed for: r10v6, types: [e01] */
    /* JADX WARN: Type inference failed for: r10v7, types: [e01] */
    /* JADX WARN: Type inference failed for: r2v56, types: [int] */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v59 */
    /* JADX WARN: Type inference failed for: r2v60, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v61, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v63, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v106 */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v40, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v50, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r4v23, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        byte b = 6;
        byte b2 = 5;
        byte b3 = 8;
        ib4 ib4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                eb6 eb6Var = (eb6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                gg9 gg9Var = eb6Var.j1;
                ArrayList arrayList2 = eb6Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = eb6Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i4));
                }
                eb6Var.z2 = false;
                eb6Var.A2.b(eb6Var.e2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= gg9Var.getChildCount()) {
                        i = 0;
                    } else if (gg9Var.getChildAt(i5) instanceof cb6) {
                        i = gg9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                eb6Var.s1();
                if (eb6Var.c2 >= 0 && i != 0) {
                    ((qb6) gg9Var.getLayoutManager()).g1(eb6Var.c2 + 1, i);
                }
                if (eb6Var.D2 == null) {
                    eb6Var.D2 = eb6.a1(eb6Var.Y1, eb6Var.a);
                }
                int max = Math.max(arrayList3.size(), eb6Var.D2.e);
                bb6 bb6Var = eb6Var.o2;
                if (bb6Var != null) {
                    bb6Var.j(max, false);
                    eb6Var.o2.setBagePosition(max / eb6Var.D2.f);
                    bb6 bb6Var2 = eb6Var.o2;
                    bb6Var2.I = true;
                    bb6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                sg6 sg6Var = (sg6) this.c;
                int i6 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (sg6Var.w) {
                    return;
                }
                if (!sg6Var.F && i6 == sg6Var.E) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(sg6Var.E))) {
                            sg6Var.v();
                        } else {
                            sg6Var.x();
                        }
                    } else if (tLObject instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                        oj7.s1(sg6Var.e).k4(groupcall.users, false);
                        oj7.s1(sg6Var.e).d4(groupcall.chats, false);
                        sg6Var.s = groupcall.call;
                        uv7.f(sg6Var.e).k(uv7.H2, Long.valueOf(sg6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            cg4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            bm.f3(new qg6(sg6Var, b));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            bm.f3(new qg6(sg6Var, (byte) 7));
                        }
                    }
                }
                if (sg6Var.I) {
                    Runnable runnable = sg6Var.J;
                    if (runnable != null) {
                        bm.r(runnable);
                    }
                    qg6 qg6Var = new qg6(sg6Var, b3);
                    sg6Var.J = qg6Var;
                    bm.g3(qg6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((ki6) this.c).f((hi6) this.d, null, true, this.b, (sg7) this.e);
                return;
            case 3:
                sy6 sy6Var = (sy6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = sy6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 4:
                z57 z57Var = (z57) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                pja pjaVar = (pja) this.e;
                y37 y37Var = z57Var.b;
                y37Var.y0();
                d37 M = y37Var.M(iBinder);
                kv2 kv2Var = M != null ? (kv2) ((pt) y37Var.c).get(M) : null;
                r10 = kv2Var != null ? kv2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.c) {
                        mha mhaVar = (mha) ((pt) r10.d).remove(Integer.valueOf(i8));
                        if (mhaVar != null) {
                            if (mhaVar.r.getClass() == pja.class) {
                                mhaVar.l(pjaVar);
                            } else {
                                nqd.f("SequencedFutureManager", "Type mismatch, expected " + mhaVar.r.getClass() + ", but was " + pja.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                z57 z57Var2 = (z57) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                v57 v57Var = (v57) this.e;
                int i9 = this.b;
                d37 M2 = z57Var2.b.M(iBinder2);
                if (M2 != null) {
                    v57Var.a(M2, i9);
                    return;
                }
                return;
            case 6:
                ((oj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((oj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((oj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((oj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                oj7 oj7Var = (oj7) this.c;
                wo6 wo6Var = (wo6) this.d;
                wo6 wo6Var2 = (wo6) this.e;
                int i10 = this.b;
                oj7Var.O1 = false;
                if (wo6Var == null && wo6Var2 == null) {
                    oj7Var.P1 = 0;
                    oj7Var.Q1 = null;
                    oj7Var.R1 = null;
                    return;
                }
                oj7Var.P1 = i10;
                oj7Var.Q1 = wo6Var;
                oj7Var.R1 = wo6Var2;
                if (oj7Var.S1 != null) {
                    Utilities.d.a(oj7Var.S1);
                    oj7Var.S1 = null;
                }
                if (oj7Var.G(false)) {
                    return;
                }
                oj7Var.S1 = new ah7(oj7Var, b2);
                Utilities.d.c(oj7Var.S1, Math.abs(oj7Var.getConnectionsManager().getCurrentTime() - oj7Var.P1) * 1000);
                return;
            case 11:
                oj7 oj7Var2 = (oj7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i11 = this.b;
                pi7 pi7Var = (pi7) this.e;
                if (!(tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    pi7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                oj7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                oj7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = oj7Var2.f0;
                pi7 pi7Var2 = new pi7();
                pi7Var2.a = false;
                pi7Var2.b = System.currentTimeMillis();
                pi7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i11, pi7Var2);
                oj7Var2.getNotificationCenter().k(uv7.E5, Integer.valueOf(i11));
                return;
            case 12:
                cm7 cm7Var = (cm7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        cm7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = cm7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        try {
                            if (r2.next()) {
                                try {
                                    byteBufferValue = r2.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    r3 = 0;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    r3 = readInt32 == 911761060 ? TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false) : TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                    try {
                                        byteBufferValue.reuse();
                                        r3 = r3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        try {
                                            cm7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            cm7Var.p(e, true);
                                            r4.run(r3, null);
                                            if (r2 != 0) {
                                                r2.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    r2.dispose();
                                    r4.run(r3, null);
                                    return;
                                }
                            }
                            r3 = 0;
                            r2.dispose();
                            r4.run(r3, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            r3 = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = 0;
                        r4.run(r3, null);
                        if (r2 != 0) {
                            r2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    r2 = 0;
                    r3 = 0;
                } catch (Throwable th3) {
                    th = th3;
                    r2 = 0;
                    r3 = 0;
                }
            case 13:
                ((pt7) this.c).j1((TLObject) this.d, (lt7) this.e, this.b);
                return;
            case 14:
                pt7.J0(this.b, (wl4) this.c, (xl7) this.e, (ArrayList) this.d);
                return;
            case 15:
                TLObject tLObject3 = (TLObject) this.c;
                int i12 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                lu7 lu7Var = (lu7) this.e;
                boolean z2 = tLObject3 instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList4 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = hu7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        hu7.e(i12).r(i12);
                    }
                }
                lu7Var.a(Boolean.valueOf(z2));
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof ywb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    return;
                }
                String M0 = ki6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i13 >= 0 && i13 < arrayList5.size()) {
                    ((ay7) arrayList5.get(i13)).f = M0;
                }
                ((ywb) view).c(ki6.M0(2131743172, "Vibrate"), M0, true, true);
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                zw0 zw0Var = (zw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                dz7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (zw0Var != null) {
                    boolean z3 = zw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    zw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i14).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 18:
                d1b d1bVar = (d1b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i15 = this.b;
                d1bVar.run();
                y18.x(tL_starGiftUnique, ki6.a0(null, null, 2131749440, str3), null);
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                bm.g3(new bx1(i15, 0, 0L, str4, false), y18.b[0]);
                return;
            case 19:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = ki6.M0(2131747287, null);
                alertDialog$Builder.a.U = ki6.M0(2131747288, null);
                alertDialog$Builder.j(ki6.M0(2131751557, null), new ao((Object) passkeysActivity, (Object) passkey, (Object) str5, i16, (byte) 6));
                alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                Context context = (Context) this.c;
                int i17 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                vmc vmcVar = (vmc) this.e;
                de deVar = new de(3, null, context);
                deVar.r(500L);
                deVar.setOnCancelListener(new jr2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped(registerpasskey, new tc((byte) 0), new eh7(deVar, vmcVar, b)), vmcVar, (byte) 1));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                yt5 yt5Var = (yt5) this.d;
                int i18 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    try {
                        hb4 hb4Var = new hb4(a.b);
                        hb4Var.g(0);
                        hb4Var.f(0);
                        hb4Var.b = false;
                        ib4Var = hb4Var.a();
                        if (ib4Var.c.k()) {
                            lp3 lp3Var = new lp3((byte) 4);
                            Bitmap bitmap = yt5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            lp3Var.d = bitmap;
                            ae0 ae0Var = (ae0) lp3Var.b;
                            ae0Var.a = width;
                            ae0Var.b = height;
                            ae0Var.c = i18;
                            bm.f3(new ky6((Object) photoViewer, (Object) str6, ib4Var.h(lp3Var).size() != 0, (byte) 13));
                        } else {
                            if (o21.a) {
                                cg4.d("face detection is not operational");
                            }
                            bm.f3(new xa8(photoViewer, yt5Var, str6, b3));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    cg4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                ib4Var.d();
                return;
            case 22:
                nk8 nk8Var = (nk8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                wo6 wo6Var3 = (wo6) this.e;
                m41.v(nk8Var.S2.E, null, frameLayout, wo6Var3.m(), wo6Var3.m() == 1 ? ((TLRPC.Dialog) wo6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 23:
                dk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 24:
                ((m99) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 25:
                m99 m99Var = (m99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i19 = this.b;
                m99Var.W4 = false;
                if (m99Var.X4 == null) {
                    m99Var.X4 = bitmap2;
                    m99Var.Y4 = iArr2;
                    m99Var.Z4 = i19;
                    return;
                }
                return;
            case 26:
                ga9 ga9Var = (ga9) this.c;
                ArrayList arrayList6 = ga9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i20 = this.b;
                int i21 = ga9Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    fa9 c = ga9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        fa9 fa9Var = new fa9();
                        fa9Var.a = message.quick_reply_shortcut_id;
                        fa9Var.d = message.id;
                        db7 db7Var = new db7(i21, message, false, true);
                        fa9Var.e = db7Var;
                        db7Var.r0(false);
                        if (str7 != null) {
                            fa9Var.b = str7;
                            ga9Var.a(str7);
                        }
                        fa9Var.e.l(i20, str7);
                        fa9Var.f = 1;
                        arrayList6.add(fa9Var);
                        for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                            ((fa9) arrayList6.get(i22)).c = i22;
                        }
                        cm7 a0 = cm7.a0(i21);
                        a0.a.b(new zz8((Object) a0, (Object) fa9Var, (byte) 21));
                        uv7.f(i21).k(uv7.H1, new Object[0]);
                    } else {
                        int i23 = c.d;
                        int i24 = message.id;
                        if (i23 == i24) {
                            c.d = i24;
                            db7 db7Var2 = new db7(i21, message, false, true);
                            c.e = db7Var2;
                            db7Var2.r0(false);
                            ga9Var.l();
                            uv7.f(i21).k(uv7.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            ga9Var.l();
                            uv7.f(i21).k(uv7.H1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i20 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    cm7.a0(i21).n1(arrayList7, true, true, false, lt3.q(i21).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = ilc.h(i21).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new db7(i21, message, true, true));
                    oj7.s1(i21).A5(5, e8, arrayList8);
                    return;
                }
                return;
            case 27:
                am9 am9Var = (am9) this.c;
                int i25 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str8 = (String) this.e;
                HashMap hashMap = am9Var.n;
                HashMap hashMap2 = am9Var.p;
                HashMap hashMap3 = am9Var.o;
                ArrayList arrayList9 = am9Var.i;
                ArrayList arrayList10 = am9Var.h;
                ArrayList arrayList11 = am9Var.g;
                cnc cncVar = am9Var.d;
                int i26 = am9Var.a;
                ArrayList arrayList12 = am9Var.e;
                if (i25 == am9Var.B) {
                    am9Var.A = -1;
                    if (!(tLObject4 instanceof TL_stars.resaleStarGifts)) {
                        am9Var.y = false;
                        am9Var.z = true;
                        if (cncVar != null) {
                            cncVar.a(Boolean.valueOf(TextUtils.isEmpty(str8)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    oj7.s1(i26).k4(resalestargifts.users, false);
                    oj7.s1(i26).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str8)) {
                        arrayList12.clear();
                        am9Var.v = 0;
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
                            if (v4b.A1(i26, tL_starGiftUnique2) || (am9Var.w && y18.p(tL_starGiftUnique2))) {
                                am9Var.v++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str8 = str9;
                        z = z4;
                    }
                    String str10 = str8;
                    boolean z5 = z;
                    am9Var.f = Math.max(arrayList12.size(), resalestargifts.count - am9Var.v);
                    am9Var.z = arrayList12.size() >= am9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    am9Var.r = resalestargifts.next_offset;
                    am9Var.y = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(g7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList10.addAll(g7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList9.addAll(g7b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        am9Var.j = resalestargifts.attributes_hash;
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
                    if (cncVar != null) {
                        cncVar.a(Boolean.valueOf(z5));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                o5a.c(((o5a) this.c).getContext(), this.b, ((l5a) this.d).a.g(), (cyb) this.e);
                return;
            default:
                v6a v6aVar = (v6a) this.c;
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
                v6aVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                bm.f3(new ly8(v6aVar, message2, i28, b3));
                return;
        }
    }

    public /* synthetic */ qa6(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 23;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    public /* synthetic */ qa6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qa6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ qa6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
