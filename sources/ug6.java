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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ug6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ug6(int i, TLRPC.TL_error tL_error, e eVar, hbd hbdVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = hbdVar;
    }

    private final void a() {
        uea ueaVar = (uea) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        bmc bmcVar = (bmc) this.e;
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
            TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
            if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                bmcVar.date = 0;
            }
        }
        ueaVar.getMessagesStorage().g2(message.random_id, 0L, Integer.valueOf(message.id), message.id, bmcVar.date, 0, 0);
        an.h3(new q79((Object) ueaVar, (Object) message, this.b, (byte) 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:238:0x06a0  */
    /* JADX WARN: Type inference failed for: r10v0, types: [rf4] */
    /* JADX WARN: Type inference failed for: r10v7, types: [m11] */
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
        byte b = 7;
        rf4 rf4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                ih6 ih6Var = (ih6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                blc blcVar = (blc) this.e;
                pn9 pn9Var = ih6Var.m1;
                ArrayList arrayList2 = ih6Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = ih6Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(blcVar.chats.get(i4));
                }
                ih6Var.C2 = false;
                ih6Var.D2.b(ih6Var.h2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= pn9Var.getChildCount()) {
                        i = 0;
                    } else if (pn9Var.getChildAt(i5) instanceof gh6) {
                        i = pn9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                ih6Var.t1();
                if (ih6Var.f2 >= 0 && i != 0) {
                    ((vh6) pn9Var.getLayoutManager()).g1(ih6Var.f2 + 1, i);
                }
                if (ih6Var.G2 == null) {
                    ih6Var.G2 = ih6.b1(ih6Var.b2, ih6Var.a);
                }
                int max = Math.max(arrayList3.size(), ih6Var.G2.b);
                fh6 fh6Var = ih6Var.r2;
                if (fh6Var != null) {
                    fh6Var.j(max, false);
                    ih6Var.r2.setBagePosition(max / ih6Var.G2.c);
                    fh6 fh6Var2 = ih6Var.r2;
                    fh6Var2.L = true;
                    fh6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                wm6 wm6Var = (wm6) this.c;
                int i6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (wm6Var.w) {
                    return;
                }
                if (!wm6Var.I && i6 == wm6Var.H) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(wm6Var.H))) {
                            wm6Var.v();
                        } else {
                            wm6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        wp7.w1(wm6Var.e).q4(groupcall.users, false);
                        wp7.w1(wm6Var.e).j4(groupcall.chats, false);
                        wm6Var.s = groupcall.call;
                        q28.f(wm6Var.e).k(q28.H2, Long.valueOf(wm6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            lk4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            an.h3(new um6(wm6Var, (byte) 6));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            an.h3(new um6(wm6Var, b));
                        }
                    }
                }
                if (wm6Var.L) {
                    Runnable runnable = wm6Var.M;
                    if (runnable != null) {
                        an.r(runnable);
                    }
                    um6 um6Var = new um6(wm6Var, (byte) 8);
                    wm6Var.M = um6Var;
                    an.i3(um6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((oo6) this.c).f((lo6) this.d, null, true, this.b, (an7) this.e);
                return;
            case 3:
                c57 c57Var = (c57) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = c57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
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
                        SQLitePreparedStatement executeFast2 = c57Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 4:
                gc7 gc7Var = (gc7) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                vra vraVar = (vra) this.e;
                fa7 fa7Var = gc7Var.b;
                fa7Var.L0();
                l97 L = fa7Var.L(iBinder);
                kx2 kx2Var = L != null ? (kx2) ((pu) fa7Var.c).get(L) : null;
                r10 = kx2Var != null ? kx2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.c) {
                        tpa tpaVar = (tpa) ((pu) r10.d).remove(Integer.valueOf(i8));
                        if (tpaVar != null) {
                            if (tpaVar.r.getClass() == vra.class) {
                                tpaVar.l(vraVar);
                            } else {
                                flf.g("SequencedFutureManager", "Type mismatch, expected " + tpaVar.r.getClass() + ", but was " + vra.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                gc7 gc7Var2 = (gc7) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                cc7 cc7Var = (cc7) this.e;
                int i9 = this.b;
                l97 L2 = gc7Var2.b.L(iBinder2);
                if (L2 != null) {
                    cc7Var.a(L2, i9);
                    return;
                }
                return;
            case 6:
                ((wp7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (m5d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((wp7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (l6d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((wp7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (q6d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((wp7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (a6d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                wp7 wp7Var = (wp7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i10 = this.b;
                yo7 yo7Var = (yo7) this.e;
                if (!(tLObject3 instanceof nhc)) {
                    yo7Var.a = false;
                    return;
                }
                nhc nhcVar = (nhc) tLObject3;
                wp7Var.j4(nhcVar.chats, false);
                wp7Var.q4(nhcVar.users, false);
                SparseArray sparseArray = wp7Var.i0;
                yo7 yo7Var2 = new yo7();
                yo7Var2.a = false;
                yo7Var2.b = System.currentTimeMillis();
                yo7Var2.c = nhcVar;
                sparseArray.put(i10, yo7Var2);
                wp7Var.getNotificationCenter().k(q28.I5, Integer.valueOf(i10));
                return;
            case 11:
                wp7 wp7Var2 = (wp7) this.c;
                dv6 dv6Var = (dv6) this.d;
                dv6 dv6Var2 = (dv6) this.e;
                int i11 = this.b;
                wp7Var2.R1 = false;
                if (dv6Var == null && dv6Var2 == null) {
                    wp7Var2.S1 = 0;
                    wp7Var2.T1 = null;
                    wp7Var2.U1 = null;
                    return;
                }
                wp7Var2.S1 = i11;
                wp7Var2.T1 = dv6Var;
                wp7Var2.U1 = dv6Var2;
                if (wp7Var2.V1 != null) {
                    Utilities.d.a(wp7Var2.V1);
                    wp7Var2.V1 = null;
                }
                if (wp7Var2.G(false)) {
                    return;
                }
                wp7Var2.V1 = new in7(wp7Var2, b);
                Utilities.d.c(wp7Var2.V1, Math.abs(wp7Var2.getConnectionsManager().getCurrentTime() - wp7Var2.S1) * 1000);
                return;
            case 12:
                ms7 ms7Var = (ms7) this.c;
                int i12 = this.b;
                String str2 = (String) this.d;
                RequestDelegate requestDelegate = (RequestDelegate) this.e;
                try {
                    ms7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i12).stepThis().dispose();
                    sQLiteCursor = ms7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", str2);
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
                                                ms7Var.p(e, true);
                                                sQLiteCursor.dispose();
                                                requestDelegate.run(tLObject, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                ms7Var.p(e, true);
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
                        } catch (Throwable th2) {
                            th = th2;
                            tLObject = null;
                            requestDelegate.run(tLObject, null);
                            if (sQLiteCursor != null) {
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
                b1d b1dVar = (b1d) this.d;
                f18 f18Var = (f18) this.e;
                boolean z2 = tLObject4 instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList4 = b1dVar.category_ids;
                    TL_feed.TL_interestCategories f = b18.f(i13);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        b18.e(i13).r(i13);
                    }
                }
                f18Var.a(Boolean.valueOf(z2));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str3 = (String) this.e;
                int i14 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof wod)) {
                    notificationsCustomSettingsActivity.y0(true);
                    return;
                }
                String M0 = oo6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str3, 0), iArr.length - 1, 0)], null);
                if (i14 >= 0 && i14 < arrayList5.size()) {
                    ((x48) arrayList5.get(i14)).f = M0;
                }
                ((wod) view).c(oo6.M0(2131743063, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                hy0 hy0Var = (hy0) this.d;
                z8d z8dVar = (z8d) this.e;
                int i15 = this.b;
                a68.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (hy0Var != null) {
                    boolean z3 = hy0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    hy0Var.v("oauth_result_failed", jSONObject);
                }
                if (z8dVar == null || TextUtils.isEmpty(z8dVar.url)) {
                    return;
                }
                r2d r2dVar = new r2d();
                r2dVar.url = z8dVar.url;
                ConnectionsManager.getInstance(i15).sendRequest(r2dVar, null);
                return;
            case 16:
                n9b n9bVar = (n9b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str4 = (String) this.e;
                int i16 = this.b;
                n9bVar.run();
                w88.x(tL_starGiftUnique, oo6.a0(null, null, 2131749373, str4), null);
                String str5 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                an.i3(new sy1(i16, 0, 0L, str5, false), w88.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                e5c e5cVar = (e5c) this.d;
                String str6 = (String) this.e;
                int i17 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131747210, null);
                alertDialog$Builder.a.X = oo6.M0(2131747211, null);
                alertDialog$Builder.j(oo6.M0(2131751521, null), new ap((Object) passkeysActivity, (Object) e5cVar, (Object) str6, i17, (byte) 6));
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i18 = this.b;
                zrc zrcVar = (zrc) this.d;
                xfe xfeVar = (xfe) this.e;
                df dfVar = new df(3, null, context);
                dfVar.r(500L);
                dfVar.setOnCancelListener(new it2(i18, ConnectionsManager.getInstance(i18).sendRequestTyped(zrcVar, new oc((byte) 0), new pm7(dfVar, xfeVar, (byte) 8)), xfeVar, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                oz5 oz5Var = (oz5) this.d;
                int i19 = this.b;
                String str7 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    try {
                        qf4 qf4Var = new qf4(a.b);
                        qf4Var.g(0);
                        qf4Var.f(0);
                        qf4Var.b = false;
                        rf4Var = qf4Var.a();
                        byte b2 = 14;
                        if (rf4Var.c.k()) {
                            s63 s63Var = new s63((byte) 9);
                            Bitmap bitmap = oz5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            s63Var.d = bitmap;
                            jf0 jf0Var = (jf0) s63Var.b;
                            jf0Var.a = width;
                            jf0Var.b = height;
                            jf0Var.c = i19;
                            an.h3(new k47(photoViewer, str7, rf4Var.h(s63Var).size() != 0, b2));
                        } else {
                            if (z31.a) {
                                lk4.d("face detection is not operational");
                            }
                            an.h3(new h98(photoViewer, oz5Var, str7, b2));
                        }
                    } catch (Exception e7) {
                        lk4.g(e7, true);
                        if (0 == 0) {
                            return;
                        }
                    }
                    rf4Var.d();
                    return;
                } catch (Throwable th4) {
                    if (0 != 0) {
                        r10.d();
                    }
                    throw th4;
                }
            case 20:
                mr8 mr8Var = (mr8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                dv6 dv6Var3 = (dv6) this.e;
                w51.v(mr8Var.V2.H, null, frameLayout, dv6Var3.m(), dv6Var3.m() == 1 ? ((TLRPC.Dialog) dv6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                dl.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (hbd) this.e, new Object[0]);
                return;
            case 22:
                ((wg9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                wg9 wg9Var = (wg9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                wg9Var.Z4 = false;
                if (wg9Var.a5 == null) {
                    wg9Var.a5 = bitmap2;
                    wg9Var.b5 = iArr2;
                    wg9Var.c5 = i20;
                    return;
                }
                return;
            case 24:
                qh9 qh9Var = (qh9) this.c;
                ArrayList arrayList6 = qh9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str8 = (String) this.e;
                int i21 = this.b;
                int i22 = qh9Var.a;
                byte b3 = 5;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    ph9 c = qh9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        ph9 ph9Var = new ph9();
                        ph9Var.a = message.quick_reply_shortcut_id;
                        ph9Var.d = message.id;
                        hh7 hh7Var = new hh7(i22, message, false, true);
                        ph9Var.e = hh7Var;
                        hh7Var.s0(false);
                        if (str8 != null) {
                            ph9Var.b = str8;
                            qh9Var.a(str8);
                        }
                        ph9Var.e.l(i21, str8);
                        ph9Var.f = 1;
                        arrayList6.add(ph9Var);
                        for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                            ((ph9) arrayList6.get(i23)).c = i23;
                        }
                        ms7 b0 = ms7.b0(i22);
                        b0.a.b(new eg9(b0, ph9Var, b3));
                        q28.f(i22).k(q28.H1, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            hh7 hh7Var2 = new hh7(i22, message, false, true);
                            c.e = hh7Var2;
                            hh7Var2.s0(false);
                            qh9Var.l();
                            q28.f(i22).k(q28.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            qh9Var.l();
                            q28.f(i22).k(q28.H1, new Object[0]);
                        }
                    }
                }
                if (str8 == null && i21 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    ms7.b0(i22).o1(arrayList7, true, true, false, bx3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = aee.h(i22).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new hh7(i22, message, true, true));
                    wp7.w1(i22).G5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                kt9 kt9Var = (kt9) this.c;
                int i26 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                String str9 = (String) this.e;
                HashMap hashMap = kt9Var.o;
                HashMap hashMap2 = kt9Var.q;
                HashMap hashMap3 = kt9Var.p;
                ege egeVar = kt9Var.d;
                ArrayList arrayList9 = kt9Var.j;
                ArrayList arrayList10 = kt9Var.i;
                ArrayList arrayList11 = kt9Var.h;
                ArrayList arrayList12 = kt9Var.e;
                int i27 = kt9Var.a;
                if (i26 == kt9Var.C) {
                    kt9Var.B = -1;
                    if (!(tLObject5 instanceof TL_stars.resaleStarGifts)) {
                        kt9Var.z = false;
                        kt9Var.A = true;
                        if (egeVar != null) {
                            egeVar.a(Boolean.valueOf(TextUtils.isEmpty(str9)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject5;
                    wp7.w1(i27).q4(resalestargifts.users, false);
                    wp7.w1(i27).j4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str9)) {
                        arrayList12.clear();
                        kt9Var.g = 0;
                        kt9Var.w = 0;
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
                            if (hdb.D1(i27, tL_starGiftUnique2) || (kt9Var.x && w88.p(tL_starGiftUnique2))) {
                                kt9Var.w++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str9 = str10;
                        z = z4;
                    }
                    String str11 = str9;
                    boolean z5 = z;
                    kt9Var.f = Math.max(arrayList12.size(), resalestargifts.count - kt9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        kt9Var.g = resalestargifts.unlisted_count;
                    }
                    kt9Var.A = arrayList12.size() >= kt9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    kt9Var.s = resalestargifts.next_offset;
                    kt9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(tfb.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList10.addAll(tfb.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList9.addAll(tfb.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        kt9Var.k = resalestargifts.attributes_hash;
                        if (kt9Var.b.isEmpty() && kt9Var.k != 0) {
                            it9 it9Var = new it9();
                            ArrayList arrayList15 = it9Var.d;
                            ArrayList arrayList16 = it9Var.c;
                            ArrayList arrayList17 = it9Var.b;
                            it9Var.a = kt9Var.k;
                            arrayList17.addAll(arrayList11);
                            arrayList16.addAll(arrayList10);
                            arrayList15.addAll(arrayList9);
                            kt9.F[i27] = it9Var;
                            kt9.G[i27] = true;
                            ArrayList arrayList18 = new ArrayList();
                            arrayList18.addAll(arrayList17);
                            arrayList18.addAll(arrayList16);
                            arrayList18.addAll(arrayList15);
                            ms7 b02 = ms7.b0(i27);
                            b02.a.b(new dg9(arrayList18, b02, it9Var));
                        }
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str11)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList19 = resalestargifts.counters;
                        int size2 = arrayList19.size();
                        int i28 = 0;
                        while (i28 < size2) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList19.get(i28);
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
                    if (egeVar != null) {
                        egeVar.a(Boolean.valueOf(z5));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                nda.c(((nda) this.c).getContext(), this.b, ((kda) this.d).a.g(), (bqd) this.e);
                return;
            case 27:
                a();
                return;
            case 28:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                pw0 pw0Var = (pw0) this.d;
                int i29 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    pw0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    eua.b(i29, user, userFull, pw0Var);
                    return;
                }
            default:
                oua ouaVar = (oua) this.c;
                kua kuaVar = (kua) this.e;
                int i30 = this.b;
                ArrayList arrayList20 = (ArrayList) this.d;
                ArrayList arrayList21 = ouaVar.c;
                boolean z6 = kuaVar != null;
                ouaVar.d = z6;
                if (!z6 || i30 < 0 || i30 >= arrayList21.size()) {
                    ouaVar.i = arrayList20;
                } else {
                    ouaVar.a++;
                    ((nua) arrayList21.get(i30)).c++;
                    ouaVar.g.edit().putInt(uwb.i(i30, "score"), ((nua) arrayList21.get(i30)).c).putInt("scoreall", ouaVar.a).apply();
                    ouaVar.i = null;
                }
                ouaVar.e.a(kuaVar);
                return;
        }
    }

    public /* synthetic */ ug6(oua ouaVar, kua kuaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = ouaVar;
        this.e = kuaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ ug6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ug6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ug6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
