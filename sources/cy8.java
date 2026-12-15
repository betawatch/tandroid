// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.car.app.IOnDoneCallback;
import androidx.core.content.FileProvider;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cy8(hga hgaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 20;
        this.b = hgaVar;
        this.e = tL_error;
        this.d = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    private final void a() {
        p4b p4bVar = (p4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        String str = (String) this.e;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !p4bVar.I && p4bVar.a3 == nftitem && TextUtils.equals(p4bVar.C2, str)) {
                ij7.s1(p4bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                ij7.s1(p4bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                nftitem.gift = tL_starGiftUnique;
                p4bVar.i2(str, tL_starGiftUnique, p4bVar.A2);
            }
        }
    }

    private final void b() {
        p4b p4bVar = (p4b) this.b;
        boolean[] zArr = (boolean[]) this.c;
        TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
        k61[] k61VarArr = (k61[]) this.e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        TL_stars.StarGift n1 = p4bVar.n1();
        c05.c(p4bVar.a).j(n1.gift_id, new qv0(p4bVar, n1, starGiftAttribute, k61VarArr, zArr, (byte) 8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x073d, code lost:
    
        if (r4 < 0.0d) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x086f, code lost:
    
        if (r7 == null) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [int] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        Uri fromFile;
        int indexOf;
        double d;
        int a;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        byte b = 7;
        String str = null;
        r7 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        boolean z3 = true;
        r8 = true;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                RectF rectF = ProfileActivity.s7;
                if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
                    xu4.a(profileActivity.getParentActivity(), 0, tL_username.username, profileActivity.e1 != 0 ? profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)) : profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
                    return;
                } else {
                    m41.e0(tL_error);
                    return;
                }
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF2 = ProfileActivity.s7;
                if (bm.F1(profileActivity2.getParentActivity())) {
                    qdc.M0(profileActivity2.getParentActivity(), profileActivity2, strArr[0], str2, str3, new d32(profileActivity2, b), null);
                    return;
                }
                return;
            case 2:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                int[] iArr = (int[]) this.d;
                RectF rectF3 = ProfileActivity.s7;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    i = 0;
                } else {
                    profileActivity3.getClass();
                    i = 0;
                    m41.b0(profileActivity3).g0(tL_error2, false);
                }
                if (profileActivity3.r4 == iArr[i]) {
                    profileActivity3.r4 = i;
                    return;
                }
                return;
            case 3:
                de deVar = (de) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF4 = ProfileActivity.s7;
                try {
                    deVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, fi6.M0(2131751064, null), 0).show();
                        return;
                    }
                    return;
                }
                int i4 = Build.VERSION.SDK_INT;
                if (i4 >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i4 >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + fi6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                a09 a09Var = (a09) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                wkc wkcVar = (wkc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity4 = a09Var.b;
                profileActivity4.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity4.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity4.getMessagesController().X1(Long.valueOf(wkcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity4.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            wkcVar.v(X1);
                            wkcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                n09 n09Var = (n09) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username2 = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity5 = n09Var.c.f;
                profileActivity5.H3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    m41.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity5.e1 != 0 ? profileActivity5.getMessagesController().X1(Long.valueOf(profileActivity5.e1)) : profileActivity5.getMessagesController().M0(Long.valueOf(profileActivity5.f1));
                if (profileActivity5.getParentActivity() != null) {
                    xu4.a(profileActivity5.getParentActivity(), 0, tL_username2.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity5.A0);
                    return;
                }
                return;
            case 6:
                final c39 c39Var = (c39) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                h35 h35Var = (h35) this.d;
                final View view = (View) this.e;
                ipa ipaVar = c39Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    h35Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = c39Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(c39Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z5 = savedStarGift.pinned_to_top;
                final boolean z6 = !z5;
                if (c39Var.e.r(savedStarGift, z6, false)) {
                    new f39(c39Var.getContext(), ipaVar.c, savedStarGift, vxb.a1(c39Var.c), new imc() { // from class: w29
                        @Override // imc
                        public final Object run() {
                            ((h35) view).d(z6, true);
                            c39 c39Var2 = c39.this;
                            c39Var2.f.A0(0);
                            return m41.b0(c39Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z5) {
                    zu2.u(null, 2131749817, m41.b0(ipaVar.a), R.raw.ic_unpin, 36);
                } else {
                    m41.b0(ipaVar.a).I(R.raw.ic_pin, fi6.M0(2131750024, null), fi6.M0(2131750025, null)).j();
                }
                ((h35) view).d(z6, true);
                c39Var.f.A0(0);
                return;
            case 7:
                mjc mjcVar = (mjc) this.b;
                j89 j89Var = (j89) this.c;
                rmc rmcVar = (rmc) this.d;
                qmc qmcVar = (qmc) this.e;
                if (j89.d(mjcVar.getParentActivity())) {
                    j89Var.e();
                    jg8 jg8Var = new jg8(10, false, false, null);
                    jg8Var.J = (byte) 1;
                    jg8Var.K = false;
                    jg8Var.F = false;
                    jg8Var.Y = new jp3((Object) rmcVar, (Object) mjcVar, (Object) qmcVar, (byte) 27);
                    mjcVar.presentFragment(jg8Var);
                    return;
                }
                return;
            case 8:
                String str4 = (String) this.b;
                rmc rmcVar2 = (rmc) this.c;
                e eVar = (e) this.d;
                qmc qmcVar2 = (qmc) this.e;
                try {
                    Point e1 = bm.e1();
                    Bitmap H = pt5.H(str4, null, e1.x, e1.y, true);
                    if (H != null) {
                        str = j89.l(H, rmcVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    zf4.g(th, true);
                }
                bm.f3(new h89(eVar, str, qmcVar2));
                return;
            case 9:
                aa9 aa9Var = (aa9) this.b;
                wl7 wl7Var = (wl7) this.c;
                z99 z99Var = (z99) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i5 = 0;
                        sQLiteCursor = wl7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(z99Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i5)));
                            i5 = 0;
                        }
                    } catch (Exception e2) {
                        zf4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.f3(new cy8((Object) aa9Var, (Object) arrayList2, (Object) z99Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 10));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 10:
                aa9 aa9Var2 = (aa9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                z99 z99Var2 = (z99) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i6 = aa9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < z99Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = z99Var2.a;
                    ConnectionsManager.getInstance(i6).sendRequest(tL_messages_getQuickReplyMessages, new ew8(aa9Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
                    return;
                } else {
                    tL_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                        tL_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i6).sendRequest(tL_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 11:
                n96 n96Var = (n96) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                zi9 zi9Var = (zi9) this.e;
                if (n96Var != null && ((x96) n96Var).b.compareTo(m96.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, zi9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + zi9Var));
                return;
            case 12:
                TLObject tLObject5 = (TLObject) this.c;
                HashMap hashMap = (HashMap) this.b;
                s05 s05Var = (s05) this.d;
                w05 w05Var = (w05) this.e;
                if (tLObject5 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList4 = ((TL_stars.resaleStarGifts) tLObject5).gifts;
                    int size = arrayList4.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size) {
                            TL_stars.StarGift starGift = arrayList4.get(i8);
                            i8++;
                            TL_stars.StarGift starGift2 = starGift;
                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                ik resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
                                d = !resellAmount.l() ? resellAmount.c() : em9.y0(tL_starGiftUnique.getResellAmount(jk.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(s05Var.a), Double.valueOf(d));
                long j = s05Var.a;
                ArrayList arrayList5 = w05Var.j1;
                ArrayList arrayList6 = w05Var.i1;
                int size2 = arrayList6.size();
                int i9 = 0;
                while (true) {
                    if (i9 < size2) {
                        Object obj = arrayList6.get(i9);
                        i9++;
                        s05 s05Var2 = (s05) obj;
                        if (s05Var2.a == j) {
                            s05Var2.h = d;
                        }
                    }
                }
                if (w05Var.B0() && w05Var.w1 != 0) {
                    w05Var.F0();
                }
                for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                    if (((s05) arrayList5.get(i10)).a == j) {
                        w05Var.r1.h(i10 + 1, w05.N1);
                        return;
                    }
                }
                return;
            case 13:
                sw9 sw9Var = (sw9) this.b;
                vx9 vx9Var = (vx9) this.c;
                vx9 vx9Var2 = (vx9) this.d;
                Handler handler = (Handler) this.e;
                if (sw9Var.r0 && sw9Var.W == 0 && sw9Var.T) {
                    sw9Var.N.f(sw9Var.L, sw9Var.D, false);
                    sw9Var.U = false;
                    sw9Var.V = false;
                    sw9Var.c0 = 0.0f;
                    sw9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    sw9Var.X = elapsedRealtimeNanos;
                    sw9Var.Y = elapsedRealtimeNanos;
                    sw9Var.d0 = vx9Var;
                    sw9Var.e0 = vx9Var2;
                    String[] strArr2 = hy9.a;
                    synchronized (hy9.class) {
                        hy9.b();
                        if (vx9Var == vx9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = hy9.a(vx9Var == vx9.b ? 0 : 1);
                    }
                    sw9Var.b0 = a;
                    sw9Var.Z = ((Math.max(ov7.n3, Math.min(ov7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    sw9Var.a0 = (r4 - r5) * 1000000;
                    sw9Var.i.b("synthetic camera switch started: from=" + vx9Var + ", to=" + vx9Var2 + ", expectedWaitMs=" + sw9Var.b0 + ", targetBlurRadiusPx=" + (((sw9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((sw9Var.Z + sw9Var.a0) / 1000000));
                    sw9Var.Q = -1L;
                    handler.removeCallbacks(sw9Var.y0);
                    handler.post(sw9Var.y0);
                    return;
                }
                return;
            case 14:
                h2a h2aVar = (h2a) this.b;
                f2a f2aVar = h2aVar.n;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                ArrayList arrayList8 = h2aVar.i;
                ?? r6 = h2aVar.c;
                int i11 = h2aVar.a;
                boolean z7 = h2aVar.b;
                if (tLObject6 instanceof TLRPC.TL_messages_savedDialogs) {
                    h2aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject6;
                    ij7.s1(i11).k4(tL_messages_savedDialogs.users, false);
                    ij7.s1(i11).d4(tL_messages_savedDialogs.chats, false);
                    wl7.a0(i11).p1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    wl7.a0(i11).m1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    int i12 = 0;
                    while (i12 < tL_messages_savedDialogs.dialogs.size()) {
                        g2a b2 = g2a.b(i11, tL_messages_savedDialogs.dialogs.get(i12), tL_messages_savedDialogs.messages);
                        ?? r11 = r9;
                        while (true) {
                            if (r11 < r6.size()) {
                                z2 = z7;
                                if (((g2a) r6.get(r11)).a == b2.a) {
                                    b2.e = ((g2a) r6.get(r11)).e;
                                    ((g2a) r6.get(r11)).b = b2.b;
                                } else {
                                    z7 = z2;
                                    r11++;
                                }
                            } else {
                                z2 = z7;
                            }
                        }
                        while (true) {
                            if (i3 < arrayList8.size()) {
                                i3 = ((g2a) arrayList8.get(i3)).a != b2.a ? i3 + 1 : 0;
                            } else {
                                arrayList8.add(b2);
                                if (b2.d()) {
                                    h2aVar.h++;
                                }
                            }
                        }
                        i12++;
                        z7 = z2;
                        r9 = false;
                    }
                    z = z7;
                    h2aVar.f = true;
                    h2aVar.g = tL_messages_savedDialogs.dialogs.size();
                    h2aVar.l();
                    bm.r(f2aVar);
                    bm.g3(f2aVar, 450L);
                    h2aVar.b = false;
                } else {
                    z = z7;
                    if (tLObject6 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                        h2aVar.e = true;
                        TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject6;
                        ij7.s1(i11).k4(tL_messages_savedDialogsSlice.users, false);
                        ij7.s1(i11).d4(tL_messages_savedDialogsSlice.chats, false);
                        wl7.a0(i11).p1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                        wl7.a0(i11).m1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                        for (int i13 = 0; i13 < tL_messages_savedDialogsSlice.dialogs.size(); i13++) {
                            g2a b3 = g2a.b(i11, tL_messages_savedDialogsSlice.dialogs.get(i13), tL_messages_savedDialogsSlice.messages);
                            int i14 = 0;
                            while (true) {
                                if (i14 < r6.size()) {
                                    if (((g2a) r6.get(i14)).a == b3.a) {
                                        b3.e = ((g2a) r6.get(i14)).e;
                                        ((g2a) r6.get(i14)).b = b3.b;
                                    } else {
                                        i14++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList8.size()) {
                                    i2 = ((g2a) arrayList8.get(i2)).a != b3.a ? i2 + 1 : 0;
                                } else {
                                    arrayList8.add(b3);
                                    if (b3.d()) {
                                        h2aVar.h++;
                                    }
                                }
                            }
                        }
                        h2aVar.g = tL_messages_savedDialogsSlice.count;
                        ArrayList arrayList9 = h2aVar.j;
                        int i15 = 0;
                        for (int i16 = 0; i16 < arrayList9.size(); i16++) {
                            if (((g2a) arrayList9.get(i16)).b) {
                                i15++;
                            }
                        }
                        if (arrayList8.size() + i15 < h2aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                            z4 = false;
                        }
                        h2aVar.f = z4;
                        h2aVar.l();
                        bm.r(f2aVar);
                        bm.g3(f2aVar, 450L);
                        h2aVar.b = false;
                    } else if (tLObject6 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                        h2aVar.e = true;
                        arrayList8.addAll(arrayList7);
                        h2aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject6).count;
                        h2aVar.h = 0;
                        for (int i17 = 0; i17 < arrayList7.size(); i17++) {
                            if (((g2a) arrayList7.get(i17)).d()) {
                                h2aVar.h++;
                            }
                        }
                        boolean z8 = h2aVar.f;
                        boolean z9 = arrayList8.size() >= h2aVar.g;
                        h2aVar.f = z9;
                        h2aVar.b = false;
                        if (z9 && !z8) {
                            h2aVar.l();
                        }
                    } else if (tL_error4 != null) {
                        h2aVar.e = true;
                        if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                            h2aVar.b = true;
                        }
                    }
                }
                if (h2aVar.b != z) {
                    ij7.s1(i11).a4.edit().putBoolean("savedMessagesUnsupported", h2aVar.b).apply();
                }
                h2aVar.d = false;
                return;
            case 15:
                z5a z5aVar = (z5a) this.b;
                nm3 nm3Var = (nm3) this.c;
                Activity activity2 = (Activity) this.d;
                q06 q06Var = (q06) this.e;
                nm3Var.showDialog(new ek5(activity2, nm3Var.getResourceProvider(), new ty9((Object) z5aVar, (Object) nm3Var, (byte) 8)));
                q06Var.v();
                return;
            case 16:
                z5a z5aVar2 = (z5a) this.b;
                nm3 nm3Var2 = (nm3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                q06 q06Var2 = (q06) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                rxb resourceProvider = nm3Var2.getResourceProvider();
                ty9 ty9Var = new ty9(z5aVar2, tL_sponsoredPeer, b);
                int i18 = lk9.r1;
                int currentAccount = nm3Var2.getCurrentAccount();
                Activity parentActivity = nm3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new ou(parentActivity, resourceProvider, bArr, nm3Var2, ty9Var, currentAccount));
                }
                q06Var2.v();
                return;
            case 17:
                nga ngaVar = (nga) this.b;
                zfa zfaVar = (zfa) this.c;
                File file2 = (File) this.d;
                xa7 xa7Var = (xa7) this.e;
                TLRPC.Document F0 = zfaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = pt5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(pt5.V(H2, 90.0f, 90.0f, 55, zfaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        zf4.g(e3, true);
                    }
                }
                bm.f3(new y88((Object) ngaVar, (Object) zfaVar, (Object) file2, (Object) F0, (Object) xa7Var, (byte) 23));
                return;
            case 18:
                nga ngaVar2 = (nga) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                zfa zfaVar2 = (zfa) this.d;
                String str6 = (String) this.e;
                if (tLObject7 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    my6 mediaDataController = ngaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.O.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) zfaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z3 = false;
                }
                ArrayList arrayList10 = (ArrayList) ngaVar2.a.remove(str6);
                if (arrayList10 == null || arrayList10.isEmpty()) {
                    return;
                }
                if (z3) {
                    ngaVar2.getMessagesStorage().u1(((zfa) arrayList10.get(0)).m.k, null, null, false);
                }
                p6a secretChatHelper = ngaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) zfaVar2.d;
                xa7 xa7Var2 = zfaVar2.m;
                secretChatHelper.j(decryptedMessage, xa7Var2.k, zfaVar2.n, null, null, xa7Var2);
                return;
            case 19:
                bga bgaVar = (bga) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                boolean z10 = tLObject8 instanceof TLRPC.TL_messages_historyImport;
                ega egaVar = bgaVar.b;
                nga ngaVar3 = egaVar.q;
                if (!z10) {
                    ngaVar3.E.l(egaVar.j);
                    ngaVar3.getNotificationCenter().k(ov7.x1, Long.valueOf(egaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                egaVar.k = ((TLRPC.TL_messages_historyImport) tLObject8).id;
                ArrayList arrayList11 = egaVar.f;
                HashSet hashSet = egaVar.c;
                hashSet.remove(egaVar.a);
                ngaVar3.getNotificationCenter().k(ov7.x1, Long.valueOf(egaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = egaVar.g;
                    tL_messages_startHistoryImport.import_id = egaVar.k;
                    ngaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new dga(egaVar, tL_messages_startHistoryImport));
                }
                egaVar.n = SystemClock.elapsedRealtime();
                int size3 = arrayList11.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    ngaVar3.getFileLoader().j0(false, 67108864, (String) arrayList11.get(i19), true);
                }
                return;
            case 20:
                hga hgaVar = (hga) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.d;
                TLObject tLObject9 = (TLObject) this.c;
                iga igaVar = hgaVar.b;
                nga ngaVar4 = igaVar.o;
                ngaVar4.G.remove(igaVar.e);
                if (tL_error6 == null) {
                    ngaVar4.getNotificationCenter().k(ov7.y1, igaVar.e);
                } else {
                    ngaVar4.getNotificationCenter().k(ov7.y1, igaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject9 instanceof TLRPC.TL_messages_stickerSet) {
                    if (ngaVar4.getNotificationCenter().a.indexOfKey(ov7.z1) >= 0) {
                        ngaVar4.getNotificationCenter().k(ov7.z1, tLObject9);
                        return;
                    } else {
                        ngaVar4.getMediaDataController().i2(null, tLObject9, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 21:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                de deVar2 = (de) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.d;
                sessionsActivity.getClass();
                try {
                    deVar2.dismiss();
                } catch (Exception e4) {
                    zf4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.s0();
                    aka akaVar = sessionsActivity.a;
                    if (akaVar != null) {
                        akaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                de deVar3 = (de) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.e;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.d;
                sessionsActivity2.getClass();
                try {
                    deVar3.dismiss();
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.s0();
                    aka akaVar2 = sessionsActivity2.a;
                    if (akaVar2 != null) {
                        akaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                zja zjaVar = (zja) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                rb1 rb1Var = (rb1) this.d;
                zjaVar.a = tLObject10;
                zjaVar.b = tL_error9;
                rb1Var.run();
                return;
            case 24:
                ((wka) this.b).f0((TLRPC.TL_error) this.e, (TLObject) this.c, (String) this.d);
                return;
            case 25:
                TLObject tLObject11 = (TLObject) this.c;
                boolean[] zArr2 = (boolean[]) this.b;
                hv0 hv0Var = (hv0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject11 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    hv0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                hv0Var.a(Boolean.TRUE, "allowed");
                return;
            case 26:
                qna qnaVar = (qna) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                xma xmaVar = (xma) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                xmaVar.didReceivedNotification(ov7.v5, qnaVar.a, Long.valueOf(-dialog.id));
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                p4b p4bVar = (p4b) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                gza gzaVar = (gza) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    e41 Z = p4bVar.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                ij7.s1(p4bVar.a).k4(tL_messages_chatFull.users, false);
                ij7.s1(p4bVar.a).d4(tL_messages_chatFull.chats, false);
                ij7.s1(p4bVar.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    gzaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p4bVar.H0, p4bVar.getContext());
                alertDialog$Builder.a.S = fi6.M0(2131750211, null);
                alertDialog$Builder.a.U = fi6.M0(2131750212, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ cy8(wka wkaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 24;
        this.b = wkaVar;
        this.e = tL_error;
        this.c = tLObject;
        this.d = str;
    }

    public /* synthetic */ cy8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ cy8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
    }

    public /* synthetic */ cy8(TLObject tLObject, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
