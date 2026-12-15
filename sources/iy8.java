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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iy8(nga ngaVar, TLRPC.TL_error tL_error, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet, TLObject tLObject) {
        this.a = (byte) 20;
        this.b = ngaVar;
        this.e = tL_error;
        this.d = tL_stickers_createStickerSet;
        this.c = tLObject;
    }

    private final void a() {
        v4b v4bVar = (v4b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.d;
        String str = (String) this.e;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !v4bVar.I && v4bVar.a3 == nftitem && TextUtils.equals(v4bVar.C2, str)) {
                oj7.s1(v4bVar.a).k4(tL_payments_uniqueStarGift.users, false);
                oj7.s1(v4bVar.a).d4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                nftitem.gift = tL_starGiftUnique;
                v4bVar.i2(str, tL_starGiftUnique, v4bVar.A2);
            }
        }
    }

    private final void b() {
        v4b v4bVar = (v4b) this.b;
        boolean[] zArr = (boolean[]) this.c;
        TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
        k61[] k61VarArr = (k61[]) this.e;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        TL_stars.StarGift n1 = v4bVar.n1();
        h05.c(v4bVar.a).j(n1.gift_id, new qv0(v4bVar, n1, starGiftAttribute, k61VarArr, zArr, (byte) 8));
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
                    cv4.a(profileActivity.getParentActivity(), 0, tL_username.username, profileActivity.e1 != 0 ? profileActivity.getMessagesController().X1(Long.valueOf(profileActivity.e1)) : profileActivity.getMessagesController().M0(Long.valueOf(profileActivity.f1)), (TL_fragment.TL_collectibleInfo) tLObject, profileActivity.A0);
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
                    bec.M0(profileActivity2.getParentActivity(), profileActivity2, strArr[0], str2, str3, new d32(profileActivity2, (byte) 7), null);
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
                        Toast.makeText(activity, ki6.M0(2131751064, null), 0).show();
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
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + ki6.D0().y0().format(System.currentTimeMillis()));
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
                i09 i09Var = (i09) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ilc ilcVar = (ilc) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity4 = i09Var.b;
                profileActivity4.o0.d1--;
                if (tLObject3 instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject3;
                    profileActivity4.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = profileActivity4.getMessagesController().X1(Long.valueOf(ilcVar.n));
                    TLRPC.Photo photo2 = tL_photos_photo.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity4.o0.W0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (X1 != null) {
                            X1.photo.photo_id = tL_photos_photo.photo.id;
                            ilcVar.v(X1);
                            ilcVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 5:
                t09 t09Var = (t09) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username2 = (TLRPC.TL_username) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity5 = t09Var.c.f;
                profileActivity5.H3(null);
                if (!(tLObject4 instanceof TL_fragment.TL_collectibleInfo)) {
                    m41.e0(tL_error3);
                    return;
                }
                TLObject X12 = profileActivity5.e1 != 0 ? profileActivity5.getMessagesController().X1(Long.valueOf(profileActivity5.e1)) : profileActivity5.getMessagesController().M0(Long.valueOf(profileActivity5.f1));
                if (profileActivity5.getParentActivity() != null) {
                    cv4.a(profileActivity5.getParentActivity(), 0, tL_username2.username, X12, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity5.A0);
                    return;
                }
                return;
            case 6:
                final i39 i39Var = (i39) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                m35 m35Var = (m35) this.d;
                final View view = (View) this.e;
                opa opaVar = i39Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    m35Var.i(savedStarGift, true, false);
                    TL_stars.saveStarGift savestargift = new TL_stars.saveStarGift();
                    savestargift.stargift = i39Var.e.h(savedStarGift);
                    savestargift.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(i39Var.b).sendRequest(savestargift, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (i39Var.e.r(savedStarGift, z4, false)) {
                    new l39(i39Var.getContext(), opaVar.c, savedStarGift, gyb.a1(i39Var.c), new umc() { // from class: c39
                        @Override // umc
                        public final Object run() {
                            ((m35) view).d(z4, true);
                            i39 i39Var2 = i39.this;
                            i39Var2.f.A0(0);
                            return m41.b0(i39Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    zu2.u(null, 2131749817, m41.b0(opaVar.a), R.raw.ic_unpin, 36);
                } else {
                    m41.b0(opaVar.a).I(R.raw.ic_pin, ki6.M0(2131750024, null), ki6.M0(2131750025, null)).j();
                }
                ((m35) view).d(z4, true);
                i39Var.f.A0(0);
                return;
            case 7:
                xjc xjcVar = (xjc) this.b;
                p89 p89Var = (p89) this.c;
                dnc dncVar = (dnc) this.d;
                cnc cncVar = (cnc) this.e;
                if (p89.d(xjcVar.getParentActivity())) {
                    p89Var.e();
                    pg8 pg8Var = new pg8(10, false, false, null);
                    pg8Var.J = (byte) 1;
                    pg8Var.K = false;
                    pg8Var.F = false;
                    pg8Var.Y = new lp3((Object) dncVar, (Object) xjcVar, (Object) cncVar, (byte) 27);
                    xjcVar.presentFragment(pg8Var);
                    return;
                }
                return;
            case 8:
                String str4 = (String) this.b;
                dnc dncVar2 = (dnc) this.c;
                e eVar = (e) this.d;
                cnc cncVar2 = (cnc) this.e;
                try {
                    Point e1 = bm.e1();
                    Bitmap H = ut5.H(str4, null, e1.x, e1.y, true);
                    if (H != null) {
                        str = p89.l(H, dncVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
                bm.f3(new n89(eVar, str, cncVar2));
                return;
            case 9:
                ga9 ga9Var = (ga9) this.b;
                cm7 cm7Var = (cm7) this.c;
                fa9 fa9Var = (fa9) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        int i6 = 0;
                        sQLiteCursor = cm7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(fa9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(i6)));
                            i6 = 0;
                        }
                    } catch (Exception e2) {
                        cg4.g(e2, true);
                        break;
                    }
                    sQLiteCursor.dispose();
                    bm.f3(new iy8((Object) ga9Var, (Object) arrayList2, (Object) fa9Var, (Object) tL_messages_sendQuickReplyMessages, (byte) 10));
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
            case 10:
                ga9 ga9Var2 = (ga9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                fa9 fa9Var2 = (fa9) this.d;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages2 = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                int i7 = ga9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < fa9Var2.a()) {
                    TLRPC.TL_messages_getQuickReplyMessages tL_messages_getQuickReplyMessages = new TLRPC.TL_messages_getQuickReplyMessages();
                    tL_messages_getQuickReplyMessages.shortcut_id = fa9Var2.a;
                    ConnectionsManager.getInstance(i7).sendRequest(tL_messages_getQuickReplyMessages, new kw8(ga9Var2, arrayList3, tL_messages_sendQuickReplyMessages2, (byte) 6));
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
                s96 s96Var = (s96) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                fj9 fj9Var = (fj9) this.e;
                if (s96Var != null && ((ca6) s96Var).b.compareTo(r96.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, fj9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + fj9Var));
                return;
            case 12:
                TLObject tLObject5 = (TLObject) this.c;
                HashMap hashMap = (HashMap) this.b;
                x05 x05Var = (x05) this.d;
                b15 b15Var = (b15) this.e;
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
                                d = !resellAmount.l() ? resellAmount.c() : km9.y0(tL_starGiftUnique.getResellAmount(jk.a).a());
                                break;
                            }
                        }
                    }
                }
                d = -2.0d;
                hashMap.put(Long.valueOf(x05Var.a), Double.valueOf(d));
                long j = x05Var.a;
                ArrayList arrayList5 = b15Var.j1;
                ArrayList arrayList6 = b15Var.i1;
                int size2 = arrayList6.size();
                int i10 = 0;
                while (true) {
                    if (i10 < size2) {
                        Object obj = arrayList6.get(i10);
                        i10++;
                        x05 x05Var2 = (x05) obj;
                        if (x05Var2.a == j) {
                            x05Var2.h = d;
                        }
                    }
                }
                if (b15Var.B0() && b15Var.w1 != 0) {
                    b15Var.F0();
                }
                for (int i11 = 0; i11 < arrayList5.size(); i11++) {
                    if (((x05) arrayList5.get(i11)).a == j) {
                        b15Var.r1.h(i11 + 1, b15.N1);
                        return;
                    }
                }
                return;
            case 13:
                yw9 yw9Var = (yw9) this.b;
                by9 by9Var = (by9) this.c;
                by9 by9Var2 = (by9) this.d;
                Handler handler = (Handler) this.e;
                if (yw9Var.r0 && yw9Var.W == 0 && yw9Var.T) {
                    yw9Var.N.f(yw9Var.L, yw9Var.D, false);
                    yw9Var.U = false;
                    yw9Var.V = false;
                    yw9Var.c0 = 0.0f;
                    yw9Var.W = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    yw9Var.X = elapsedRealtimeNanos;
                    yw9Var.Y = elapsedRealtimeNanos;
                    yw9Var.d0 = by9Var;
                    yw9Var.e0 = by9Var2;
                    String[] strArr2 = ny9.a;
                    synchronized (ny9.class) {
                        ny9.b();
                        if (by9Var == by9Var2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = ny9.a(by9Var == by9.b ? 0 : 1);
                    }
                    yw9Var.b0 = a;
                    yw9Var.Z = ((Math.max(uv7.n3, Math.min(uv7.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    yw9Var.a0 = (r4 - r5) * 1000000;
                    yw9Var.i.b("synthetic camera switch started: from=" + by9Var + ", to=" + by9Var2 + ", expectedWaitMs=" + yw9Var.b0 + ", targetBlurRadiusPx=" + (((yw9Var.N.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((yw9Var.Z + yw9Var.a0) / 1000000));
                    yw9Var.Q = -1L;
                    handler.removeCallbacks(yw9Var.y0);
                    handler.post(yw9Var.y0);
                    return;
                }
                return;
            case 14:
                n2a n2aVar = (n2a) this.b;
                l2a l2aVar = n2aVar.n;
                TLObject tLObject6 = (TLObject) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                ArrayList arrayList8 = n2aVar.i;
                ?? r6 = n2aVar.c;
                int i12 = n2aVar.a;
                boolean z5 = n2aVar.b;
                if (tLObject6 instanceof TLRPC.TL_messages_savedDialogs) {
                    n2aVar.e = true;
                    TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject6;
                    oj7.s1(i12).k4(tL_messages_savedDialogs.users, false);
                    oj7.s1(i12).d4(tL_messages_savedDialogs.chats, false);
                    cm7.a0(i12).q1(tL_messages_savedDialogs.users, tL_messages_savedDialogs.chats, true, true);
                    cm7.a0(i12).n1(tL_messages_savedDialogs.messages, false, true, false, 0, false, 3, 0L);
                    int i13 = 0;
                    while (i13 < tL_messages_savedDialogs.dialogs.size()) {
                        m2a b = m2a.b(i12, tL_messages_savedDialogs.dialogs.get(i13), tL_messages_savedDialogs.messages);
                        ?? r11 = r8;
                        while (true) {
                            if (r11 < r6.size()) {
                                i3 = i12;
                                if (((m2a) r6.get(r11)).a == b.a) {
                                    b.e = ((m2a) r6.get(r11)).e;
                                    ((m2a) r6.get(r11)).b = b.b;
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
                                i4 = ((m2a) arrayList8.get(i4)).a != b.a ? i4 + 1 : 0;
                            } else {
                                arrayList8.add(b);
                                if (b.d()) {
                                    n2aVar.h++;
                                }
                            }
                        }
                        i13++;
                        i12 = i3;
                        r8 = false;
                    }
                    n2aVar.f = true;
                    n2aVar.g = tL_messages_savedDialogs.dialogs.size();
                    n2aVar.l();
                    bm.r(l2aVar);
                    bm.g3(l2aVar, 450L);
                    n2aVar.b = false;
                } else {
                    int i14 = i12;
                    if (tLObject6 instanceof TLRPC.TL_messages_savedDialogsSlice) {
                        n2aVar.e = true;
                        TLRPC.TL_messages_savedDialogsSlice tL_messages_savedDialogsSlice = (TLRPC.TL_messages_savedDialogsSlice) tLObject6;
                        oj7.s1(i14).k4(tL_messages_savedDialogsSlice.users, false);
                        oj7.s1(i14).d4(tL_messages_savedDialogsSlice.chats, false);
                        cm7.a0(i14).q1(tL_messages_savedDialogsSlice.users, tL_messages_savedDialogsSlice.chats, true, true);
                        cm7.a0(i14).n1(tL_messages_savedDialogsSlice.messages, false, true, false, 0, false, 3, 0L);
                        int i15 = 0;
                        while (i15 < tL_messages_savedDialogsSlice.dialogs.size()) {
                            int i16 = i14;
                            m2a b2 = m2a.b(i16, tL_messages_savedDialogsSlice.dialogs.get(i15), tL_messages_savedDialogsSlice.messages);
                            int i17 = 0;
                            while (true) {
                                if (i17 < r6.size()) {
                                    if (((m2a) r6.get(i17)).a == b2.a) {
                                        b2.e = ((m2a) r6.get(i17)).e;
                                        ((m2a) r6.get(i17)).b = b2.b;
                                    } else {
                                        i17++;
                                    }
                                }
                            }
                            while (true) {
                                if (i2 < arrayList8.size()) {
                                    i2 = ((m2a) arrayList8.get(i2)).a != b2.a ? i2 + 1 : 0;
                                } else {
                                    arrayList8.add(b2);
                                    if (b2.d()) {
                                        n2aVar.h++;
                                    }
                                }
                            }
                            i15++;
                            i14 = i16;
                        }
                        i12 = i14;
                        n2aVar.g = tL_messages_savedDialogsSlice.count;
                        ArrayList arrayList9 = n2aVar.j;
                        int i18 = 0;
                        for (int i19 = 0; i19 < arrayList9.size(); i19++) {
                            if (((m2a) arrayList9.get(i19)).b) {
                                i18++;
                            }
                        }
                        if (arrayList8.size() + i18 < n2aVar.g && tL_messages_savedDialogsSlice.dialogs.size() != 0) {
                            z2 = false;
                        }
                        n2aVar.f = z2;
                        n2aVar.l();
                        bm.r(l2aVar);
                        bm.g3(l2aVar, 450L);
                        n2aVar.b = false;
                    } else {
                        i12 = i14;
                        if (tLObject6 instanceof TLRPC.TL_messages_savedDialogsNotModified) {
                            n2aVar.e = true;
                            arrayList8.addAll(arrayList7);
                            n2aVar.g = ((TLRPC.TL_messages_savedDialogsNotModified) tLObject6).count;
                            n2aVar.h = 0;
                            for (int i20 = 0; i20 < arrayList7.size(); i20++) {
                                if (((m2a) arrayList7.get(i20)).d()) {
                                    n2aVar.h++;
                                }
                            }
                            boolean z6 = n2aVar.f;
                            boolean z7 = arrayList8.size() >= n2aVar.g;
                            n2aVar.f = z7;
                            n2aVar.b = false;
                            if (z7 && !z6) {
                                n2aVar.l();
                            }
                        } else if (tL_error4 != null) {
                            n2aVar.e = true;
                            if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error4.text)) {
                                n2aVar.b = true;
                            }
                        }
                    }
                }
                if (n2aVar.b != z5) {
                    oj7.s1(i12).a4.edit().putBoolean("savedMessagesUnsupported", n2aVar.b).apply();
                }
                n2aVar.d = false;
                return;
            case 15:
                f6a f6aVar = (f6a) this.b;
                om3 om3Var = (om3) this.c;
                Activity activity2 = (Activity) this.d;
                v06 v06Var = (v06) this.e;
                om3Var.showDialog(new jk5(activity2, om3Var.getResourceProvider(), new wy9((Object) f6aVar, (Object) om3Var, (byte) 9)));
                v06Var.v();
                return;
            case 16:
                f6a f6aVar2 = (f6a) this.b;
                om3 om3Var2 = (om3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                v06 v06Var2 = (v06) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                cyb resourceProvider = om3Var2.getResourceProvider();
                wy9 wy9Var = new wy9((Object) f6aVar2, (Object) tL_sponsoredPeer, (byte) 8);
                int i21 = rk9.r1;
                int currentAccount = om3Var2.getCurrentAccount();
                Activity parentActivity = om3Var2.getParentActivity();
                if (parentActivity != null) {
                    TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
                    tL_messages_reportSponsoredMessage.random_id = bArr;
                    tL_messages_reportSponsoredMessage.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new ou(parentActivity, resourceProvider, bArr, om3Var2, wy9Var, currentAccount));
                }
                v06Var2.v();
                return;
            case 17:
                tga tgaVar = (tga) this.b;
                fga fgaVar = (fga) this.c;
                File file2 = (File) this.d;
                db7 db7Var = (db7) this.e;
                TLRPC.Document F0 = fgaVar.m.F0();
                if (F0.thumbs.isEmpty() || (F0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = ut5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            F0.thumbs.clear();
                            F0.thumbs.add(ut5.V(H2, 90.0f, 90.0f, 55, fgaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        F0.thumbs.clear();
                        cg4.g(e3, true);
                    }
                }
                bm.f3(new e98((Object) tgaVar, (Object) fgaVar, (Object) file2, (Object) F0, (Object) db7Var, (byte) 23));
                return;
            case 18:
                tga tgaVar2 = (tga) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                fga fgaVar2 = (fga) this.d;
                String str6 = (String) this.e;
                if (tLObject7 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    sy6 mediaDataController = tgaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.J.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.O.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) fgaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    z = false;
                }
                ArrayList arrayList10 = (ArrayList) tgaVar2.a.remove(str6);
                if (arrayList10 == null || arrayList10.isEmpty()) {
                    return;
                }
                if (z) {
                    tgaVar2.getMessagesStorage().v1(((fga) arrayList10.get(0)).m.k, null, null, false);
                }
                v6a secretChatHelper = tgaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) fgaVar2.d;
                db7 db7Var2 = fgaVar2.m;
                secretChatHelper.j(decryptedMessage, db7Var2.k, fgaVar2.n, null, null, db7Var2);
                return;
            case 19:
                hga hgaVar = (hga) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_messages_initHistoryImport tL_messages_initHistoryImport = (TLRPC.TL_messages_initHistoryImport) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                boolean z8 = tLObject8 instanceof TLRPC.TL_messages_historyImport;
                kga kgaVar = hgaVar.b;
                tga tgaVar3 = kgaVar.q;
                if (!z8) {
                    tgaVar3.E.l(kgaVar.j);
                    tgaVar3.getNotificationCenter().k(uv7.x1, Long.valueOf(kgaVar.j), tL_messages_initHistoryImport, tL_error5);
                    return;
                }
                kgaVar.k = ((TLRPC.TL_messages_historyImport) tLObject8).id;
                ArrayList arrayList11 = kgaVar.f;
                HashSet hashSet = kgaVar.c;
                hashSet.remove(kgaVar.a);
                tgaVar3.getNotificationCenter().k(uv7.x1, Long.valueOf(kgaVar.j));
                if (hashSet.isEmpty()) {
                    TLRPC.TL_messages_startHistoryImport tL_messages_startHistoryImport = new TLRPC.TL_messages_startHistoryImport();
                    tL_messages_startHistoryImport.peer = kgaVar.g;
                    tL_messages_startHistoryImport.import_id = kgaVar.k;
                    tgaVar3.getConnectionsManager().sendRequest(tL_messages_startHistoryImport, new jga(kgaVar, tL_messages_startHistoryImport));
                }
                kgaVar.n = SystemClock.elapsedRealtime();
                int size3 = arrayList11.size();
                for (int i22 = 0; i22 < size3; i22++) {
                    tgaVar3.getFileLoader().j0(false, 67108864, (String) arrayList11.get(i22), true);
                }
                return;
            case 20:
                nga ngaVar = (nga) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet = (TLRPC.TL_stickers_createStickerSet) this.d;
                TLObject tLObject9 = (TLObject) this.c;
                oga ogaVar = ngaVar.b;
                tga tgaVar4 = ogaVar.o;
                tgaVar4.G.remove(ogaVar.e);
                if (tL_error6 == null) {
                    tgaVar4.getNotificationCenter().k(uv7.y1, ogaVar.e);
                } else {
                    tgaVar4.getNotificationCenter().k(uv7.y1, ogaVar.e, tL_stickers_createStickerSet, tL_error6);
                }
                if (tLObject9 instanceof TLRPC.TL_messages_stickerSet) {
                    if (tgaVar4.getNotificationCenter().a.indexOfKey(uv7.z1) >= 0) {
                        tgaVar4.getNotificationCenter().k(uv7.z1, tLObject9);
                        return;
                    } else {
                        tgaVar4.getMediaDataController().i2(null, tLObject9, 2, null, false, false);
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
                    gka gkaVar = sessionsActivity.a;
                    if (gkaVar != null) {
                        gkaVar.f();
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
                    gka gkaVar2 = sessionsActivity2.a;
                    if (gkaVar2 != null) {
                        gkaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 23:
                fka fkaVar = (fka) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                rb1 rb1Var = (rb1) this.d;
                fkaVar.a = tLObject10;
                fkaVar.b = tL_error9;
                rb1Var.run();
                return;
            case 24:
                ((cla) this.b).f0((TLRPC.TL_error) this.e, (TLObject) this.c, (String) this.d);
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
                wna wnaVar = (wna) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                dna dnaVar = (dna) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                dnaVar.didReceivedNotification(uv7.v5, wnaVar.a, Long.valueOf(-dialog.id));
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                v4b v4bVar = (v4b) this.b;
                TLObject tLObject12 = (TLObject) this.c;
                mza mzaVar = (mza) this.d;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.e;
                if (!(tLObject12 instanceof TLRPC.TL_messages_chatFull)) {
                    e41 Z = v4bVar.j().Z(tL_error10);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject12;
                oj7.s1(v4bVar.a).k4(tL_messages_chatFull.users, false);
                oj7.s1(v4bVar.a).d4(tL_messages_chatFull.chats, false);
                oj7.s1(v4bVar.a).c4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    mzaVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.H0, v4bVar.getContext());
                alertDialog$Builder.a.S = ki6.M0(2131750211, null);
                alertDialog$Builder.a.U = ki6.M0(2131750212, null);
                o40.v(null, 2131747473, alertDialog$Builder, null);
                return;
        }
    }

    public /* synthetic */ iy8(cla claVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 24;
        this.b = claVar;
        this.e = tL_error;
        this.c = tLObject;
        this.d = str;
    }

    public /* synthetic */ iy8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ iy8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
    }

    public /* synthetic */ iy8(TLObject tLObject, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = tLObject;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
