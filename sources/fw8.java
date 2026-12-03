// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.text.Editable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fw8 implements w70, vmc, rk9, vn9, ll9, ga4, flc, a1a, d4a, hr5, OnCompleteListener, yx4, e9, rb8, bf9, OnSuccessListener {
    public final /* synthetic */ byte a;
    public Object b;

    public fw8(Context context) {
        boolean isEmpty;
        this.a = (byte) 17;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.android.gms.appid", 0);
        this.b = sharedPreferences;
        File file = new File(context.getNoBackupFilesDir(), "com.google.android.gms.appid-no-backup");
        if (file.exists()) {
            return;
        }
        try {
            if (file.createNewFile()) {
                synchronized (this) {
                    isEmpty = sharedPreferences.getAll().isEmpty();
                }
                if (isEmpty) {
                    return;
                }
                Log.i("FirebaseMessaging", "App restored, clearing state");
                k();
            }
        } catch (IOException e) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Error creating file in no backup dir: " + e.getMessage());
            }
        }
    }

    @Override // vmc
    public final int A() {
        return ((zc9) this.b).F();
    }

    @Override // ga4
    public final void B() {
        ((ga4) this.b).B();
    }

    @Override // rk9
    public final void B1() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null) {
                    xn9 xn9Var = rn9Var.a;
                    km9 km9Var = xn9Var.R3;
                    if (km9Var != null) {
                        km9Var.g();
                    }
                    xn9Var.p3.onContentChanged();
                    break;
                }
                break;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null) {
                    xn9 xn9Var2 = qn9Var.a;
                    km9 km9Var2 = xn9Var2.R3;
                    if (km9Var2 != null) {
                        km9Var2.g();
                    }
                    xn9Var2.p3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // a1a
    public final boolean C1(int i) {
        return i == ((vja) this.b).r;
    }

    @Override // rb8
    public final Object D(sj9 sj9Var) {
        cy9 cy9Var = (cy9) this.b;
        cy9Var.a = sj9Var;
        return cy9Var;
    }

    @Override // a1a
    public final zl6 D0() {
        return null;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        k79 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.J(0, false, false);
        ol.d3(new am1(y, b));
        zArr[0] = true;
    }

    @Override // rk9
    public final yrb E0() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null) {
                    return rn9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null) {
                    return qn9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // ll9
    public final boolean F(ml9 ml9Var) {
        return false;
    }

    @Override // vn9
    public final void I() {
        gm9 gm9Var = (gm9) this.b;
        gm9Var.z0(false, true);
        int i = gm9Var.J0;
        gm9Var.C0(i != 2 ? i : 0, true);
    }

    @Override // vn9
    public final by5 J(View view) {
        return by5.K((gm9) this.b, view);
    }

    @Override // vmc
    public final int K() {
        zc9 zc9Var = (zc9) this.b;
        return zc9Var.n - zc9Var.B();
    }

    @Override // vn9
    public final void L() {
        gm9 gm9Var = (gm9) this.b;
        gm9Var.E0();
        bk3 bk3Var = gm9Var.z0;
        if (bk3Var == null) {
            return;
        }
        bk3Var.setLocked(gm9Var.j0());
    }

    @Override // rk9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null && charSequence != null && charSequence.length() > 0) {
                    rn9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null && charSequence != null && charSequence.length() > 0) {
                    qn9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // ll9
    public final void M(CharSequence charSequence) {
        fn9 fn9Var = ((gr9) this.b).F;
        if (fn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        fn9Var.a.B4(charSequence.toString());
    }

    @Override // w70
    public final void N(int i, int i2) {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        RectF rectF = ProfileActivity.Z6;
        long a = profileActivity.a();
        profileActivity.getMessagesController().U4(i, a);
        if (profileActivity.w2 == null && profileActivity.v2 == null) {
            return;
        }
        UndoView undoView = profileActivity.M;
        TLRPC.User X1 = profileActivity.getMessagesController().X1(Long.valueOf(a));
        TLRPC.UserFull userFull = profileActivity.w2;
        undoView.k(a, i2, X1, Integer.valueOf(userFull != null ? userFull.ttl_period : profileActivity.v2.ttl_period), null, null);
    }

    @Override // ll9
    public final void O(Editable editable) {
        gr9 gr9Var = (gr9) this.b;
        jl0 jl0Var = gr9Var.a;
        if (jl0Var != null) {
            jl0Var.s = true;
            jl0Var.r = gr9Var.r.r2;
        }
        gr9Var.w();
        fn9 fn9Var = gr9Var.F;
        if (fn9Var == null || gr9Var.a == null) {
            return;
        }
        fn9Var.a();
    }

    @Override // w70
    public final void Q() {
        ((ProfileActivity) this.b).presentFragment(new t70());
        dismiss();
    }

    @Override // vmc
    public final View R(int i) {
        return ((zc9) this.b).q(i);
    }

    @Override // ll9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // rk9
    public final xrb S0() {
        switch (this.a) {
            case 6:
                return (hk9) this.b;
            default:
                return (uo9) this.b;
        }
    }

    @Override // vmc
    public final int T(View view) {
        return zc9.v(view) + ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).bottomMargin;
    }

    @Override // vn9
    public final void U(un9 un9Var, View view) {
        gm9 gm9Var = (gm9) this.b;
        by5 K = by5.K(gm9Var, view);
        K.b0 = true;
        gm9Var.y0 = ko9.c(K, gm9Var, gm9Var.getParentActivity(), gm9Var.getResourceProvider(), un9Var, false);
    }

    public final void V(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // rk9
    public final jl0 Y0() {
        switch (this.a) {
            case 6:
                return ((hk9) this.b).a;
            default:
                return ((uo9) this.b).a;
        }
    }

    @Override // vn9
    public final boolean a(float f) {
        gm9 gm9Var = (gm9) this.b;
        FrameLayout frameLayout = gm9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        gm9Var.z0(z, true);
        return z;
    }

    @Override // a1a
    public final zl6 a1() {
        return null;
    }

    @Override // bf9
    public final void accept(Object obj, Object obj2) {
        xed xedVar = new xed((TaskCompletionSource) obj2);
        ufd ufdVar = (ufd) ((afd) obj).k();
        fi0 fi0Var = (fi0) this.b;
        Parcel e = ufdVar.e();
        int i = ffd.a;
        e.writeStrongBinder(xedVar);
        ffd.c(e, fi0Var);
        ufdVar.f(e, 1);
    }

    @Override // vn9
    public final void b(tr9 tr9Var, String str) {
        gm9 gm9Var = (gm9) this.b;
        n3c n3cVar = gm9Var.A0;
        if (n3cVar == null) {
            n3cVar = new n3c(new ik9(this, (byte) 2), gm9Var.getResourceProvider());
            gm9Var.A0 = n3cVar;
        }
        n3cVar.e(tr9Var, str);
    }

    @Override // vn9
    public final void c(int i) {
        ((gm9) this.b).q0(74, i);
    }

    @Override // vn9
    public final void d() {
        gm9 gm9Var = (gm9) this.b;
        ln9 ln9Var = gm9Var.Q.v3;
        gm9Var.C0((ln9Var != null && ln9Var.w() && gm9Var.Q.L4()) ? 1 : 0, true);
        gm9Var.D0();
        gm9Var.B0();
    }

    @Override // rk9
    public final boolean d1() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null && rn9Var.a.c5()) {
                    break;
                }
                break;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null && qn9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // w70
    public final void dismiss() {
        ((ProfileActivity) this.b).T0.U(null, null);
    }

    @Override // rk9, ll9
    public final void e(ml9 ml9Var) {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null) {
                    xn9 xn9Var = rn9Var.a;
                    xn9Var.p4(ml9Var);
                    xn9Var.p3.g(ml9Var, true);
                    break;
                }
                break;
            case 7:
            default:
                fn9 fn9Var = ((gr9) this.b).F;
                if (fn9Var != null) {
                    xn9 xn9Var2 = fn9Var.a;
                    xn9Var2.p4(ml9Var);
                    xn9Var2.p3.g(ml9Var, true);
                    break;
                }
                break;
            case 8:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null) {
                    xn9 xn9Var3 = qn9Var.a;
                    xn9Var3.p4(ml9Var);
                    xn9Var3.p3.g(ml9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ga4
    public final u7c e0(int i, int i2) {
        u7c e0 = ((ga4) this.b).e0(i, i2);
        return i2 != 1 ? e0 : new vw9(e0);
    }

    @Override // vn9
    public final void f() {
        gm9 gm9Var = (gm9) this.b;
        gm9Var.J0 = gm9Var.L0;
        gm9Var.z0(false, false);
        gm9Var.C0(2, true);
    }

    @Override // rk9
    public final void f2() {
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null) {
                    rn9Var.a.d4();
                    break;
                }
                break;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null) {
                    qn9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // d4a
    public final CharSequence getContentDescription() {
        jic jicVar;
        tsa tsaVar = (tsa) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(tsaVar.s)) {
                sb.append(tsaVar.s);
            }
            ssa ssaVar = tsaVar.r;
            if (ssaVar != null && (jicVar = ssaVar.e) != null) {
                CharSequence charSequence = (CharSequence) jicVar.g(0, Integer.valueOf(tsaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) tsaVar.r.e.g(-1, Integer.valueOf(tsaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) tsaVar.r.e.g(1, Integer.valueOf(tsaVar.r.a()));
                if (!TextUtils.isEmpty(charSequence2) && !TextUtils.isEmpty(charSequence3)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence2);
                    sb.append(" – ");
                    sb.append(charSequence3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Throwable th) {
            ue4.g(th, true);
            return tsaVar.s;
        }
    }

    @Override // ll9
    public final boolean h() {
        gr9 gr9Var = (gr9) this.b;
        fn9 fn9Var = gr9Var.F;
        if (fn9Var == null || gr9Var.a == null) {
            return false;
        }
        return fn9Var.a.c5();
    }

    @Override // flc
    public final boolean i() {
        return ((u3a) this.b).W.i != null;
    }

    @Override // d4a
    public final int i0() {
        ssa ssaVar = ((tsa) this.b).r;
        if (ssaVar == null) {
            return 0;
        }
        return ssaVar.c != null ? (r0.length - 1) * ssaVar.d : ssaVar.a() - ssaVar.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0620  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: dr4 | ki2 -> 0x0653, TryCatch #3 {dr4 | ki2 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final no3 j(aj2 aj2Var) {
        nk4 nk4Var;
        nk4 nk4Var2;
        nk4 nk4Var3;
        float f;
        float f2;
        sj sjVar;
        float f3;
        float f4;
        float f5;
        byte b;
        uj9[] uj9VarArr;
        ki2 ki2Var;
        dr4 e;
        pk0 pk0Var;
        int i;
        ub3 ub3Var;
        int i2;
        qaf qafVar;
        no3 no3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        uu2 uu2Var = (uu2) this.b;
        pk0 pk0Var2 = (pk0) aj2Var.c;
        if (pk0Var2 == null) {
            pk0Var2 = ((n17) aj2Var.b).J();
            aj2Var.c = pk0Var2;
        }
        rfd rfdVar = new rfd(pk0Var2);
        int i7 = 0;
        pk4 pk4Var = new pk4(pk0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) pk4Var.c;
        int i8 = pk0Var2.b;
        int i9 = pk0Var2.a;
        int i10 = (i8 * 3) / 388;
        int i11 = 3;
        if (i10 < 3) {
            i10 = 3;
        }
        char c = 5;
        int[] iArr = new int[5];
        int i12 = i10 - 1;
        boolean z2 = false;
        while (true) {
            int i13 = 4;
            char c2 = c;
            int i14 = 1;
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i15 = i11;
            int i16 = i7;
            while (i16 < i9) {
                int i17 = i7 & 1;
                if (pk0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!pk4.r(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (pk4Var.w(i12, i16, iArr)) {
                        if (pk4Var.a) {
                            z2 = pk4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                nk4 nk4Var4 = null;
                                while (true) {
                                    if (i19 >= size) {
                                        i4 = i13;
                                        i5 = 2;
                                        i6 = 0;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i19);
                                    i19++;
                                    i4 = i13;
                                    nk4 nk4Var5 = (nk4) obj;
                                    int i20 = size;
                                    if (nk4Var5.d >= 2) {
                                        if (nk4Var4 != null) {
                                            pk4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(nk4Var4.a - nk4Var5.a) - Math.abs(nk4Var4.b - nk4Var5.b))) / 2;
                                            break;
                                        }
                                        nk4Var4 = nk4Var5;
                                    }
                                    i13 = i4;
                                    size = i20;
                                }
                            } else {
                                i4 = i13;
                                i6 = 0;
                                i5 = 2;
                            }
                            if (i6 > iArr[i5]) {
                                i12 += (i6 - r8) - 2;
                                i16 = i9 - 1;
                            }
                        }
                        i7 = 0;
                        Arrays.fill(iArr, 0);
                        i10 = i5;
                    } else {
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[1] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = 1;
                        iArr[i4] = 0;
                    }
                    i7 = i15;
                } else {
                    i4 = i13;
                    i7++;
                    iArr[i7] = iArr[i7] + 1;
                }
                i16++;
                i13 = i4;
                i14 = 1;
            }
            if (pk4.r(iArr) && pk4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (pk4Var.a) {
                    z2 = pk4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw nr7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((nk4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, pk4.e);
        nk4[] nk4VarArr = new nk4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            nk4 nk4Var6 = (nk4) arrayList2.get(i22);
            float f6 = nk4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                nk4 nk4Var7 = (nk4) arrayList2.get(i24);
                double K = pk4.K(nk4Var6, nk4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    nk4 nk4Var8 = (nk4) arrayList2.get(i25);
                    if (nk4Var8.c <= 1.4f * f6) {
                        double K2 = pk4.K(nk4Var7, nk4Var8);
                        double K3 = pk4.K(nk4Var6, nk4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    nk4VarArr[0] = nk4Var6;
                                    nk4VarArr[1] = nk4Var7;
                                    nk4VarArr[2] = nk4Var8;
                                    d2 = abs;
                                }
                            }
                            d = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (K2 < K3) {
                                d = K2;
                                if (K < K3) {
                                    K2 = K3;
                                    K3 = K;
                                    abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = K3;
                                K3 = K2;
                            }
                            K2 = K;
                            abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw nr7.a();
        }
        float a = uj9.a(nk4VarArr[0], nk4VarArr[1]);
        float a2 = uj9.a(nk4VarArr[1], nk4VarArr[2]);
        float a3 = uj9.a(nk4VarArr[0], nk4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            nk4Var = nk4VarArr[0];
            nk4Var2 = nk4VarArr[1];
            nk4Var3 = nk4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            nk4Var = nk4VarArr[2];
            nk4Var2 = nk4VarArr[0];
            nk4Var3 = nk4VarArr[1];
        } else {
            nk4Var = nk4VarArr[1];
            nk4Var2 = nk4VarArr[0];
            nk4Var3 = nk4VarArr[2];
        }
        float f7 = nk4Var.a;
        float f8 = nk4Var.b;
        if (my6.B(nk4Var2.a, f7, nk4Var3.b - f8, (nk4Var2.b - f8) * (nk4Var3.a - f7)) < 0.0f) {
            nk4 nk4Var9 = nk4Var3;
            nk4Var3 = nk4Var2;
            nk4Var2 = nk4Var9;
        }
        nk4VarArr[0] = nk4Var2;
        nk4VarArr[1] = nk4Var;
        nk4VarArr[2] = nk4Var3;
        float H0 = rfdVar.H0(nk4Var, nk4Var3);
        float f9 = nk4Var.a;
        float f10 = nk4Var3.b;
        float f11 = nk4Var3.a;
        float H02 = rfdVar.H0(nk4Var, nk4Var2);
        float f12 = nk4Var2.b;
        float f13 = nk4Var2.a;
        float f14 = (H02 + H0) / 2.0f;
        if (f14 < 1.0f) {
            throw nr7.a();
        }
        float a4 = uj9.a(nk4Var, nk4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = uj9.a(nk4Var, nk4Var2) / f14;
        int i27 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i26) / 2;
        int i28 = i27 + 7;
        int i29 = i28 & 3;
        if (i29 == 0) {
            i28 = i27 + 8;
        } else if (i29 == 2) {
            i28 = i27 + 6;
        } else if (i29 == 3) {
            i28 = i27 + 5;
        }
        int i30 = i28;
        int[] iArr2 = xjc.e;
        if (i30 % 4 != 1) {
            throw dr4.a();
        }
        try {
            xjc c3 = xjc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) ig4.A(f15, f9, f17, f9);
                int A2 = (int) ig4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        sjVar = rfdVar.L0(f14, i32, A, A2);
                        break;
                    } catch (nr7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            sjVar = null;
            float f18 = i30 - 3.5f;
            if (sjVar != null) {
                f3 = sjVar.a;
                f4 = sjVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = nk4Var.a;
            float f21 = nk4Var.b;
            float f22 = nk4Var3.a;
            float f23 = nk4Var3.b;
            float f24 = nk4Var2.a;
            float f25 = nk4Var2.b;
            bc8 a6 = bc8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            sj sjVar2 = sjVar;
            float f26 = a6.e;
            float f27 = a6.i;
            float f28 = f26 * f27;
            float f29 = a6.f;
            float f30 = a6.h;
            float f31 = f28 - (f29 * f30);
            float f32 = a6.g;
            float f33 = f29 * f32;
            float f34 = a6.d;
            float f35 = f33 - (f34 * f27);
            float f36 = (f34 * f30) - (f26 * f32);
            float f37 = a6.c;
            float f38 = f37 * f30;
            float f39 = a6.b;
            float f40 = f38 - (f39 * f27);
            float f41 = a6.a;
            float f42 = (f27 * f41) - (f37 * f32);
            float f43 = (f32 * f39) - (f30 * f41);
            float f44 = (f39 * f29) - (f37 * f26);
            float f45 = (f37 * f34) - (f29 * f41);
            float f46 = (f41 * f26) - (f39 * f34);
            bc8 a7 = bc8.a(f20, f21, f22, f23, f3, f19, f24, f25);
            float f47 = a7.a;
            float f48 = a7.d;
            float f49 = a7.g;
            float f50 = (f49 * f44) + (f48 * f40) + (f47 * f31);
            float f51 = (f49 * f45) + (f48 * f42) + (f47 * f35);
            float f52 = (f49 * f46) + (f48 * f43) + (f47 * f36);
            float f53 = a7.b;
            float f54 = a7.e;
            float f55 = a7.h;
            float f56 = (f55 * f44) + (f54 * f40) + (f53 * f31);
            float f57 = (f55 * f45) + (f54 * f42) + (f53 * f35);
            float f58 = (f55 * f46) + (f54 * f43) + (f53 * f36);
            float f59 = a7.c;
            float f60 = a7.f;
            float f61 = a7.i;
            float f62 = (f44 * f61) + (f40 * f60) + (f31 * f59);
            float f63 = (f45 * f61) + (f42 * f60) + (f35 * f59);
            float f64 = (f61 * f46) + (f60 * f43) + (f59 * f36);
            if (i30 <= 0 || i30 <= 0) {
                throw nr7.a();
            }
            pk0 pk0Var3 = new pk0(i30, i30);
            int i33 = i30 << 1;
            nk4 nk4Var10 = nk4Var;
            float[] fArr = new float[i33];
            int i34 = 0;
            while (i34 < i30) {
                int i35 = i30;
                float f65 = i34 + 0.5f;
                int i36 = 0;
                while (i36 < i33) {
                    int i37 = i36;
                    fArr[i37] = (i37 / 2) + 0.5f;
                    fArr[i37 + 1] = f65;
                    i36 = i37 + 2;
                }
                int i38 = i33 - 1;
                nk4 nk4Var11 = nk4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    nk4 nk4Var12 = nk4Var3;
                    float i42 = wt2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    nk4Var3 = nk4Var12;
                }
                nk4 nk4Var13 = nk4Var3;
                int i43 = pk0Var2.b;
                float f68 = f63;
                int i44 = 0;
                boolean z3 = true;
                while (i44 < i38 && z3) {
                    int i45 = (int) fArr[i44];
                    int i46 = i44 + 1;
                    int i47 = i38;
                    int i48 = (int) fArr[i46];
                    int i49 = i44;
                    if (i45 < -1 || i45 > i9 || i48 < -1 || i48 > i43) {
                        throw nr7.a();
                    }
                    if (i45 == -1) {
                        fArr[i49] = 0.0f;
                    } else if (i45 == i9) {
                        fArr[i49] = i9 - 1;
                    } else {
                        z = false;
                        if (i48 != -1) {
                            fArr[i46] = 0.0f;
                        } else if (i48 == i43) {
                            fArr[i46] = i43 - 1;
                        } else {
                            z3 = z;
                            i44 = i49 + 2;
                            i38 = i47;
                        }
                        z3 = true;
                        i44 = i49 + 2;
                        i38 = i47;
                    }
                    z = true;
                    if (i48 != -1) {
                    }
                    z3 = true;
                    i44 = i49 + 2;
                    i38 = i47;
                }
                int i50 = i33 - 2;
                boolean z4 = true;
                while (i50 >= 0 && z4) {
                    int i51 = (int) fArr[i50];
                    int i52 = i50 + 1;
                    int i53 = i50;
                    int i54 = (int) fArr[i52];
                    if (i51 < -1 || i51 > i9 || i54 < -1 || i54 > i43) {
                        throw nr7.a();
                    }
                    if (i51 == -1) {
                        fArr[i53] = 0.0f;
                    } else if (i51 == i9) {
                        fArr[i53] = i9 - 1;
                    } else {
                        z4 = false;
                        if (i54 != -1) {
                            fArr[i52] = 0.0f;
                        } else if (i54 == i43) {
                            fArr[i52] = i43 - 1;
                        } else {
                            i50 = i53 - 2;
                        }
                        z4 = true;
                        i50 = i53 - 2;
                    }
                    z4 = true;
                    if (i54 != -1) {
                    }
                    z4 = true;
                    i50 = i53 - 2;
                }
                for (int i55 = 0; i55 < i33; i55 += 2) {
                    try {
                        if (pk0Var2.b((int) fArr[i55], (int) fArr[i55 + 1])) {
                            pk0Var3.c(i55 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw nr7.a();
                    }
                }
                i34++;
                i30 = i35;
                nk4Var2 = nk4Var11;
                f63 = f68;
                nk4Var3 = nk4Var13;
            }
            nk4 nk4Var14 = nk4Var2;
            nk4 nk4Var15 = nk4Var3;
            if (sjVar2 == null) {
                b = 3;
                uj9VarArr = new uj9[]{nk4Var14, nk4Var10, nk4Var15};
            } else {
                b = 3;
                uj9VarArr = new uj9[]{nk4Var14, nk4Var10, nk4Var15, sjVar2};
            }
            uj9[] uj9VarArr2 = uj9VarArr;
            pk4 pk4Var2 = new pk4(pk0Var3, b);
            try {
                ub3Var = uu2Var.F(pk4Var2);
            } catch (dr4 e2) {
                e = e2;
                ki2Var = null;
                try {
                    pk4Var2.E();
                    pk4Var2.c = null;
                    pk4Var2.d = null;
                    pk4Var2.a = true;
                    pk4Var2.D();
                    pk4Var2.C();
                    pk0Var = (pk0) pk4Var2.b;
                    i = 0;
                    while (i < pk0Var.a) {
                        int i56 = i + 1;
                        for (int i57 = i56; i57 < pk0Var.b; i57++) {
                            if (pk0Var.b(i, i57) != pk0Var.b(i57, i)) {
                                pk0Var.a(i57, i);
                                pk0Var.a(i, i57);
                            }
                        }
                        i = i56;
                    }
                    ub3 F = uu2Var.F(pk4Var2);
                    F.e = new qaf((byte) 24);
                    ub3Var = F;
                    i2 = ub3Var.f;
                    qafVar = ub3Var.e;
                    if (qafVar != null) {
                    }
                    no3Var = new no3(ub3Var.a, uj9VarArr2);
                    arrayList = ub3Var.b;
                    if (arrayList != null) {
                    }
                    str = ub3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        no3Var.E(tj9.d, Integer.valueOf(i3));
                        no3Var.E(tj9.e, Integer.valueOf(i2));
                    }
                    no3Var.E(tj9.c, ub3Var.d);
                    no3Var.E(tj9.f, "]Q" + ((int) ub3Var.h));
                    return no3Var;
                } catch (dr4 | ki2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ki2Var;
                }
            } catch (ki2 e3) {
                ki2Var = e3;
                e = null;
                pk4Var2.E();
                pk4Var2.c = null;
                pk4Var2.d = null;
                pk4Var2.a = true;
                pk4Var2.D();
                pk4Var2.C();
                pk0Var = (pk0) pk4Var2.b;
                i = 0;
                while (i < pk0Var.a) {
                }
                ub3 F2 = uu2Var.F(pk4Var2);
                F2.e = new qaf((byte) 24);
                ub3Var = F2;
                i2 = ub3Var.f;
                qafVar = ub3Var.e;
                if (qafVar != null) {
                }
                no3Var = new no3(ub3Var.a, uj9VarArr2);
                arrayList = ub3Var.b;
                if (arrayList != null) {
                }
                str = ub3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                no3Var.E(tj9.c, ub3Var.d);
                no3Var.E(tj9.f, "]Q" + ((int) ub3Var.h));
                return no3Var;
            }
            i2 = ub3Var.f;
            qafVar = ub3Var.e;
            if (qafVar != null) {
                qafVar.getClass();
                if (uj9VarArr2.length >= 3) {
                    uj9 uj9Var = uj9VarArr2[0];
                    uj9VarArr2[0] = uj9VarArr2[2];
                    uj9VarArr2[2] = uj9Var;
                }
            }
            no3Var = new no3(ub3Var.a, uj9VarArr2);
            arrayList = ub3Var.b;
            if (arrayList != null) {
                no3Var.E(tj9.a, arrayList);
            }
            str = ub3Var.c;
            if (str != null) {
                no3Var.E(tj9.b, str);
            }
            if (i2 >= 0 && (i3 = ub3Var.g) >= 0) {
                no3Var.E(tj9.d, Integer.valueOf(i3));
                no3Var.E(tj9.e, Integer.valueOf(i2));
            }
            no3Var.E(tj9.c, ub3Var.d);
            no3Var.E(tj9.f, "]Q" + ((int) ub3Var.h));
            return no3Var;
        } catch (IllegalArgumentException unused4) {
            throw dr4.a();
        }
    }

    public final synchronized void k() {
        ((SharedPreferences) this.b).edit().clear().commit();
    }

    @Override // vn9
    public final void m(jl0 jl0Var) {
        gm9 gm9Var = (gm9) this.b;
        if (jl0Var != null && (jl0Var.b instanceof TL_iv.pageBlockMap) && ol.I1(gm9Var)) {
            w22 w22Var = new w22(gm9Var.getParentActivity(), gm9Var, false, false, false, gm9Var.getResourceProvider());
            w22Var.d3 = new jqf((byte) 24);
            w22Var.Q0 = true;
            w22Var.B2.setVisibility(8);
            w22Var.v4 = new n98((Object) gm9Var, (Object) jl0Var, (Object) w22Var, (byte) 6);
            w22Var.v0();
            w22Var.show();
        }
    }

    @Override // ga4
    public final void m0(j4a j4aVar) {
        ((ga4) this.b).m0(j4aVar);
    }

    @Override // d4a
    public final void n(boolean z, float f) {
        int round;
        tsa tsaVar = (tsa) this.b;
        ssa ssaVar = tsaVar.r;
        if (ssaVar == null || tsaVar.n == null) {
            return;
        }
        if (ssaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), tsaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), tsaVar.r.c.length - 1, 0);
            int[] iArr = tsaVar.r.c;
            round = Math.round(ol.V1(Math.round(((float) (length - Math.floor(length))) * tsaVar.r.d) / tsaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((tsaVar.r.a() - tsaVar.r.b()) * f) + ssaVar.b());
        }
        int i = tsaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = tsaVar.f;
        if (i2 != round) {
            if (tsaVar.c(i2) != tsaVar.c(round)) {
                ol.X3(tsaVar.e);
            }
            tsaVar.f = round;
            tsaVar.e(round, true);
            pic picVar = tsaVar.n;
            if (picVar != null) {
                picVar.a(Integer.valueOf(tsaVar.f));
            }
        }
    }

    @Override // a1a
    public final void o(int i) {
        vja vjaVar = (vja) this.b;
        yja yjaVar = vjaVar.L;
        vjaVar.s = i;
        if (vjaVar.w != i) {
            vjaVar.d.clear();
        }
        int i2 = vjaVar.K;
        if (vjaVar.b() != 0 || vjaVar.e.e() || vjaVar.J) {
            yjaVar.o2.b(i2);
        } else {
            yjaVar.H1.e(false, true);
        }
        vjaVar.f();
        int i3 = yja.P2;
        yjaVar.y0(true);
    }

    @Override // rk9
    public final void o1(int i, int i2) {
        km9 km9Var;
        km9 km9Var2;
        switch (this.a) {
            case 6:
                rn9 rn9Var = ((hk9) this.b).P;
                if (rn9Var != null && (km9Var = rn9Var.a.R3) != null) {
                    km9Var.f(i, i2);
                    break;
                }
                break;
            default:
                qn9 qn9Var = ((uo9) this.b).O;
                if (qn9Var != null && (km9Var2 = qn9Var.a.R3) != null) {
                    km9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        vb1 vb1Var = (vb1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            vb1Var.resumeWith(new qj9(exception));
        } else if (task.isCanceled()) {
            vb1Var.m(null);
        } else {
            vb1Var.resumeWith(task.getResult());
        }
    }

    @Override // vn9
    public final void onContentChanged() {
        gm9 gm9Var = (gm9) this.b;
        if (gm9Var.z0 != null) {
            boolean p3 = gm9Var.Q.p3();
            gm9Var.M0 = p3;
            gm9Var.z0.h(p3);
            gm9Var.z0.invalidate();
        }
        bk3 bk3Var = gm9Var.z0;
        if (bk3Var != null) {
            bk3Var.setLocked(gm9Var.j0());
        }
        Runnable runnable = gm9Var.N0;
        ol.r(runnable);
        ol.e3(runnable, 1000L);
    }

    @Override // yx4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((mwb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // yx4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mwb mwbVar = (mwb) this.b;
        Scroller scroller = mwbVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        mwbVar.c.fling((int) mwbVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) mwbVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        mwbVar.z0.postInvalidate();
        return true;
    }

    @Override // yx4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mwb mwbVar = (mwb) this.b;
        Scroller scroller = mwbVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        mwbVar.Z1 = Utilities.i(mwbVar.Z1 + f, mwbVar.Y1, 0.0f);
        mwbVar.X0();
        mwbVar.z0.invalidate();
        return true;
    }

    @Override // yx4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ipd ipdVar = (ipd) this.b;
        ipdVar.h = (tfa) obj;
        ta1 ta1Var = ipdVar.g;
        if (ta1Var != null) {
            ta1Var.a();
        }
    }

    @Override // ll9
    public final void p(int i, int i2) {
        km9 km9Var;
        gr9 gr9Var = (gr9) this.b;
        fn9 fn9Var = gr9Var.F;
        if (fn9Var == null || gr9Var.a == null || (km9Var = fn9Var.a.R3) == null) {
            return;
        }
        km9Var.f(i, i2);
    }

    @Override // rk9
    public final void q() {
        switch (this.a) {
            case 6:
                hk9 hk9Var = (hk9) this.b;
                rn9 rn9Var = hk9Var.P;
                if (rn9Var != null) {
                    rn9Var.a.a4(hk9Var.a);
                    break;
                }
                break;
            default:
                uo9 uo9Var = (uo9) this.b;
                qn9 qn9Var = uo9Var.O;
                if (qn9Var != null) {
                    qn9Var.a.a4(uo9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // vmc
    public final int r(View view) {
        return zc9.y(view) - ((ViewGroup.MarginLayoutParams) ((ad9) view.getLayoutParams())).topMargin;
    }

    @Override // ll9
    public final void s(ml9 ml9Var, int i, int i2) {
        fn9 fn9Var;
        yrb textSelectionHelper;
        gr9 gr9Var = (gr9) this.b;
        if (gr9Var.H || i == i2 || (fn9Var = gr9Var.F) == null || (textSelectionHelper = fn9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == gr9Var) {
            return;
        }
        gr9Var.post(new f01((Object) this, (Object) ml9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // flc
    public final void t(boolean z, float[] fArr) {
        ((u3a) this.b).W.d(z, fArr);
    }

    @Override // vn9
    public final void v(wn9 wn9Var, View view) {
        gm9 gm9Var = (gm9) this.b;
        by5 K = by5.K(gm9Var, view);
        K.b0 = true;
        gm9Var.getParentActivity();
        gm9Var.getResourceProvider();
        gm9Var.y0 = ko9.b(K, gm9Var, wn9Var, false);
    }

    public final void y(xs9 xs9Var) {
        n3c n3cVar = (n3c) this.b;
        n3cVar.b = xs9Var;
        Iterator it = ((LinkedList) n3cVar.c).iterator();
        while (it.hasNext()) {
            ((ldd) it.next()).b();
        }
        ((LinkedList) n3cVar.c).clear();
    }

    @Override // ll9
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override // yx4
    public final void C() {
    }

    @Override // ll9
    public final void G() {
    }

    @Override // vn9
    public final void l() {
    }

    @Override // d4a
    public final void x() {
    }

    @Override // ll9
    public final void P(ml9 ml9Var) {
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
    }

    @Override // yx4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // vn9
    public final void u(int i) {
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }

    @Override // vn9
    public final void g(ml9 ml9Var, boolean z) {
    }

    public /* synthetic */ fw8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ fw8(zed zedVar, fi0 fi0Var) {
        this.a = (byte) 27;
        this.b = fi0Var;
    }

    public fw8() {
        this.a = (byte) 1;
        this.b = new uu2((byte) 21);
    }

    public /* synthetic */ fw8(byte b) {
        this.a = b;
    }
}
