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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ua6(int i, TLRPC.TL_error tL_error, e eVar, p4e p4eVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = p4eVar;
    }

    private final void a() {
        y5a y5aVar = (y5a) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        udd uddVar = (udd) this.e;
        ibc ibcVar = message.action;
        if (ibcVar instanceof TLRPC.TL_messageEncryptedAction) {
            TLRPC.DecryptedMessageAction decryptedMessageAction = ibcVar.encryptedAction;
            if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                uddVar.date = 0;
            }
        }
        y5aVar.getMessagesStorage().g2(message.random_id, 0L, Integer.valueOf(message.id), message.id, uddVar.date, 0, 0);
        nm.h3(new wz8((Object) y5aVar, (Object) message, this.b, (byte) 9));
    }

    private final void b() {
        rzc rzcVar = (rzc) this.c;
        pv0 pv0Var = (pv0) this.d;
        qzc qzcVar = (qzc) this.e;
        if (rzcVar == null) {
            pv0Var.a(Boolean.FALSE, "cancelled");
        } else {
            uka.b(this.b, qzcVar, rzcVar, pv0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v0, types: [cc4] */
    /* JADX WARN: Type inference failed for: r10v6, types: [l01] */
    /* JADX WARN: Type inference failed for: r10v7, types: [l01] */
    /* JADX WARN: Type inference failed for: r2v61, types: [int] */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v66, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v68, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v110 */
    /* JADX WARN: Type inference failed for: r3v111 */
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
    /* JADX WARN: Type inference failed for: r4v22, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object[]] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        byte b = 5;
        cc4 cc4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                gb6 gb6Var = (gb6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                jcd jcdVar = (jcd) this.e;
                kf9 kf9Var = gb6Var.m1;
                ArrayList arrayList2 = gb6Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = gb6Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(jcdVar.chats.get(i4));
                }
                gb6Var.C2 = false;
                gb6Var.D2.b(gb6Var.h2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= kf9Var.getChildCount()) {
                        i = 0;
                    } else if (kf9Var.getChildAt(i5) instanceof eb6) {
                        i = kf9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                gb6Var.t1();
                if (gb6Var.f2 >= 0 && i != 0) {
                    ((tb6) kf9Var.getLayoutManager()).g1(gb6Var.f2 + 1, i);
                }
                if (gb6Var.G2 == null) {
                    gb6Var.G2 = gb6.b1(gb6Var.b2, gb6Var.a);
                }
                int max = Math.max(arrayList3.size(), gb6Var.G2.b);
                db6 db6Var = gb6Var.r2;
                if (db6Var != null) {
                    db6Var.j(max, false);
                    gb6Var.r2.setBagePosition(max / gb6Var.G2.c);
                    db6 db6Var2 = gb6Var.r2;
                    db6Var2.L = true;
                    db6Var2.requestLayout();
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
                if (!sg6Var.I && i6 == sg6Var.H) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(sg6Var.H))) {
                            sg6Var.v();
                        } else {
                            sg6Var.x();
                        }
                    } else if (tLObject instanceof ogd) {
                        ogd ogdVar = (ogd) tLObject;
                        gj7.w1(sg6Var.e).q4(ogdVar.users, false);
                        gj7.w1(sg6Var.e).j4(ogdVar.chats, false);
                        sg6Var.s = ogdVar.call;
                        yv7.f(sg6Var.e).k(yv7.H2, Long.valueOf(sg6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            tg4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            nm.h3(new qg6(sg6Var, (byte) 6));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            nm.h3(new qg6(sg6Var, (byte) 7));
                        }
                    }
                }
                if (sg6Var.L) {
                    Runnable runnable = sg6Var.M;
                    if (runnable != null) {
                        nm.r(runnable);
                    }
                    qg6 qg6Var = new qg6(sg6Var, (byte) 8);
                    sg6Var.M = qg6Var;
                    nm.i3(qg6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((ki6) this.c).f((hi6) this.d, null, true, this.b, (eg7) this.e);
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
                    tg4.g(e, true);
                    return;
                }
            case 4:
                x57 x57Var = (x57) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                mia miaVar = (mia) this.e;
                bl2 bl2Var = x57Var.b;
                bl2Var.K();
                c37 u = bl2Var.u(iBinder);
                tu2 tu2Var = u != null ? (tu2) ((bu) bl2Var.c).get(u) : null;
                r10 = tu2Var != null ? tu2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.d) {
                        pga pgaVar = (pga) ((bu) r10.e).remove(Integer.valueOf(i8));
                        if (pgaVar != null) {
                            if (pgaVar.r.getClass() == mia.class) {
                                pgaVar.l(miaVar);
                            } else {
                                cdg.g("SequencedFutureManager", "Type mismatch, expected " + pgaVar.r.getClass() + ", but was " + mia.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                x57 x57Var2 = (x57) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                t57 t57Var = (t57) this.e;
                int i9 = this.b;
                c37 u2 = x57Var2.b.u(iBinder2);
                if (u2 != null) {
                    t57Var.a(u2, i9);
                    return;
                }
                return;
            case 6:
                ((gj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (vyd) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((gj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (tzd) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((gj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (yzd) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((gj7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (izd) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                gj7 gj7Var = (gj7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i10 = this.b;
                ji7 ji7Var = (ji7) this.e;
                if (!(tLObject2 instanceof w6d)) {
                    ji7Var.a = false;
                    return;
                }
                w6d w6dVar = (w6d) tLObject2;
                gj7Var.j4(w6dVar.chats, false);
                gj7Var.q4(w6dVar.users, false);
                SparseArray sparseArray = gj7Var.i0;
                ji7 ji7Var2 = new ji7();
                ji7Var2.a = false;
                ji7Var2.b = System.currentTimeMillis();
                ji7Var2.c = w6dVar;
                sparseArray.put(i10, ji7Var2);
                gj7Var.getNotificationCenter().k(yv7.I5, Integer.valueOf(i10));
                return;
            case 11:
                gj7 gj7Var2 = (gj7) this.c;
                xo6 xo6Var = (xo6) this.d;
                xo6 xo6Var2 = (xo6) this.e;
                int i11 = this.b;
                gj7Var2.R1 = false;
                if (xo6Var == null && xo6Var2 == null) {
                    gj7Var2.S1 = 0;
                    gj7Var2.T1 = null;
                    gj7Var2.U1 = null;
                    return;
                }
                gj7Var2.S1 = i11;
                gj7Var2.T1 = xo6Var;
                gj7Var2.U1 = xo6Var2;
                if (gj7Var2.V1 != null) {
                    Utilities.d.a(gj7Var2.V1);
                    gj7Var2.V1 = null;
                }
                if (gj7Var2.G(false)) {
                    return;
                }
                gj7Var2.V1 = new yg7(gj7Var2, b);
                Utilities.d.c(gj7Var2.V1, Math.abs(gj7Var2.getConnectionsManager().getCurrentTime() - gj7Var2.S1) * 1000);
                return;
            case 12:
                xl7 xl7Var = (xl7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        xl7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = xl7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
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
                                    r3 = readInt32 == 911761060 ? jad.a(byteBufferValue, readInt32, false) : kad.TLdeserialize(byteBufferValue, readInt32, false);
                                    try {
                                        byteBufferValue.reuse();
                                        r3 = r3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        try {
                                            xl7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            xl7Var.p(e, true);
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
                TLObject tLObject3 = (TLObject) this.c;
                int i12 = this.b;
                mud mudVar = (mud) this.d;
                nu7 nu7Var = (nu7) this.e;
                boolean d = emb.d(hqb.b, tLObject3);
                if (d) {
                    ArrayList<Integer> arrayList4 = mudVar.category_ids;
                    d8d f = ju7.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        ju7.e(i12).r(i12);
                    }
                }
                nu7Var.a(Boolean.valueOf(d));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof rhe)) {
                    notificationsCustomSettingsActivity.y0(true);
                    return;
                }
                String M0 = ki6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i13 >= 0 && i13 < arrayList5.size()) {
                    ((fy7) arrayList5.get(i13)).f = M0;
                }
                ((rhe) view).c(ki6.M0(2131743063, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                hx0 hx0Var = (hx0) this.d;
                h2e h2eVar = (h2e) this.e;
                int i14 = this.b;
                hz7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (hx0Var != null) {
                    boolean z2 = hx0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    hx0Var.v("oauth_result_failed", jSONObject);
                }
                if (h2eVar == null || TextUtils.isEmpty(h2eVar.url)) {
                    return;
                }
                bwd bwdVar = new bwd();
                bwdVar.url = h2eVar.url;
                ConnectionsManager.getInstance(i14).sendRequest(bwdVar, null);
                return;
            case 16:
                lza lzaVar = (lza) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i15 = this.b;
                lzaVar.run();
                d28.x(tL_starGiftUnique, ki6.a0(null, null, 2131749373, str3), null);
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                nm.i3(new zw1(i15, 0, 0L, str4, false), d28.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                uhc uhcVar = (uhc) this.d;
                String str5 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = ki6.M0(2131747210, null);
                alertDialog$Builder.a.X = ki6.M0(2131747211, null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new no((Object) passkeysActivity, (Object) uhcVar, (Object) str5, i16, (byte) 6));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i17 = this.b;
                mld mldVar = (mld) this.d;
                w7f w7fVar = (w7f) this.e;
                ze zeVar = new ze(3, null, context);
                zeVar.r(500L);
                zeVar.setOnCancelListener(new uq2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped(mldVar, new lc((byte) 0), new yf7(zeVar, w7fVar, (byte) 8)), w7fVar, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                au5 au5Var = (au5) this.d;
                int i18 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    try {
                        bc4 bc4Var = new bc4(a.b);
                        bc4Var.g(0);
                        bc4Var.f(0);
                        bc4Var.b = false;
                        cc4Var = bc4Var.a();
                        byte b2 = 14;
                        if (cc4Var.c.k()) {
                            bl2 bl2Var2 = new bl2((byte) 12);
                            Bitmap bitmap = au5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            bl2Var2.d = bitmap;
                            qe0 qe0Var = (qe0) bl2Var2.b;
                            qe0Var.a = width;
                            qe0Var.b = height;
                            qe0Var.c = i18;
                            nm.h3(new dy6(photoViewer, str6, cc4Var.h(bl2Var2).size() != 0, b2));
                        } else {
                            if (y21.a) {
                                tg4.d("face detection is not operational");
                            }
                            nm.h3(new o28(photoViewer, au5Var, str6, b2));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    tg4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                cc4Var.d();
                return;
            case 20:
                dk8 dk8Var = (dk8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                xo6 xo6Var3 = (xo6) this.e;
                u41.v(dk8Var.V2.H, null, frameLayout, xo6Var3.m(), xo6Var3.m() == 1 ? ((yxb) xo6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                qk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (p4e) this.e, new Object[0]);
                return;
            case 22:
                ((w89) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                w89 w89Var = (w89) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i19 = this.b;
                w89Var.Z4 = false;
                if (w89Var.a5 == null) {
                    w89Var.a5 = bitmap2;
                    w89Var.b5 = iArr2;
                    w89Var.c5 = i19;
                    return;
                }
                return;
            case 24:
                q99 q99Var = (q99) this.c;
                ArrayList arrayList6 = q99Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i20 = this.b;
                int i21 = q99Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    p99 c = q99Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        p99 p99Var = new p99();
                        p99Var.a = message.quick_reply_shortcut_id;
                        p99Var.d = message.id;
                        xa7 xa7Var = new xa7(i21, message, false, true);
                        p99Var.e = xa7Var;
                        xa7Var.s0(false);
                        if (str7 != null) {
                            p99Var.b = str7;
                            q99Var.a(str7);
                        }
                        p99Var.e.l(i20, str7);
                        p99Var.f = 1;
                        arrayList6.add(p99Var);
                        for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                            ((p99) arrayList6.get(i22)).c = i22;
                        }
                        xl7 b0 = xl7.b0(i21);
                        b0.a.b(new e89(b0, p99Var, b));
                        yv7.f(i21).k(yv7.H1, new Object[0]);
                    } else {
                        int i23 = c.d;
                        int i24 = message.id;
                        if (i23 == i24) {
                            c.d = i24;
                            xa7 xa7Var2 = new xa7(i21, message, false, true);
                            c.e = xa7Var2;
                            xa7Var2.s0(false);
                            q99Var.l();
                            yv7.f(i21).k(yv7.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            q99Var.l();
                            yv7.f(i21).k(yv7.H1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i20 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    xl7.b0(i21).o1(arrayList7, true, true, false, au3.q(i21).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = b6f.h(i21).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new xa7(i21, message, true, true));
                    gj7.w1(i21).G5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                dl9 dl9Var = (dl9) this.c;
                int i25 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str8 = (String) this.e;
                HashMap hashMap = dl9Var.o;
                HashMap hashMap2 = dl9Var.q;
                HashMap hashMap3 = dl9Var.p;
                d8f d8fVar = dl9Var.d;
                ArrayList arrayList9 = dl9Var.j;
                ArrayList arrayList10 = dl9Var.i;
                ArrayList arrayList11 = dl9Var.h;
                ArrayList arrayList12 = dl9Var.e;
                int i26 = dl9Var.a;
                if (i25 == dl9Var.C) {
                    dl9Var.B = -1;
                    if (!(tLObject4 instanceof TL_stars.resaleStarGifts)) {
                        dl9Var.z = false;
                        dl9Var.A = true;
                        if (d8fVar != null) {
                            d8fVar.a(Boolean.valueOf(TextUtils.isEmpty(str8)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject4;
                    gj7.w1(i26).q4(resalestargifts.users, false);
                    gj7.w1(i26).j4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str8)) {
                        arrayList12.clear();
                        dl9Var.g = 0;
                        dl9Var.w = 0;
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
                        boolean z3 = z;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift2;
                            if (c3b.D1(i26, tL_starGiftUnique2) || (dl9Var.x && d28.p(tL_starGiftUnique2))) {
                                dl9Var.w++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str8 = str9;
                        z = z3;
                    }
                    String str10 = str8;
                    boolean z4 = z;
                    dl9Var.f = Math.max(arrayList12.size(), resalestargifts.count - dl9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        dl9Var.g = resalestargifts.unlisted_count;
                    }
                    dl9Var.A = arrayList12.size() >= dl9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    dl9Var.s = resalestargifts.next_offset;
                    dl9Var.z = false;
                    ArrayList<fpc> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(o5b.j(resalestargifts.attributes, tpc.class));
                        arrayList10.addAll(o5b.j(resalestargifts.attributes, rpc.class));
                        arrayList9.addAll(o5b.j(resalestargifts.attributes, xpc.class));
                        dl9Var.k = resalestargifts.attributes_hash;
                        if (dl9Var.b.isEmpty() && dl9Var.k != 0) {
                            jo4 jo4Var = new jo4();
                            ArrayList arrayList15 = (ArrayList) jo4Var.b;
                            ArrayList arrayList16 = (ArrayList) jo4Var.d;
                            ArrayList arrayList17 = (ArrayList) jo4Var.c;
                            jo4Var.a = dl9Var.k;
                            arrayList17.addAll(arrayList11);
                            arrayList16.addAll(arrayList10);
                            arrayList15.addAll(arrayList9);
                            dl9.F[i26] = jo4Var;
                            dl9.G[i26] = true;
                            ArrayList arrayList18 = new ArrayList();
                            arrayList18.addAll(arrayList17);
                            arrayList18.addAll(arrayList16);
                            arrayList18.addAll(arrayList15);
                            xl7 b02 = xl7.b0(i26);
                            b02.a.b(new d89(arrayList18, b02, jo4Var));
                        }
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str10)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<gpc> arrayList19 = resalestargifts.counters;
                        int size2 = arrayList19.size();
                        int i27 = 0;
                        while (i27 < size2) {
                            gpc gpcVar = arrayList19.get(i27);
                            i27++;
                            gpc gpcVar2 = gpcVar;
                            hpc hpcVar = gpcVar2.attribute;
                            if (hpcVar instanceof ipc) {
                                hashMap3.put(Integer.valueOf(hpcVar.backdrop_id), Integer.valueOf(gpcVar2.count));
                            } else if (hpcVar instanceof kpc) {
                                hashMap2.put(Long.valueOf(hpcVar.document_id), Integer.valueOf(gpcVar2.count));
                            } else if (hpcVar instanceof jpc) {
                                hashMap.put(Long.valueOf(hpcVar.document_id), Integer.valueOf(gpcVar2.count));
                            }
                        }
                    }
                    if (d8fVar != null) {
                        d8fVar.a(Boolean.valueOf(z4));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                r4a.c(((r4a) this.c).getContext(), this.b, ((o4a) this.d).a.g(), (wie) this.e);
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                ela elaVar = (ela) this.c;
                ala alaVar = (ala) this.e;
                int i28 = this.b;
                ArrayList arrayList20 = (ArrayList) this.d;
                ArrayList arrayList21 = elaVar.c;
                boolean z5 = alaVar != null;
                elaVar.d = z5;
                if (!z5 || i28 < 0 || i28 >= arrayList21.size()) {
                    elaVar.i = arrayList20;
                } else {
                    elaVar.a++;
                    ((dla) arrayList21.get(i28)).c++;
                    elaVar.g.edit().putInt(emb.j(i28, "score"), ((dla) arrayList21.get(i28)).c).putInt("scoreall", elaVar.a).apply();
                    elaVar.i = null;
                }
                elaVar.e.a(alaVar);
                return;
        }
    }

    public /* synthetic */ ua6(ela elaVar, ala alaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = elaVar;
        this.e = alaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ ua6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ua6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ua6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
