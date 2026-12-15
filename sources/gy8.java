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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gy8(lga lgaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 20;
        this.b = lgaVar;
        this.e = tL_error;
        this.d = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    private final void a() {
        t4b t4bVar = (t4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        String str = (String) this.e;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !t4bVar.I && t4bVar.a3 == nftitem && TextUtils.equals(t4bVar.C2, str)) {
                mj7.s1(t4bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                mj7.s1(t4bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                nftitem.gift = tL_starGiftUnique;
                t4bVar.i2(str, tL_starGiftUnique, t4bVar.A2);
            }
        }
    }

    private final void b() {
        t4b t4bVar = (t4b) this.b;
        boolean[] zArr = (boolean[]) this.c;
        TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
        k61[] k61VarArr = (k61[]) this.e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        TL_stars.StarGift n1 = t4bVar.n1();
        f05.c(t4bVar.a).j(n1.gift_id, new qv0(t4bVar, n1, starGiftAttribute, k61VarArr, zArr, (byte) 8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0741, code lost:
    
        if (r4 < 0.0d) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0873, code lost:
    
        if (r6 == null) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24, types: [int] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.util.ArrayList] */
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
        int i2;
        int i3;
        int i4;
        String str = null;
        r6 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        boolean z = true;
        r7 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                RectF rectF = ProfileActivity.s7;
                if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
                    av4.a(profileActivity.getParentActivity(), 0, tL_username.username, profileActivity.e1 != 0 ? profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)) : profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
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
                    zdc.M0(profileActivity2.getParentActivity(), profileActivity2, strArr[0], str2, str3, new d32(profileActivity2, (byte) 7), null);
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
                        Toast.makeText(activity, ii6.M0(2131751064, null), 0).show();
                        return;
                    }
                    return;
                }
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i5 >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + ii6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                g09 g09Var = (g09) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                glc glcVar = (glc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity4 = g09Var.b;
                profileActivity4.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity4.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity4.getMessagesController().X1(Long.valueOf(glcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity4.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            glcVar.v(X1);
                            glcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                r09 r09Var = (r09) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username2 = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity5 = r09Var.c.f;
                profileActivity5.H3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    m41.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity5.e1 != 0 ? profileActivity5.getMessagesController().X1(Long.valueOf(profileActivity5.e1)) : profileActivity5.getMessagesController().M0(Long.valueOf(profileActivity5.f1));
                if (profileActivity5.getParentActivity() != null) {
                    av4.a(profileActivity5.getParentActivity(), 0, tL_username2.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity5.A0);
                    return;
                }
                return;
            case 6:
                final g39 g39Var = (g39) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                k35 k35Var = (k35) this.d;
                final View view = (View) this.e;
                mpa mpaVar = g39Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    k35Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = g39Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(g39Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (g39Var.e.r(savedStarGift, z4, false)) {
                    new j39(g39Var.getContext(), mpaVar.c, savedStarGift, eyb.a1(g39Var.c), new rmc() { // from class: a39
                        @Override // rmc
                        public final Object run() {
                            ((k35) view).d(z4, true);
                            g39 g39Var2 = g39.this;
                            g39Var2.f.A0(0);
                            return m41.b0(g39Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    zu2.u(null, 2131749817, m41.b0(mpaVar.a), R.raw.ic_unpin, 36);
                } else {
                    m41.b0(mpaVar.a).I(R.raw.ic_pin, ii6.M0(2131750024, null), ii6.M0(2131750025, null)).j();
                }
                ((k35) view).d(z4, true);
                g39Var.f.A0(0);
                return;
            case 7:
                vjc vjcVar = (vjc) this.b;
                n89 n89Var = (n89) this.c;
                anc ancVar = (anc) this.d;
                zmc zmcVar = (zmc) this.e;
                if (n89.d(vjcVar.getParentActivity())) {
                    n89Var.e();
                    ng8 ng8Var = new ng8(10, false, false, null);
                    ng8Var.J = (byte) 1;
                    ng8Var.K = false;
                    ng8Var.F = false;
                    ng8Var.Y = new lp3((Object) ancVar, (Object) vjcVar, (Object) zmcVar, (byte) 27);
                    vjcVar.presentFragment(ng8Var);
                    return;
                }
                return;
            case 8:
                String str4 = (String) this.b;
                anc ancVar2 = (anc) this.c;
                e eVar = (e) this.d;
                zmc zmcVar2 = (zmc) this.e;
                try {
                    Point e1 = bm.e1();
                    Bitmap H = st5.H(str4, null, e1.x, e1.y, true);
                    if (H != null) {
                        str = n89.l(H, ancVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
                bm.f3(new l89(eVar, str, zmcVar2));
                return;
            case 9:
                ea9 ea9Var = (ea9) this.b;
                am7 am7Var = (am7) this.c;
                da9 da9Var = (da9) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i6 = 0;
                        sQLiteCursor = am7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(da9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i6)));
                            i6 = 0;
                        }
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.f3(new gy8((Object) ea9Var, (Object) arrayList2, (Object) da9Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 10));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 10:
                ea9 ea9Var2 = (ea9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                da9 da9Var2 = (da9) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i7 = ea9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < da9Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = da9Var2.a;
                    ConnectionsManager.getInstance(i7).sendRequest(tL_messages_getQuickReplyMessages, new iw8(ea9Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
                    return;
                } else {
                    tL_messages_sendQuickReplyMessages2.id = arrayList3;
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        tL_messages_sendQuickReplyMessages2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i7).sendRequest(tL_messages_sendQuickReplyMessages2, null);
                    return;
                }
            case 11:
                q96 q96Var = (q96) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                dj9 dj9Var = (dj9) this.e;
                if (q96Var != null && ((aa6) q96Var).b.compareTo(p96.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, dj9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + dj9Var));
                return;
            case 12:
                TLObject tLObject5 = (TLObject) this.c;
                HashMap hashMap = (HashMap) this.b;
                v05 v05Var = (v05) this.d;
                z05 z05Var = (z05) this.e;
                if (tLObject5 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList4 = ((TL_stars.resaleStarGifts) tLObject5).gifts;
                    int size = arrayList4.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size) {
                            TL_stars.StarGift starGift = arrayList4.get(i9);
                            i9++;
                            TL_stars.StarGift starGift2 = starGift;
                            if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                                ik resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
                                d = !resellAmount.l() ? resellAmount.c() : im9.y0(tL_starGiftUnique.getResellAmount(jk.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(v05Var.a), Double.valueOf(d));
                long j = v05Var.a;
                ArrayList arrayList5 = z05Var.j1;
                ArrayList arrayList6 = z05Var.i1;
                int size2 = arrayList6.size();
                int i10 = 0;
                while (true) {
                    if (i10 < size2) {
                        Object obj = arrayList6.get(i10);
                        i10++;
                        v05 v05Var2 = (v05) obj;
                        if (v05Var2.a == j) {
                            v05Var2.h = d;
                        }
                    }
                }
                if (z05Var.B0() && z05Var.w1 != 0) {
                    z05Var.F0();
                }
                for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                    if (((v05) arrayList5.get(i11)).a == j) {
                        z05Var.r1.h(i11 + 1, z05.N1);
                        return;
                    }
                }
                return;
            case 13:
                ww9 ww9Var = (ww9) this.b;
                zx9 zx9Var = (zx9) this.c;
                zx9 zx9Var2 = (zx9) this.d;
                Handler handler = (Handler) this.e;
                if (ww9Var.r0 && ww9Var.W == 0 && ww9Var.T) {
                    ww9Var.N.f(ww9Var.L, ww9Var.D, false);
                    ww9Var.U = false;
                    ww9Var.V = false;
                    ww9Var.c0 = 0.0f;
                    ww9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    ww9Var.X = elapsedRealtimeNanos;
                    ww9Var.Y = elapsedRealtimeNanos;
                    ww9Var.d0 = zx9Var;
                    ww9Var.e0 = zx9Var2;
                    String[] strArr2 = ly9.a;
                    synchronized (ly9.class) {
                        ly9.b();
                        if (zx9Var == zx9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = ly9.a(zx9Var == zx9.b ? 0 : 1);
                    }
                    ww9Var.b0 = a;
                    ww9Var.Z = ((Math.max(sv7.n3, Math.min(sv7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    ww9Var.a0 = (r4 - r5) * 1000000;
                    ww9Var.i.b("synthetic camera switch started: from=" + zx9Var + ", to=" + zx9Var2 + ", expectedWaitMs=" + ww9Var.b0 + ", targetBlurRadiusPx=" + (((ww9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((ww9Var.Z + ww9Var.a0) / 1000000));
                    ww9Var.Q = -1L;
                    handler.removeCallbacks(ww9Var.y0);
                    handler.post(ww9Var.y0);
                    return;
                }
                return;
            case 14:
                l2a l2aVar = (l2a) this.b;
                j2a j2aVar = l2aVar.n;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                ArrayList arrayList8 = l2aVar.i;
                ?? r6 = l2aVar.c;
                int i12 = l2aVar.a;
                boolean z5 = l2aVar.b;
                if (tLObject6 instanceof TLRPC.TL_messages_savedDialogs) {
                    l2aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject6;
                    mj7.s1(i12).k4(tL_messages_savedDialogs.users, false);
                    mj7.s1(i12).d4(tL_messages_savedDialogs.chats, false);
                    am7.a0(i12).q1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    am7.a0(i12).n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    int i13 = 0;
                    while (i13 < tL_messages_savedDialogs.dialogs.size()) {
                        k2a b = k2a.b(i12, tL_messages_savedDialogs.dialogs.get(i13), tL_messages_savedDialogs.messages);
                        ?? r11 = r8;
                        while (true) {
                            if (r11 < r6.size()) {
                                i3 = i12;
                                if (((k2a) r6.get(r11)).a == b.a) {
                                    b.e = ((k2a) r6.get(r11)).e;
                                    ((k2a) r6.get(r11)).b = b.b;
                                } else {
                                    i12 = i3;
                                    r11++;
                                }
                            } else {
                                i3 = i12;
                            }
                        }
                        while (true) {
                            if (i4 < arrayList8.size()) {
                                i4 = ((k2a) arrayList8.get(i4)).a != b.a ? i4 + 1 : 0;
                            } else {
                                arrayList8.add(b);
                                if (b.d()) {
                                    l2aVar.h++;
                                }
                            }
                        }
                        i13++;
                        i12 = i3;
                        r8 = false;
                    }
                    l2aVar.f = true;
                    l2aVar.g = tL_messages_savedDialogs.dialogs.size();
                    l2aVar.l();
                    bm.r(j2aVar);
                    bm.g3(j2aVar, 450L);
                    l2aVar.b = false;
                } else {
                    int i14 = i12;
                    if (tLObject6 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                        l2aVar.e = true;
                        TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject6;
                        mj7.s1(i14).k4(tL_messages_savedDialogsSlice.users, false);
                        mj7.s1(i14).d4(tL_messages_savedDialogsSlice.chats, false);
                        am7.a0(i14).q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                        am7.a0(i14).n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                        int i15 = 0;
                        while (i15 < tL_messages_savedDialogsSlice.dialogs.size()) {
                            int i16 = i14;
                            k2a b2 = k2a.b(i16, tL_messages_savedDialogsSlice.dialogs.get(i15), tL_messages_savedDialogsSlice.messages);
                            int i17 = 0;
                            while (true) {
                                if (i17 < r6.size()) {
                                    if (((k2a) r6.get(i17)).a == b2.a) {
                                        b2.e = ((k2a) r6.get(i17)).e;
                                        ((k2a) r6.get(i17)).b = b2.b;
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList8.size()) {
                                    i2 = ((k2a) arrayList8.get(i2)).a != b2.a ? i2 + 1 : 0;
                                } else {
                                    arrayList8.add(b2);
                                    if (b2.d()) {
                                        l2aVar.h++;
                                    }
                                }
                            }
                            i15++;
                            i14 = i16;
                        }
                        i12 = i14;
                        l2aVar.g = tL_messages_savedDialogsSlice.count;
                        ArrayList arrayList9 = l2aVar.j;
                        int i18 = 0;
                        for (int i19 = 0; i19 < arrayList9.size(); i19++) {
                            if (((k2a) arrayList9.get(i19)).b) {
                                i18++;
                            }
                        }
                        if (arrayList8.size() + i18 < l2aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                            z2 = false;
                        }
                        l2aVar.f = z2;
                        l2aVar.l();
                        bm.r(j2aVar);
                        bm.g3(j2aVar, 450L);
                        l2aVar.b = false;
                    } else {
                        i12 = i14;
                        if (tLObject6 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                            l2aVar.e = true;
                            arrayList8.addAll(arrayList7);
                            l2aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject6).count;
                            l2aVar.h = 0;
                            for (int i20 = 0; i20 < arrayList7.size(); i20++) {
                                if (((k2a) arrayList7.get(i20)).d()) {
                                    l2aVar.h++;
                                }
                            }
                            boolean z6 = l2aVar.f;
                            boolean z7 = arrayList8.size() >= l2aVar.g;
                            l2aVar.f = z7;
                            l2aVar.b = false;
                            if (z7 && !z6) {
                                l2aVar.l();
                            }
                        } else if (tL_error4 != null) {
                            l2aVar.e = true;
                            if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                                l2aVar.b = true;
                            }
                        }
                    }
                }
                if (l2aVar.b != z5) {
                    mj7.s1(i12).a4.edit().putBoolean("savedMessagesUnsupported", l2aVar.b).apply();
                }
                l2aVar.d = false;
                return;
            case 15:
                d6a d6aVar = (d6a) this.b;
                om3 om3Var = (om3) this.c;
                Activity activity2 = (Activity) this.d;
                t06 t06Var = (t06) this.e;
                om3Var.showDialog(new hk5(activity2, om3Var.getResourceProvider(), new uy9((Object) d6aVar, (Object) om3Var, (byte) 9)));
                t06Var.v();
                return;
            case 16:
                d6a d6aVar2 = (d6a) this.b;
                om3 om3Var2 = (om3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                t06 t06Var2 = (t06) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                ayb resourceProvider = om3Var2.getResourceProvider();
                uy9 uy9Var = new uy9((Object) d6aVar2, (Object) tL_sponsoredPeer, (byte) 8);
                int i21 = pk9.r1;
                int currentAccount = om3Var2.getCurrentAccount();
                Activity parentActivity = om3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new ou(parentActivity, resourceProvider, bArr, om3Var2, uy9Var, currentAccount));
                }
                t06Var2.v();
                return;
            case 17:
                rga rgaVar = (rga) this.b;
                dga dgaVar = (dga) this.c;
                File file2 = (File) this.d;
                bb7 bb7Var = (bb7) this.e;
                TLRPC.Document F0 = dgaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = st5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(st5.V(H2, 90.0f, 90.0f, 55, dgaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        cg4.g(e3, true);
                    }
                }
                bm.f3(new c98((Object) rgaVar, (Object) dgaVar, (Object) file2, (Object) F0, (Object) bb7Var, (byte) 23));
                return;
            case 18:
                rga rgaVar2 = (rga) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                dga dgaVar2 = (dga) this.d;
                String str6 = (String) this.e;
                if (tLObject7 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    qy6 mediaDataController = rgaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.O.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) dgaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z = false;
                }
                ArrayList arrayList10 = (ArrayList) rgaVar2.a.remove(str6);
                if (arrayList10 == null || arrayList10.isEmpty()) {
                    return;
                }
                if (z) {
                    rgaVar2.getMessagesStorage().v1(((dga) arrayList10.get(0)).m.k, null, null, false);
                }
                t6a secretChatHelper = rgaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) dgaVar2.d;
                bb7 bb7Var2 = dgaVar2.m;
                secretChatHelper.j(decryptedMessage, bb7Var2.k, dgaVar2.n, null, null, bb7Var2);
                return;
            case 19:
                fga fgaVar = (fga) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                boolean z8 = tLObject8 instanceof TLRPC.TL_messages_historyImport;
                iga igaVar = fgaVar.b;
                rga rgaVar3 = igaVar.q;
                if (!z8) {
                    rgaVar3.E.l(igaVar.j);
                    rgaVar3.getNotificationCenter().k(sv7.x1, Long.valueOf(igaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                igaVar.k = ((TLRPC.TL_messages_historyImport) tLObject8).id;
                ArrayList arrayList11 = igaVar.f;
                HashSet hashSet = igaVar.c;
                hashSet.remove(igaVar.a);
                rgaVar3.getNotificationCenter().k(sv7.x1, Long.valueOf(igaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = igaVar.g;
                    tL_messages_startHistoryImport.import_id = igaVar.k;
                    rgaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new hga(igaVar, tL_messages_startHistoryImport));
                }
                igaVar.n = SystemClock.elapsedRealtime();
                int size3 = arrayList11.size();
                for (int i22 = 0; i22 < size3; i22++) {
                    rgaVar3.getFileLoader().j0(false, 67108864, (String) arrayList11.get(i22), true);
                }
                return;
            case 20:
                lga lgaVar = (lga) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.d;
                TLObject tLObject9 = (TLObject) this.c;
                mga mgaVar = lgaVar.b;
                rga rgaVar4 = mgaVar.o;
                rgaVar4.G.remove(mgaVar.e);
                if (tL_error6 == null) {
                    rgaVar4.getNotificationCenter().k(sv7.y1, mgaVar.e);
                } else {
                    rgaVar4.getNotificationCenter().k(sv7.y1, mgaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject9 instanceof TLRPC.TL_messages_stickerSet) {
                    if (rgaVar4.getNotificationCenter().a.indexOfKey(sv7.z1) >= 0) {
                        rgaVar4.getNotificationCenter().k(sv7.z1, tLObject9);
                        return;
                    } else {
                        rgaVar4.getMediaDataController().i2(null, tLObject9, 2, null, false, false);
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
                    cg4.g(e4, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.s0();
                    eka ekaVar = sessionsActivity.a;
                    if (ekaVar != null) {
                        ekaVar.f();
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
                    cg4.g(e5, true);
                }
                if (tL_error8 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.s0();
                    eka ekaVar2 = sessionsActivity2.a;
                    if (ekaVar2 != null) {
                        ekaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                dka dkaVar = (dka) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                rb1 rb1Var = (rb1) this.d;
                dkaVar.a = tLObject10;
                dkaVar.b = tL_error9;
                rb1Var.run();
                return;
            case 24:
                ((ala) this.b).f0((TLRPC.TL_error) this.e, (TLObject) this.c, (String) this.d);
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
                una unaVar = (una) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                bna bnaVar = (bna) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                bnaVar.didReceivedNotification(sv7.v5, unaVar.a, Long.valueOf(-dialog.id));
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                t4b t4bVar = (t4b) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                kza kzaVar = (kza) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    e41 Z = t4bVar.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                mj7.s1(t4bVar.a).k4(tL_messages_chatFull.users, false);
                mj7.s1(t4bVar.a).d4(tL_messages_chatFull.chats, false);
                mj7.s1(t4bVar.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    kzaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, t4bVar.H0, t4bVar.getContext());
                alertDialog$Builder.a.S = ii6.M0(2131750211, null);
                alertDialog$Builder.a.U = ii6.M0(2131750212, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ gy8(ala alaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 24;
        this.b = alaVar;
        this.e = tL_error;
        this.c = tLObject;
        this.d = str;
    }

    public /* synthetic */ gy8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ gy8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
    }

    public /* synthetic */ gy8(TLObject tLObject, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
