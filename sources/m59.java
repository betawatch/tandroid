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
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m59(d3b d3bVar, String str, TL_account.inputSimStatus inputsimstatus, sw9 sw9Var) {
        this.a = (byte) 27;
        this.b = d3bVar;
        this.d = str;
        this.c = inputsimstatus;
        this.e = sw9Var;
    }

    private final void a() {
        TL_account.inputSimStatus inputsimstatus;
        d3b d3bVar = (d3b) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        sw9 sw9Var = (sw9) this.e;
        String str = "fallback";
        if (!(tLObject instanceof kgc)) {
            StringBuilder sb = new StringBuilder("requestSimBindNative error ");
            sb.append(tL_error != null ? tL_error.text : null);
            d3bVar.v(sb.toString());
            if (tL_error != null && !"SIM_BIND_UNAVAILABLE".equals(tL_error.text)) {
                str = tL_error.text;
            }
            sw9Var.a(str);
            return;
        }
        String str2 = ((kgc) tLObject).nonce;
        h3b d = i3b.d(d3bVar.d, a.b, d3bVar.a());
        if (!d.b && (inputsimstatus = d.a) != null && inputsimstatus.status == o7c.a && !inputsimstatus.ambiguous) {
            if (((inputsimstatus == null || (inputsimstatus.flags & 2) == 0) ? -1 : inputsimstatus.matched_subscription_id) > 0) {
                inputsimstatus.trigger = d3bVar.a ? "recovery" : "bind";
                inputsimstatus.seq = d3bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
                hqc hqcVar = new hqc();
                hqcVar.nonce = str2;
                hqcVar.status = inputsimstatus;
                d3bVar.getConnectionsManager().sendRequest(hqcVar, new nk2((Object) d3bVar, (Object) inputsimstatus, (Object) sw9Var, true, (Object) str2, (byte) 5), 2);
                return;
            }
        }
        d3bVar.v("native: no match on the live check");
        sw9Var.a("fallback");
    }

    private final void b() {
        hdb hdbVar = (hdb) this.b;
        TLObject tLObject = (TLObject) this.c;
        TL_wallet.nftItem nftitem = (TL_wallet.nftItem) this.e;
        String str = (String) this.d;
        if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
            TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
            if ((tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) && !hdbVar.L && hdbVar.g3 == nftitem && TextUtils.equals(hdbVar.F2, str)) {
                wp7.w1(hdbVar.a).q4(tL_payments_uniqueStarGift.users, false);
                wp7.w1(hdbVar.a).j4(tL_payments_uniqueStarGift.chats, false);
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) tL_payments_uniqueStarGift.gift;
                c.T(nftitem.gift, tL_starGiftUnique);
                nftitem.gift = tL_starGiftUnique;
                hdbVar.m2(str, tL_starGiftUnique, hdbVar.D2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:331:0x0869, code lost:
    
        if (r8 == null) goto L280;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Uri fromFile;
        int indexOf;
        int a;
        byte b = 20;
        String str = null;
        r8 = null;
        SQLiteCursor sQLiteCursor = null;
        str = null;
        r9 = 1;
        r9 = 1;
        r9 = 1;
        r9 = 1;
        char c = 1;
        char c2 = 1;
        r9 = true;
        boolean z = true;
        r10 = false;
        r10 = false;
        r10 = false;
        r10 = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                String[] strArr = (String[]) this.c;
                String str2 = (String) this.d;
                String str3 = (String) this.e;
                RectF rectF = ProfileActivity.o7;
                if (an.G1(profileActivity.getParentActivity())) {
                    o6e.N0(profileActivity.getParentActivity(), profileActivity, strArr[0], str2, str3, new u42(profileActivity, (byte) 7), null);
                    return;
                }
                return;
            case 1:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                int[] iArr = (int[]) this.e;
                RectF rectF2 = ProfileActivity.o7;
                if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                    profileActivity2.getClass();
                    w51.b0(profileActivity2).g0(tL_error, false);
                }
                if (profileActivity2.z4 == iArr[0]) {
                    profileActivity2.z4 = 0;
                    return;
                }
                return;
            case 2:
                df dfVar = (df) this.b;
                boolean[] zArr = (boolean[]) this.c;
                Activity activity = (Activity) this.d;
                File file = (File) this.e;
                RectF rectF3 = ProfileActivity.o7;
                try {
                    dfVar.dismiss();
                } catch (Exception unused) {
                }
                if (!zArr[0]) {
                    if (activity != null) {
                        Toast.makeText(activity, oo6.M0(2131751028, null), 0).show();
                        return;
                    }
                    return;
                }
                int i = Build.VERSION.SDK_INT;
                if (i >= 24) {
                    a.d();
                    fromFile = FileProvider.c(activity, "org.telegram.messenger.beta.provider", file);
                } else {
                    fromFile = Uri.fromFile(file);
                }
                Intent intent = new Intent("android.intent.action.SEND");
                if (i >= 24) {
                    intent.addFlags(1);
                }
                intent.setType("message/rfc822");
                intent.putExtra("android.intent.extra.EMAIL", "");
                intent.putExtra("android.intent.extra.SUBJECT", "Logs from " + oo6.D0().y0().format(System.currentTimeMillis()));
                intent.putExtra("android.intent.extra.STREAM", fromFile);
                if (activity != null) {
                    try {
                        activity.startActivityForResult(Intent.createChooser(intent, "Select email application."), 500);
                        return;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                return;
            case 3:
                j79 j79Var = (j79) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                aee aeeVar = (aee) this.d;
                TLRPC.Photo photo = (TLRPC.Photo) this.e;
                ProfileActivity profileActivity3 = j79Var.b;
                profileActivity3.r0.g1--;
                if (tLObject2 instanceof doc) {
                    doc docVar = (doc) tLObject2;
                    profileActivity3.getMessagesController().q4(docVar.users, false);
                    TLRPC.User b2 = profileActivity3.getMessagesController().b2(Long.valueOf(aeeVar.n));
                    TLRPC.Photo photo2 = docVar.photo;
                    if (photo2 instanceof TLRPC.TL_photo) {
                        ArrayList arrayList = profileActivity3.r0.Z0;
                        if (!arrayList.isEmpty() && (indexOf = arrayList.indexOf(photo)) >= 0) {
                            arrayList.set(indexOf, photo2);
                        }
                        if (b2 != null) {
                            b2.photo.photo_id = docVar.photo.id;
                            aeeVar.v(b2);
                            aeeVar.u(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 4:
                u79 u79Var = (u79) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                uec uecVar = (uec) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                ProfileActivity profileActivity4 = u79Var.c.e;
                profileActivity4.T3(null);
                if (!(tLObject3 instanceof TL_fragment.TL_collectibleInfo)) {
                    w51.e0(tL_error2);
                    return;
                }
                TLObject b22 = profileActivity4.h1 != 0 ? profileActivity4.getMessagesController().b2(Long.valueOf(profileActivity4.h1)) : profileActivity4.getMessagesController().O0(Long.valueOf(profileActivity4.i1));
                if (profileActivity4.getParentActivity() != null) {
                    a05.a(profileActivity4.getParentActivity(), 0, uecVar.username, b22, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity4.D0);
                    return;
                }
                return;
            case 5:
                final la9 la9Var = (la9) this.b;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) this.c;
                q85 q85Var = (q85) this.d;
                final View view = (View) this.e;
                vxa vxaVar = la9Var.a;
                if (savedStarGift.unsaved) {
                    savedStarGift.unsaved = false;
                    q85Var.i(savedStarGift, true, false);
                    ndd nddVar = new ndd();
                    nddVar.stargift = la9Var.e.h(savedStarGift);
                    nddVar.unsave = savedStarGift.unsaved;
                    ConnectionsManager.getInstance(la9Var.b).sendRequest(nddVar, null, 64);
                }
                boolean z3 = savedStarGift.pinned_to_top;
                final boolean z4 = !z3;
                if (la9Var.e.r(savedStarGift, z4, false)) {
                    new oa9(la9Var.getContext(), vxaVar.c, savedStarGift, la9Var.c, new wfe() { // from class: fa9
                        @Override // wfe
                        public final Object run() {
                            ((q85) view).d(z4, true);
                            la9 la9Var2 = la9.this;
                            la9Var2.f.B0(0);
                            return w51.b0(la9Var2.a.a);
                        }
                    }).show();
                    return;
                }
                if (z3) {
                    rw2.v(null, 2131749746, w51.b0(vxaVar.a), R.raw.ic_unpin, 36);
                } else {
                    w51.b0(vxaVar.a).I(R.raw.ic_pin, oo6.M0(2131749953, null), oo6.M0(2131749954, null)).j();
                }
                ((q85) view).d(z4, true);
                la9Var.f.B0(0);
                return;
            case 6:
                mce mceVar = (mce) this.b;
                yf9 yf9Var = (yf9) this.c;
                fge fgeVar = (fge) this.d;
                ege egeVar = (ege) this.e;
                if (yf9.d(mceVar.getParentActivity())) {
                    yf9Var.e();
                    nn8 nn8Var = new nn8(10, false, false, null);
                    nn8Var.M = (byte) 1;
                    nn8Var.N = false;
                    nn8Var.I = false;
                    nn8Var.b0 = new sg8(fgeVar, mceVar, egeVar, false, (byte) 2);
                    mceVar.presentFragment(nn8Var);
                    return;
                }
                return;
            case 7:
                String str4 = (String) this.d;
                fge fgeVar2 = (fge) this.b;
                e eVar = (e) this.c;
                ege egeVar2 = (ege) this.e;
                try {
                    Point f1 = an.f1();
                    Bitmap H = lz5.H(str4, null, f1.x, f1.y, true);
                    if (H != null) {
                        str = yf9.l(H, fgeVar2);
                        H.recycle();
                    }
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
                an.h3(new wf9(eVar, str, egeVar2));
                return;
            case 8:
                qh9 qh9Var = (qh9) this.b;
                ms7 ms7Var = (ms7) this.c;
                ph9 ph9Var = (ph9) this.d;
                s9d s9dVar = (s9d) this.e;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        sQLiteCursor = ms7Var.b.queryFinalized("SELECT id FROM quick_replies_messages WHERE topic_id = ?", Integer.valueOf(ph9Var.a));
                        while (sQLiteCursor.next()) {
                            arrayList2.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                        }
                    } catch (Throwable th2) {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    break;
                }
                sQLiteCursor.dispose();
                an.h3(new m59((Object) qh9Var, (Object) arrayList2, (Object) ph9Var, (Object) s9dVar, (byte) 9));
                return;
            case 9:
                qh9 qh9Var2 = (qh9) this.b;
                ArrayList<Integer> arrayList3 = (ArrayList) this.c;
                ph9 ph9Var2 = (ph9) this.d;
                s9d s9dVar2 = (s9d) this.e;
                int i2 = qh9Var2.a;
                if (arrayList3.isEmpty() || arrayList3.size() < ph9Var2.a()) {
                    h6d h6dVar = new h6d();
                    h6dVar.shortcut_id = ph9Var2.a;
                    ConnectionsManager.getInstance(i2).sendRequest(h6dVar, new l39(qh9Var2, arrayList3, s9dVar2, (byte) 6));
                    return;
                } else {
                    s9dVar2.id = arrayList3;
                    for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                        s9dVar2.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i2).sendRequest(s9dVar2, null);
                    return;
                }
            case 10:
                vf6 vf6Var = (vf6) this.b;
                IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.c;
                String str5 = (String) this.d;
                oq9 oq9Var = (oq9) this.e;
                if (vf6Var != null && ((fg6) vf6Var).b.compareTo(uf6.c) >= 0) {
                    androidx.car.app.utils.e.c(iOnDoneCallback, str5, oq9Var);
                    return;
                }
                androidx.car.app.utils.e.f(iOnDoneCallback, str5, new IllegalStateException("Lifecycle is not at least created when dispatching " + oq9Var));
                return;
            case 11:
                n4a n4aVar = (n4a) this.b;
                r5a r5aVar = (r5a) this.c;
                r5a r5aVar2 = (r5a) this.d;
                Handler handler = (Handler) this.e;
                if (n4aVar.W0 && n4aVar.z0 == 0 && n4aVar.w0) {
                    n4aVar.X.g(n4aVar.V, n4aVar.N, false);
                    n4aVar.x0 = false;
                    n4aVar.y0 = false;
                    n4aVar.F0 = 0.0f;
                    n4aVar.z0 = (byte) 1;
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    n4aVar.A0 = elapsedRealtimeNanos;
                    n4aVar.B0 = elapsedRealtimeNanos;
                    n4aVar.N0 = n4aVar.O0;
                    n4aVar.O0 = false;
                    n4aVar.i2 = 0L;
                    n4aVar.h2 = 0L;
                    n4aVar.g2 = 0L;
                    n4aVar.f2 = 0L;
                    n4aVar.G0 = r5aVar;
                    n4aVar.H0 = r5aVar2;
                    String[] strArr2 = e6a.a;
                    synchronized (e6a.class) {
                        e6a.b();
                        if (r5aVar == r5aVar2) {
                            throw new IllegalArgumentException("Camera switch direction must change");
                        }
                        a = e6a.a(r5aVar == r5a.b ? 0 : 1);
                    }
                    n4aVar.E0 = a;
                    n4aVar.C0 = ((Math.max(q28.n3, Math.min(q28.W4, 300 - ((Math.max(0, a - 400) * 3) / 20))) * 45) / 100) * 1000000;
                    n4aVar.D0 = (r2 - r3) * 1000000;
                    n4aVar.s.b("synthetic camera switch started: from=" + r5aVar + ", to=" + r5aVar2 + ", expectedWaitMs=" + n4aVar.E0 + ", targetBlurRadiusPx=" + (((n4aVar.X.a * 4.0f) / 48.0f) * 1.15f) + ", overdueBlurGrowth=0.35, revealMs=" + ((n4aVar.C0 + n4aVar.D0) / 1000000));
                    n4aVar.t0 = -1L;
                    handler.removeCallbacks(n4aVar.d1);
                    handler.post(n4aVar.d1);
                    return;
                }
                return;
            case 12:
                jaa jaaVar = (jaa) this.b;
                haa haaVar = jaaVar.n;
                TLObject tLObject4 = (TLObject) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                ArrayList arrayList5 = jaaVar.i;
                ArrayList arrayList6 = jaaVar.c;
                int i4 = jaaVar.a;
                boolean z5 = jaaVar.b;
                if (tLObject4 instanceof slc) {
                    jaaVar.e = true;
                    slc slcVar = (slc) tLObject4;
                    wp7.w1(i4).q4(slcVar.users, false);
                    wp7.w1(i4).j4(slcVar.chats, false);
                    ms7.b0(i4).r1(slcVar.users, slcVar.chats, true, true);
                    ms7.b0(i4).o1(slcVar.messages, false, true, false, 0, false, 3, 0L);
                    for (int i5 = 0; i5 < slcVar.dialogs.size(); i5++) {
                        iaa b3 = iaa.b(i4, slcVar.dialogs.get(i5), slcVar.messages);
                        int i6 = 0;
                        while (true) {
                            if (i6 < arrayList6.size()) {
                                if (((iaa) arrayList6.get(i6)).a == b3.a) {
                                    b3.e = ((iaa) arrayList6.get(i6)).e;
                                    ((iaa) arrayList6.get(i6)).b = b3.b;
                                } else {
                                    i6++;
                                }
                            }
                        }
                        int i7 = 0;
                        while (true) {
                            if (i7 >= arrayList5.size()) {
                                arrayList5.add(b3);
                                if (b3.d()) {
                                    jaaVar.h++;
                                }
                            } else if (((iaa) arrayList5.get(i7)).a != b3.a) {
                                i7++;
                            }
                        }
                    }
                    jaaVar.f = true;
                    jaaVar.g = slcVar.dialogs.size();
                    jaaVar.l();
                    an.r(haaVar);
                    an.i3(haaVar, 450L);
                    jaaVar.b = false;
                } else if (tLObject4 instanceof ulc) {
                    jaaVar.e = true;
                    ulc ulcVar = (ulc) tLObject4;
                    wp7.w1(i4).q4(ulcVar.users, false);
                    wp7.w1(i4).j4(ulcVar.chats, false);
                    ms7.b0(i4).r1(ulcVar.users, ulcVar.chats, true, true);
                    ms7.b0(i4).o1(ulcVar.messages, false, true, false, 0, false, 3, 0L);
                    for (int i8 = 0; i8 < ulcVar.dialogs.size(); i8++) {
                        iaa b4 = iaa.b(i4, ulcVar.dialogs.get(i8), ulcVar.messages);
                        int i9 = 0;
                        while (true) {
                            if (i9 < arrayList6.size()) {
                                if (((iaa) arrayList6.get(i9)).a == b4.a) {
                                    b4.e = ((iaa) arrayList6.get(i9)).e;
                                    ((iaa) arrayList6.get(i9)).b = b4.b;
                                } else {
                                    i9++;
                                }
                            }
                        }
                        int i10 = 0;
                        while (true) {
                            if (i10 >= arrayList5.size()) {
                                arrayList5.add(b4);
                                if (b4.d()) {
                                    jaaVar.h++;
                                }
                            } else if (((iaa) arrayList5.get(i10)).a != b4.a) {
                                i10++;
                            }
                        }
                    }
                    jaaVar.g = ulcVar.count;
                    ArrayList arrayList7 = jaaVar.j;
                    int i11 = 0;
                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                        if (((iaa) arrayList7.get(i12)).b) {
                            i11++;
                        }
                    }
                    if (arrayList5.size() + i11 < jaaVar.g && ulcVar.dialogs.size() != 0) {
                        z = false;
                    }
                    jaaVar.f = z;
                    jaaVar.l();
                    an.r(haaVar);
                    an.i3(haaVar, 450L);
                    jaaVar.b = false;
                } else if (tLObject4 instanceof tlc) {
                    jaaVar.e = true;
                    arrayList5.addAll(arrayList4);
                    jaaVar.g = ((tlc) tLObject4).count;
                    jaaVar.h = 0;
                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                        if (((iaa) arrayList4.get(i13)).d()) {
                            jaaVar.h++;
                        }
                    }
                    boolean z6 = jaaVar.f;
                    boolean z7 = arrayList5.size() >= jaaVar.g;
                    jaaVar.f = z7;
                    jaaVar.b = false;
                    if (z7 && !z6) {
                        jaaVar.l();
                    }
                } else if (tL_error3 != null) {
                    jaaVar.e = true;
                    if ("SAVED_DIALOGS_UNSUPPORTED".equals(tL_error3.text)) {
                        jaaVar.b = true;
                    }
                }
                if (jaaVar.b != z5) {
                    wp7.w1(i4).d4.edit().putBoolean("savedMessagesUnsupported", jaaVar.b).apply();
                }
                jaaVar.d = false;
                return;
            case 13:
                eea eeaVar = (eea) this.b;
                yp3 yp3Var = (yp3) this.c;
                Activity activity2 = (Activity) this.d;
                w66 w66Var = (w66) this.e;
                yp3Var.showDialog(new xp5(activity2, yp3Var.getResourceProvider(), new wz9(eeaVar, yp3Var, (byte) 21)));
                w66Var.v();
                return;
            case 14:
                eea eeaVar2 = (eea) this.b;
                yp3 yp3Var2 = (yp3) this.c;
                TLRPC.TL_sponsoredPeer tL_sponsoredPeer = (TLRPC.TL_sponsoredPeer) this.d;
                w66 w66Var2 = (w66) this.e;
                byte[] bArr = tL_sponsoredPeer.random_id;
                bqd resourceProvider = yp3Var2.getResourceProvider();
                wz9 wz9Var = new wz9(eeaVar2, tL_sponsoredPeer, b);
                int i14 = as9.u1;
                int currentAccount = yp3Var2.getCurrentAccount();
                Activity parentActivity = yp3Var2.getParentActivity();
                if (parentActivity != null) {
                    t8d t8dVar = new t8d();
                    t8dVar.random_id = bArr;
                    t8dVar.option = new byte[0];
                    ConnectionsManager.getInstance(currentAccount).sendRequest(t8dVar, new ov(parentActivity, resourceProvider, bArr, yp3Var2, wz9Var, currentAccount));
                }
                w66Var2.v();
                return;
            case 15:
                xoa xoaVar = (xoa) this.b;
                joa joaVar = (joa) this.c;
                File file2 = (File) this.d;
                hh7 hh7Var = (hh7) this.e;
                TLRPC.Document I0 = joaVar.m.I0();
                if (I0.thumbs.isEmpty() || (I0.thumbs.get(0).location instanceof TLRPC.TL_fileLocationUnavailable)) {
                    try {
                        Bitmap H2 = lz5.H(file2.getAbsolutePath(), null, 90.0f, 90.0f, true);
                        if (H2 != null) {
                            I0.thumbs.clear();
                            I0.thumbs.add(lz5.V(H2, 90.0f, 90.0f, 55, joaVar.d != null));
                            H2.recycle();
                        }
                    } catch (Exception e3) {
                        I0.thumbs.clear();
                        lk4.g(e3, true);
                    }
                }
                an.h3(new cs7(xoaVar, joaVar, file2, I0, hh7Var, (byte) 25));
                return;
            case 16:
                xoa xoaVar2 = (xoa) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                joa joaVar2 = (joa) this.e;
                String str6 = (String) this.d;
                if (tLObject5 != null) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject5;
                    c57 mediaDataController = xoaVar2.getMediaDataController();
                    mediaDataController.getClass();
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        mediaDataController.M.k(stickerSet.id, tL_messages_stickerSet);
                        String str7 = tL_messages_stickerSet.set.short_name;
                        if (str7 != null) {
                            mediaDataController.R.put(str7.toLowerCase(), tL_messages_stickerSet);
                        }
                    }
                    TLRPC.TL_documentAttributeSticker_layer55 tL_documentAttributeSticker_layer55 = (TLRPC.TL_documentAttributeSticker_layer55) joaVar2.h;
                    TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
                    tL_documentAttributeSticker_layer55.stickerset = tL_inputStickerSetShortName;
                    tL_inputStickerSetShortName.short_name = tL_messages_stickerSet.set.short_name;
                } else {
                    c2 = 0;
                }
                ArrayList arrayList8 = (ArrayList) xoaVar2.a.remove(str6);
                if (arrayList8 == null || arrayList8.isEmpty()) {
                    return;
                }
                if (c2 != 0) {
                    xoaVar2.getMessagesStorage().w1(((joa) arrayList8.get(0)).m.k, null, null, false);
                }
                uea secretChatHelper = xoaVar2.getSecretChatHelper();
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) joaVar2.d;
                hh7 hh7Var2 = joaVar2.m;
                secretChatHelper.j(decryptedMessage, hh7Var2.k, joaVar2.n, null, null, hh7Var2);
                return;
            case 17:
                loa loaVar = (loa) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                o7d o7dVar = (o7d) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z8 = tLObject6 instanceof zkc;
                ooa ooaVar = loaVar.b;
                xoa xoaVar3 = ooaVar.q;
                if (!z8) {
                    xoaVar3.H.l(ooaVar.j);
                    xoaVar3.getNotificationCenter().k(q28.x1, Long.valueOf(ooaVar.j), o7dVar, tL_error4);
                    return;
                }
                ooaVar.k = ((zkc) tLObject6).id;
                ArrayList arrayList9 = ooaVar.f;
                HashSet hashSet = ooaVar.c;
                hashSet.remove(ooaVar.a);
                xoaVar3.getNotificationCenter().k(q28.x1, Long.valueOf(ooaVar.j));
                if (hashSet.isEmpty()) {
                    had hadVar = new had();
                    hadVar.peer = ooaVar.g;
                    hadVar.import_id = ooaVar.k;
                    xoaVar3.getConnectionsManager().sendRequest(hadVar, new noa(ooaVar, hadVar));
                }
                ooaVar.n = SystemClock.elapsedRealtime();
                int size = arrayList9.size();
                for (int i15 = 0; i15 < size; i15++) {
                    xoaVar3.getFileLoader().k0(false, 67108864, (String) arrayList9.get(i15), true);
                }
                return;
            case 18:
                roa roaVar = (roa) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                lgd lgdVar = (lgd) this.d;
                TLObject tLObject7 = (TLObject) this.e;
                soa soaVar = roaVar.b;
                xoa xoaVar4 = soaVar.o;
                xoaVar4.J.remove(soaVar.e);
                if (tL_error5 == null) {
                    xoaVar4.getNotificationCenter().k(q28.y1, soaVar.e);
                } else {
                    xoaVar4.getNotificationCenter().k(q28.y1, soaVar.e, lgdVar, tL_error5);
                }
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    if (xoaVar4.getNotificationCenter().a.indexOfKey(q28.z1) >= 0) {
                        xoaVar4.getNotificationCenter().k(q28.z1, tLObject7);
                        return;
                    } else {
                        xoaVar4.getMediaDataController().j2(null, tLObject7, 2, null, false, false);
                        return;
                    }
                }
                return;
            case 19:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                df dfVar2 = (df) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLRPC.TL_webAuthorization tL_webAuthorization = (TLRPC.TL_webAuthorization) this.e;
                sessionsActivity.getClass();
                try {
                    dfVar2.dismiss();
                } catch (Exception e4) {
                    lk4.g(e4, true);
                }
                if (tL_error6 == null) {
                    sessionsActivity.d.remove(tL_webAuthorization);
                    sessionsActivity.z0();
                    msa msaVar = sessionsActivity.a;
                    if (msaVar != null) {
                        msaVar.f();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                SessionsActivity sessionsActivity2 = (SessionsActivity) this.b;
                df dfVar3 = (df) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.d;
                TLRPC.TL_authorization tL_authorization = (TLRPC.TL_authorization) this.e;
                sessionsActivity2.getClass();
                try {
                    dfVar3.dismiss();
                } catch (Exception e5) {
                    lk4.g(e5, true);
                }
                if (tL_error7 == null) {
                    sessionsActivity2.d.remove(tL_authorization);
                    sessionsActivity2.e.remove(tL_authorization);
                    sessionsActivity2.z0();
                    msa msaVar2 = sessionsActivity2.a;
                    if (msaVar2 != null) {
                        msaVar2.f();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                lsa lsaVar = (lsa) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.d;
                ad1 ad1Var = (ad1) this.e;
                lsaVar.a = tLObject8;
                lsaVar.b = tL_error8;
                ad1Var.run();
                return;
            case 22:
                ((jta) this.b).m0((TLRPC.TL_error) this.c, (TLObject) this.e, (String) this.d);
                return;
            case 23:
                TLObject tLObject9 = (TLObject) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                pw0 pw0Var = (pw0) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                if (!(tLObject9 instanceof TLRPC.TL_boolTrue)) {
                    if (zArr2[0]) {
                        return;
                    }
                    zArr2[0] = true;
                    pw0Var.a(Boolean.TRUE, "cancelled");
                    return;
                }
                userFull.bot_can_manage_emoji_status = true;
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                pw0Var.a(Boolean.TRUE, "allowed");
                return;
            case 24:
                bwa bwaVar = (bwa) this.b;
                AtomicReference atomicReference = (AtomicReference) this.c;
                jva jvaVar = (jva) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                atomicReference.set(null);
                jvaVar.didReceivedNotification(q28.z5, bwaVar.a, Long.valueOf(-dialog.id));
                return;
            case 25:
                d3b d3bVar = (d3b) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.e;
                d3bVar.y = false;
                int currentTime = d3bVar.getConnectionsManager().getCurrentTime();
                if (tLObject10 instanceof TLRPC.Updates) {
                    d3bVar.w = 0;
                    d3bVar.h = currentTime;
                    d3bVar.S = "ok";
                    d3bVar.b((TLRPC.Updates) tLObject10, "report");
                    if (d3bVar.c != null && d3bVar.c.restricted) {
                        d3bVar.S = "restricted";
                    }
                    z2 = true;
                } else {
                    if (tL_error9 != null) {
                        d3bVar.v("report error " + tL_error9.text);
                        String h = f3b.h(tL_error9);
                        if (h != null) {
                            d3bVar.S = h;
                        }
                        String str8 = tL_error9.text;
                        if (str8 == null || !str8.startsWith("FLOOD_WAIT_")) {
                            int i16 = tL_error9.code;
                            if (i16 != 400 && i16 != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(tL_error9.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(tL_error9.text)) {
                                d3bVar.w = currentTime + 60;
                            }
                        } else {
                            d3bVar.s = Math.max(60, Utilities.z(tL_error9.text).intValue()) + currentTime;
                        }
                    }
                    c = 0;
                }
                if (c != 0) {
                    d3bVar.f.remove(inputsimstatus);
                }
                d3bVar.D();
                ege egeVar3 = d3bVar.L;
                if (egeVar3 != null && d3bVar.K == inputsimstatus.seq) {
                    d3bVar.L = null;
                    d3bVar.K = 0L;
                    egeVar3.a(Boolean.valueOf(z2));
                }
                if (c != 0) {
                    d3bVar.m();
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                d3b d3bVar2 = (d3b) this.b;
                String str9 = (String) this.d;
                TL_account.inputSimStatus inputsimstatus2 = (TL_account.inputSimStatus) this.c;
                sw9 sw9Var = (sw9) this.e;
                hqc hqcVar = new hqc();
                hqcVar.nonce = str9;
                hqcVar.status = inputsimstatus2;
                d3bVar2.getConnectionsManager().sendRequest(hqcVar, new nk2((Object) d3bVar2, (Object) inputsimstatus2, (Object) sw9Var, false, (Object) str9, (byte) 5), 2);
                return;
            case 28:
                b();
                return;
            default:
                hdb hdbVar = (hdb) this.b;
                boolean[] zArr3 = (boolean[]) this.c;
                TL_stars.StarGiftAttribute starGiftAttribute = (TL_stars.StarGiftAttribute) this.d;
                u71[] u71VarArr = (u71[]) this.e;
                if (zArr3[0]) {
                    return;
                }
                zArr3[0] = true;
                TL_stars.StarGift q1 = hdbVar.q1();
                g55.c(hdbVar.a).j(q1.gift_id, new yw0(hdbVar, q1, starGiftAttribute, u71VarArr, zArr3, (byte) 8));
                return;
        }
    }

    public /* synthetic */ m59(m28 m28Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = m28Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }

    public /* synthetic */ m59(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ m59(String str, fge fgeVar, e eVar, ege egeVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = fgeVar;
        this.c = eVar;
        this.e = egeVar;
    }
}
