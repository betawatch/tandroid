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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ a56(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 20;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v53, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v58, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v60, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v35, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r4v28, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [t84] */
    /* JADX WARN: Type inference failed for: r8v1, types: [wy0] */
    /* JADX WARN: Type inference failed for: r8v2, types: [wy0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        TLRPC.WebPage webPage;
        byte b = 7;
        byte b2 = 4;
        byte b3 = 5;
        t84 t84Var = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                o56 o56Var = (o56) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i2 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                l99 l99Var = o56Var.n1;
                ArrayList arrayList2 = o56Var.v2;
                arrayList2.clear();
                ArrayList arrayList3 = o56Var.u2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i3));
                }
                o56Var.D2 = false;
                o56Var.E2.b(o56Var.i2 + 4);
                int i4 = 0;
                while (true) {
                    if (i4 >= l99Var.getChildCount()) {
                        i = 0;
                    } else if (l99Var.getChildAt(i4) instanceof m56) {
                        i = l99Var.getChildAt(i4).getTop();
                    } else {
                        i4++;
                    }
                }
                o56Var.y1();
                if (o56Var.g2 >= 0 && i != 0) {
                    ((a66) l99Var.getLayoutManager()).g1(o56Var.g2 + 1, i);
                }
                if (o56Var.H2 == null) {
                    o56Var.H2 = o56.g1(o56Var.c2, o56Var.a);
                }
                int max = Math.max(arrayList3.size(), o56Var.H2.e);
                l56 l56Var = o56Var.s2;
                if (l56Var != null) {
                    l56Var.j(max, false);
                    o56Var.s2.setBagePosition(max / o56Var.H2.f);
                    l56 l56Var2 = o56Var.s2;
                    l56Var2.I = true;
                    l56Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                ab6 ab6Var = (ab6) this.c;
                int i5 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (ab6Var.w) {
                    return;
                }
                if (!ab6Var.F && i5 == ab6Var.E) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(ab6Var.E))) {
                            ab6Var.v();
                        } else {
                            ab6Var.x();
                        }
                    } else if (tLObject instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                        ce7.s1(ab6Var.e).j4(groupcall.users, false);
                        ce7.s1(ab6Var.e).c4(groupcall.chats, false);
                        ab6Var.s = groupcall.call;
                        ep7.f(ab6Var.e).k(ep7.G2, Long.valueOf(ab6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            yc4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            gl.d3(new ya6(ab6Var, (byte) 6));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            gl.d3(new ya6(ab6Var, b));
                        }
                    }
                }
                if (ab6Var.I) {
                    Runnable runnable = ab6Var.J;
                    if (runnable != null) {
                        gl.r(runnable);
                    }
                    ya6 ya6Var = new ya6(ab6Var, (byte) 8);
                    ab6Var.J = ya6Var;
                    gl.e3(ya6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((sc6) this.c).f((qc6) this.d, null, true, this.b, (hb7) this.e);
                return;
            case 3:
                ot6 ot6Var = (ot6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i6 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = ot6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = ot6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 4:
                w07 w07Var = (w07) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i7 = this.b;
                tca tcaVar = (tca) this.e;
                vy6 vy6Var = w07Var.b;
                vy6Var.D0();
                by6 M = vy6Var.M(iBinder);
                dt2 dt2Var = M != null ? (dt2) ((ps) vy6Var.c).get(M) : null;
                r8 = dt2Var != null ? dt2Var.b : 0;
                if (r8 != 0) {
                    synchronized (r8.c) {
                        waa waaVar = (waa) ((ps) r8.d).remove(Integer.valueOf(i7));
                        if (waaVar != null) {
                            if (waaVar.r.getClass() == tca.class) {
                                waaVar.l(tcaVar);
                            } else {
                                bid.f("SequencedFutureManager", "Type mismatch, expected " + waaVar.r.getClass() + ", but was " + tca.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                w07 w07Var2 = (w07) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                s07 s07Var = (s07) this.e;
                int i8 = this.b;
                by6 M2 = w07Var2.b.M(iBinder2);
                if (M2 != null) {
                    s07Var.a(M2, i8);
                    return;
                }
                return;
            case 6:
                ((ce7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((ce7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((ce7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((ce7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                ce7 ce7Var = (ce7) this.c;
                ej6 ej6Var = (ej6) this.d;
                ej6 ej6Var2 = (ej6) this.e;
                int i9 = this.b;
                ce7Var.M1 = false;
                if (ej6Var == null && ej6Var2 == null) {
                    ce7Var.N1 = 0;
                    ce7Var.O1 = null;
                    ce7Var.P1 = null;
                    return;
                }
                ce7Var.N1 = i9;
                ce7Var.O1 = ej6Var;
                ce7Var.P1 = ej6Var2;
                if (ce7Var.Q1 != null) {
                    Utilities.d.a(ce7Var.Q1);
                    ce7Var.Q1 = null;
                }
                if (ce7Var.G(false)) {
                    return;
                }
                ce7Var.Q1 = new xb7(ce7Var, b);
                Utilities.d.d(ce7Var.Q1, Math.abs(ce7Var.getConnectionsManager().getCurrentTime() - ce7Var.N1) * 1000);
                return;
            case 11:
                ce7 ce7Var2 = (ce7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i10 = this.b;
                fd7 fd7Var = (fd7) this.e;
                if (!(tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    fd7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                ce7Var2.c4(tL_chatlists_chatlistUpdates.chats, false);
                ce7Var2.j4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = ce7Var2.d0;
                fd7 fd7Var2 = new fd7();
                fd7Var2.a = false;
                fd7Var2.b = System.currentTimeMillis();
                fd7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i10, fd7Var2);
                ce7Var2.getNotificationCenter().k(ep7.C5, Integer.valueOf(i10));
                return;
            case 12:
                rg7 rg7Var = (rg7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        rg7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = rg7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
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
                                            rg7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            rg7Var.p(e, true);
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
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i11 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof gpb)) {
                    notificationsCustomSettingsActivity.o0(true);
                    return;
                }
                String M0 = sc6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i11 >= 0 && i11 < arrayList4.size()) {
                    ((lr7) arrayList4.get(i11)).f = M0;
                }
                ((gpb) view).c(sc6.M0(2131743261, "Vibrate"), M0, true, true);
                return;
            case 14:
                boolean[] zArr = (boolean[]) this.c;
                rv0 rv0Var = (rv0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i12 = this.b;
                ps7.a = null;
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
                ConnectionsManager.getInstance(i12).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 15:
                vta vtaVar = (vta) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i13 = this.b;
                vtaVar.run();
                ev7.v(tL_starGiftUnique, sc6.a0(null, null, 2131749465, str3));
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                gl.e3(new wv1(i13, 0, 0L, str4, false), ev7.b[0]);
                return;
            case 16:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i14 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = sc6.M0(2131747364, null);
                alertDialog$Builder.a.U = sc6.M0(2131747365, null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new zm((Object) passkeysActivity, (Object) passkey, (Object) str5, i14, (byte) 6));
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 17:
                Context context = (Context) this.c;
                int i15 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                zec zecVar = (zec) this.e;
                hd hdVar = new hd(3, null, context);
                hdVar.q(500L);
                hdVar.setOnCancelListener(new hp2(i15, ConnectionsManager.getInstance(i15).sendRequestTyped(registerpasskey, new hc(r10 ? (byte) 1 : (byte) 0), new qb7(hdVar, zecVar, b3)), zecVar, b4));
                return;
            case 18:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                lo5 lo5Var = (lo5) this.d;
                int i16 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.d9;
                try {
                    try {
                        s84 s84Var = new s84(a.b);
                        s84Var.g(0);
                        s84Var.f(0);
                        s84Var.b = false;
                        t84Var = s84Var.a();
                        if (t84Var.c.k()) {
                            zm3 zm3Var = new zm3((byte) 4);
                            Bitmap bitmap = lo5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            zm3Var.d = bitmap;
                            rc0 rc0Var = (rc0) zm3Var.b;
                            rc0Var.a = width;
                            rc0Var.b = height;
                            rc0Var.c = i16;
                            gl.d3(new zs6((Object) photoViewer, (Object) str6, t84Var.h(zm3Var).size() != 0, (byte) 13));
                        } else {
                            if (g11.a) {
                                yc4.d("face detection is not operational");
                            }
                            gl.d3(new a88(photoViewer, lo5Var, str6, b2));
                        }
                    } catch (Exception e7) {
                        yc4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    t84Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r8.d();
                    }
                    throw th4;
                }
            case 19:
                td8 td8Var = (td8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                ej6 ej6Var3 = (ej6) this.e;
                e31.v(td8Var.W2.E, null, frameLayout, ej6Var3.m(), ej6Var3.m() == 1 ? ((TLRPC.Dialog) ej6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 20:
                ij.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 21:
                ((n29) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 22:
                n29 n29Var = (n29) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i17 = this.b;
                n29Var.W4 = false;
                if (n29Var.X4 == null) {
                    n29Var.X4 = bitmap2;
                    n29Var.Y4 = iArr2;
                    n29Var.Z4 = i17;
                    return;
                }
                return;
            case 23:
                j39 j39Var = (j39) this.c;
                ArrayList arrayList5 = j39Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i18 = this.b;
                int i19 = j39Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    i39 c = j39Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        i39 i39Var = new i39();
                        i39Var.a = message.quick_reply_shortcut_id;
                        i39Var.d = message.id;
                        y57 y57Var = new y57(i19, message, false, true);
                        i39Var.e = y57Var;
                        y57Var.r0(false);
                        if (str7 != null) {
                            i39Var.b = str7;
                            j39Var.a(str7);
                        }
                        i39Var.e.l(i18, str7);
                        i39Var.f = 1;
                        arrayList5.add(i39Var);
                        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
                            ((i39) arrayList5.get(i20)).c = i20;
                        }
                        rg7 a0 = rg7.a0(i19);
                        a0.a.c(new v19(a0, i39Var, b3));
                        ep7.f(i19).k(ep7.F1, new Object[0]);
                    } else {
                        int i21 = c.d;
                        int i22 = message.id;
                        if (i21 == i22) {
                            c.d = i22;
                            y57 y57Var2 = new y57(i19, message, false, true);
                            c.e = y57Var2;
                            y57Var2.r0(false);
                            j39Var.l();
                            ep7.f(i19).k(ep7.F1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            j39Var.l();
                            ep7.f(i19).k(ep7.F1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i18 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    rg7.a0(i19).k1(arrayList6, true, true, false, vq3.q(i19).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = pdc.h(i19).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new y57(i19, message, true, true));
                    ce7.s1(i19).z5(5, e8, arrayList7);
                    return;
                }
                return;
            case 24:
                zy9.c(((zy9) this.c).getContext(), this.b, ((wy9) this.d).a.g(), (kqb) this.e);
                return;
            case 25:
                h0a h0aVar = (h0a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i23 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                h0aVar.getMessagesStorage().c2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                gl.d3(new i59(h0aVar, message2, i23, b2));
                return;
            case 26:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                yt0 yt0Var = (yt0) this.d;
                int i24 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    yt0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    bfa.b(i24, user, userFull, yt0Var);
                    return;
                }
            case 27:
                kfa kfaVar = (kfa) this.c;
                gfa gfaVar = (gfa) this.e;
                int i25 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = kfaVar.c;
                boolean z2 = gfaVar != null;
                kfaVar.d = z2;
                if (!z2 || i25 < 0 || i25 >= arrayList9.size()) {
                    kfaVar.i = arrayList8;
                } else {
                    kfaVar.a++;
                    ((jfa) arrayList9.get(i25)).c++;
                    kfaVar.g.edit().putInt(ck9.k(i25, "score"), ((jfa) arrayList9.get(i25)).c).putInt("scoreall", kfaVar.a).apply();
                    kfaVar.i = null;
                }
                kfaVar.e.a(gfaVar);
                return;
            case 28:
                fha fhaVar = (fha) this.c;
                int i26 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                String str8 = (String) this.e;
                HashMap hashMap = fhaVar.w;
                if (i26 != fhaVar.E) {
                    return;
                }
                fhaVar.y = 0;
                if (tLObject3 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject3;
                    ce7.s1(fhaVar.c).j4(webpagepreview.users, false);
                    ce7.s1(fhaVar.c).c4(webpagepreview.chats, false);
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
                            hashMap.put(str8, webPage);
                            fhaVar.x = webPage;
                            fha.a(fhaVar.a[0], webPage, str8);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            fhaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            fhaVar.x = null;
                            if (fhaVar.b != 0) {
                                fhaVar.b = (byte) 0;
                                eha ehaVar = fhaVar.I;
                                if (ehaVar != null) {
                                    ((gh3) ehaVar).g(0);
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
                ij.c0(this.b, (TLRPC.TL_error) this.d, ((sla) this.c).y1, (TLRPC.TL_messages_editMessage) this.e, new Object[0]);
                return;
        }
    }

    public /* synthetic */ a56(kfa kfaVar, gfa gfaVar, int i, ArrayList arrayList) {
        this.a = (byte) 27;
        this.c = kfaVar;
        this.e = gfaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ a56(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ a56(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ a56(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
