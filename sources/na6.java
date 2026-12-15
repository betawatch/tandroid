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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class na6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ na6(int i, vl4 vl4Var, ul7 ul7Var, ArrayList arrayList) {
        this.a = (byte) 14;
        this.b = i;
        this.c = vl4Var;
        this.e = ul7Var;
        this.d = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v0, types: [hb4] */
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
        hb4 hb4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                bb6 bb6Var = (bb6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                dg9 dg9Var = bb6Var.j1;
                ArrayList arrayList2 = bb6Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = bb6Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i4));
                }
                bb6Var.z2 = false;
                bb6Var.A2.b(bb6Var.e2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= dg9Var.getChildCount()) {
                        i = 0;
                    } else if (dg9Var.getChildAt(i5) instanceof za6) {
                        i = dg9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                bb6Var.s1();
                if (bb6Var.c2 >= 0 && i != 0) {
                    ((nb6) dg9Var.getLayoutManager()).g1(bb6Var.c2 + 1, i);
                }
                if (bb6Var.D2 == null) {
                    bb6Var.D2 = bb6.a1(bb6Var.Y1, bb6Var.a);
                }
                int max = Math.max(arrayList3.size(), bb6Var.D2.e);
                ya6 ya6Var = bb6Var.o2;
                if (ya6Var != null) {
                    ya6Var.j(max, false);
                    bb6Var.o2.setBagePosition(max / bb6Var.D2.f);
                    ya6 ya6Var2 = bb6Var.o2;
                    ya6Var2.I = true;
                    ya6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                pg6 pg6Var = (pg6) this.c;
                int i6 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (pg6Var.w) {
                    return;
                }
                if (!pg6Var.F && i6 == pg6Var.E) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(pg6Var.E))) {
                            pg6Var.v();
                        } else {
                            pg6Var.x();
                        }
                    } else if (tLObject instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                        lj7.s1(pg6Var.e).k4(groupcall.users, false);
                        lj7.s1(pg6Var.e).d4(groupcall.chats, false);
                        pg6Var.s = groupcall.call;
                        rv7.f(pg6Var.e).k(rv7.H2, Long.valueOf(pg6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            bg4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            bm.f3(new ng6(pg6Var, b));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            bm.f3(new ng6(pg6Var, (byte) 7));
                        }
                    }
                }
                if (pg6Var.I) {
                    Runnable runnable = pg6Var.J;
                    if (runnable != null) {
                        bm.r(runnable);
                    }
                    ng6 ng6Var = new ng6(pg6Var, b3);
                    pg6Var.J = ng6Var;
                    bm.g3(ng6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((hi6) this.c).f((ei6) this.d, null, true, this.b, (pg7) this.e);
                return;
            case 3:
                py6 py6Var = (py6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = py6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = py6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 4:
                w57 w57Var = (w57) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                mja mjaVar = (mja) this.e;
                v37 v37Var = w57Var.b;
                v37Var.y0();
                a37 M = v37Var.M(iBinder);
                kv2 kv2Var = M != null ? (kv2) ((pt) v37Var.c).get(M) : null;
                r10 = kv2Var != null ? kv2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.c) {
                        jha jhaVar = (jha) ((pt) r10.d).remove(Integer.valueOf(i8));
                        if (jhaVar != null) {
                            if (jhaVar.r.getClass() == mja.class) {
                                jhaVar.l(mjaVar);
                            } else {
                                jqd.f("SequencedFutureManager", "Type mismatch, expected " + jhaVar.r.getClass() + ", but was " + mja.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                w57 w57Var2 = (w57) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                s57 s57Var = (s57) this.e;
                int i9 = this.b;
                a37 M2 = w57Var2.b.M(iBinder2);
                if (M2 != null) {
                    s57Var.a(M2, i9);
                    return;
                }
                return;
            case 6:
                ((lj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((lj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((lj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((lj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                lj7 lj7Var = (lj7) this.c;
                to6 to6Var = (to6) this.d;
                to6 to6Var2 = (to6) this.e;
                int i10 = this.b;
                lj7Var.O1 = false;
                if (to6Var == null && to6Var2 == null) {
                    lj7Var.P1 = 0;
                    lj7Var.Q1 = null;
                    lj7Var.R1 = null;
                    return;
                }
                lj7Var.P1 = i10;
                lj7Var.Q1 = to6Var;
                lj7Var.R1 = to6Var2;
                if (lj7Var.S1 != null) {
                    Utilities.d.a(lj7Var.S1);
                    lj7Var.S1 = null;
                }
                if (lj7Var.G(false)) {
                    return;
                }
                lj7Var.S1 = new xg7(lj7Var, b2);
                Utilities.d.c(lj7Var.S1, Math.abs(lj7Var.getConnectionsManager().getCurrentTime() - lj7Var.P1) * 1000);
                return;
            case 11:
                lj7 lj7Var2 = (lj7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i11 = this.b;
                mi7 mi7Var = (mi7) this.e;
                if (!(tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    mi7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                lj7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                lj7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = lj7Var2.f0;
                mi7 mi7Var2 = new mi7();
                mi7Var2.a = false;
                mi7Var2.b = System.currentTimeMillis();
                mi7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i11, mi7Var2);
                lj7Var2.getNotificationCenter().k(rv7.E5, Integer.valueOf(i11));
                return;
            case 12:
                zl7 zl7Var = (zl7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        zl7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = zl7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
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
                                            zl7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            zl7Var.p(e, true);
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
                ((mt7) this.c).j1((TLObject) this.d, (it7) this.e, this.b);
                return;
            case 14:
                mt7.J0(this.b, (vl4) this.c, (ul7) this.e, (ArrayList) this.d);
                return;
            case 15:
                TLObject tLObject3 = (TLObject) this.c;
                int i12 = this.b;
                TL_feed.TL_feed_setInterestCategories tL_feed_setInterestCategories = (TL_feed.TL_feed_setInterestCategories) this.d;
                iu7 iu7Var = (iu7) this.e;
                boolean z2 = tLObject3 instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList4 = tL_feed_setInterestCategories.category_ids;
                    TL_feed.TL_interestCategories f = eu7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        eu7.e(i12).r(i12);
                    }
                }
                iu7Var.a(Boolean.valueOf(z2));
                return;
            case 16:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof uwb)) {
                    notificationsCustomSettingsActivity.r0(true);
                    return;
                }
                String M0 = hi6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i13 >= 0 && i13 < arrayList5.size()) {
                    ((xx7) arrayList5.get(i13)).f = M0;
                }
                ((uwb) view).c(hi6.M0(2131743172, "Vibrate"), M0, true, true);
                return;
            case 17:
                boolean[] zArr = (boolean[]) this.c;
                zw0 zw0Var = (zw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i14 = this.b;
                az7.a = null;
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
                a1b a1bVar = (a1b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i15 = this.b;
                a1bVar.run();
                v18.x(tL_starGiftUnique, hi6.a0(null, null, 2131749440, str3), null);
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                bm.g3(new bx1(i15, 0, 0L, str4, false), v18.b[0]);
                return;
            case 19:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = hi6.M0(2131747287, null);
                alertDialog$Builder.a.U = hi6.M0(2131747288, null);
                alertDialog$Builder.j(hi6.M0(2131751557, null), new ao((Object) passkeysActivity, (Object) passkey, (Object) str5, i16, (byte) 6));
                alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                Context context = (Context) this.c;
                int i17 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                qmc qmcVar = (qmc) this.e;
                de deVar = new de(3, null, context);
                deVar.r(500L);
                deVar.setOnCancelListener(new jr2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped(registerpasskey, new tc((byte) 0), new bh7(deVar, qmcVar, b)), qmcVar, (byte) 1));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                vt5 vt5Var = (vt5) this.d;
                int i18 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.f9;
                try {
                    try {
                        gb4 gb4Var = new gb4(a.b);
                        gb4Var.g(0);
                        gb4Var.f(0);
                        gb4Var.b = false;
                        hb4Var = gb4Var.a();
                        if (hb4Var.c.k()) {
                            lp3 lp3Var = new lp3((byte) 4);
                            Bitmap bitmap = vt5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            lp3Var.d = bitmap;
                            ae0 ae0Var = (ae0) lp3Var.b;
                            ae0Var.a = width;
                            ae0Var.b = height;
                            ae0Var.c = i18;
                            bm.f3(new hy6((Object) photoViewer, (Object) str6, hb4Var.h(lp3Var).size() != 0, (byte) 13));
                        } else {
                            if (o21.a) {
                                bg4.d("face detection is not operational");
                            }
                            bm.f3(new ua8(photoViewer, vt5Var, str6, b3));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    bg4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                hb4Var.d();
                return;
            case 22:
                kk8 kk8Var = (kk8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                to6 to6Var3 = (to6) this.e;
                m41.v(kk8Var.S2.E, null, frameLayout, to6Var3.m(), to6Var3.m() == 1 ? ((TLRPC.Dialog) to6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 23:
                dk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 24:
                ((j99) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 25:
                j99 j99Var = (j99) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i19 = this.b;
                j99Var.W4 = false;
                if (j99Var.X4 == null) {
                    j99Var.X4 = bitmap2;
                    j99Var.Y4 = iArr2;
                    j99Var.Z4 = i19;
                    return;
                }
                return;
            case 26:
                da9 da9Var = (da9) this.c;
                ArrayList arrayList6 = da9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i20 = this.b;
                int i21 = da9Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    ca9 c = da9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        ca9 ca9Var = new ca9();
                        ca9Var.a = message.quick_reply_shortcut_id;
                        ca9Var.d = message.id;
                        ab7 ab7Var = new ab7(i21, message, false, true);
                        ca9Var.e = ab7Var;
                        ab7Var.r0(false);
                        if (str7 != null) {
                            ca9Var.b = str7;
                            da9Var.a(str7);
                        }
                        ca9Var.e.l(i20, str7);
                        ca9Var.f = 1;
                        arrayList6.add(ca9Var);
                        for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                            ((ca9) arrayList6.get(i22)).c = i22;
                        }
                        zl7 a0 = zl7.a0(i21);
                        a0.a.b(new wz8((Object) a0, (Object) ca9Var, (byte) 21));
                        rv7.f(i21).k(rv7.H1, new Object[0]);
                    } else {
                        int i23 = c.d;
                        int i24 = message.id;
                        if (i23 == i24) {
                            c.d = i24;
                            ab7 ab7Var2 = new ab7(i21, message, false, true);
                            c.e = ab7Var2;
                            ab7Var2.r0(false);
                            da9Var.l();
                            rv7.f(i21).k(rv7.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            da9Var.l();
                            rv7.f(i21).k(rv7.H1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i20 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    zl7.a0(i21).n1(arrayList7, true, true, false, kt3.q(i21).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = dlc.h(i21).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new ab7(i21, message, true, true));
                    lj7.s1(i21).A5(5, e8, arrayList8);
                    return;
                }
                return;
            case 27:
                xl9 xl9Var = (xl9) this.c;
                int i25 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str8 = (String) this.e;
                HashMap hashMap = xl9Var.n;
                HashMap hashMap2 = xl9Var.p;
                HashMap hashMap3 = xl9Var.o;
                ArrayList arrayList9 = xl9Var.i;
                ArrayList arrayList10 = xl9Var.h;
                ArrayList arrayList11 = xl9Var.g;
                xmc xmcVar = xl9Var.d;
                int i26 = xl9Var.a;
                ArrayList arrayList12 = xl9Var.e;
                if (i25 == xl9Var.B) {
                    xl9Var.A = -1;
                    if (!(tLObject4 instanceof TL_stars.resaleStarGifts)) {
                        xl9Var.y = false;
                        xl9Var.z = true;
                        if (xmcVar != null) {
                            xmcVar.a(Boolean.valueOf(TextUtils.isEmpty(str8)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    lj7.s1(i26).k4(resalestargifts.users, false);
                    lj7.s1(i26).d4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str8)) {
                        arrayList12.clear();
                        xl9Var.v = 0;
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
                            if (s4b.A1(i26, tL_starGiftUnique2) || (xl9Var.w && v18.p(tL_starGiftUnique2))) {
                                xl9Var.v++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str8 = str9;
                        z = z4;
                    }
                    String str10 = str8;
                    boolean z5 = z;
                    xl9Var.f = Math.max(arrayList12.size(), resalestargifts.count - xl9Var.v);
                    xl9Var.z = arrayList12.size() >= xl9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    xl9Var.r = resalestargifts.next_offset;
                    xl9Var.y = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(d7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList10.addAll(d7b.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList9.addAll(d7b.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        xl9Var.j = resalestargifts.attributes_hash;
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
                    if (xmcVar != null) {
                        xmcVar.a(Boolean.valueOf(z5));
                        return;
                    }
                    return;
                }
                return;
            case 28:
                l5a.c(((l5a) this.c).getContext(), this.b, ((i5a) this.d).a.g(), (yxb) this.e);
                return;
            default:
                s6a s6aVar = (s6a) this.c;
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
                s6aVar.getMessagesStorage().f2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                bm.f3(new iy8(s6aVar, message2, i28, b3));
                return;
        }
    }

    public /* synthetic */ na6(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 23;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    public /* synthetic */ na6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ na6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ na6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
