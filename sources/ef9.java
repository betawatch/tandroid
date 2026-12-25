// default package

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ef9 implements n2d, uv9, yy9, ow9, tf4, u0d, vca, db5, p2b, zva, nxb, cga, oea, qn2, zld, atd, jtd {
    public final /* synthetic */ byte a;
    public Object b;

    public ef9(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            case 12:
                this.b = new HashSet();
                break;
            case 19:
                this.b = new ntf((byte) 18);
                break;
            case 22:
                this.b = new SparseArray();
                break;
            default:
                this.b = new wvd((byte) 25);
                break;
        }
    }

    @Override // yy9
    public final void A() {
        kx9 kx9Var = (kx9) this.b;
        kx9Var.M0 = kx9Var.O0;
        kx9Var.H0(false, false);
        kx9Var.K0(2, true);
    }

    @Override // n2d
    public final int C(View view) {
        return go9.y(view) - ((ViewGroup.MarginLayoutParams) ((ho9) view.getLayoutParams())).topMargin;
    }

    @Override // qn2
    public final boolean D() {
        return true;
    }

    @Override // uv9
    public final f5c D0() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null) {
                    return uy9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null) {
                    return ty9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // yy9
    public final void G(mn0 mn0Var) {
        kx9 kx9Var = (kx9) this.b;
        if (mn0Var != null && (mn0Var.b instanceof TL_iv.pageBlockMap) && cn.L1(kx9Var)) {
            y42 y42Var = new y42(kx9Var.getParentActivity(), kx9Var, false, false, false, kx9Var.getResourceProvider());
            y42Var.g3 = new h5g((byte) 25);
            y42Var.T0 = true;
            y42Var.E2.setVisibility(8);
            y42Var.y4 = new jk8((Object) kx9Var, (Object) mn0Var, (Object) y42Var, (byte) 6);
            y42Var.v0();
            y42Var.show();
        }
    }

    @Override // vca
    public final jv6 G0() {
        byte b = this.a;
        return null;
    }

    @Override // zld
    public final String[] I() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // zva
    public final void J() {
        ((StickersActivity) this.b).l0();
    }

    @Override // oea
    public final void K(am3 am3Var) {
        gjc gjcVar = ((cjc) this.b).z0;
        HashSet hashSet = gjc.v1;
        gjcVar.Y0(am3Var);
    }

    @Override // ow9
    public final boolean L(pw9 pw9Var) {
        return false;
    }

    @Override // n2d
    public final View L1(int i) {
        return ((go9) this.b).q(i);
    }

    @Override // u0d
    public final void M(boolean z, float[] fArr) {
        ((qfa) this.b).a0.d(z, fArr);
    }

    @Override // uv9
    public final void M0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null && charSequence != null && charSequence.length() > 0) {
                    uy9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null && charSequence != null && charSequence.length() > 0) {
                    ty9Var.a.D4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // p2b
    public final float N() {
        int h;
        switch (this.a) {
            case 17:
                h = zi0.h(((eib) this.b).f0);
                break;
            default:
                h = zi0.h(((x0c) this.b).f0);
                break;
        }
        return y50.d(9.66f, h, 0);
    }

    @Override // ow9
    public final boolean N1(boolean z) {
        return false;
    }

    @Override // jtd
    public final void O(Bundle bundle) {
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = xudVar.k;
            if (bundle2 == null) {
                xudVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            xudVar.l = tx2.f;
            xudVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // qn2
    public final void P() {
        ((guc) this.b).h.c(true);
    }

    @Override // atd
    public final boolean Q() {
        return true;
    }

    @Override // p2b
    public final int R() {
        switch (this.a) {
            case 17:
                return ((eib) this.b).g0;
            default:
                return ((x0c) this.b).g0;
        }
    }

    @Override // yy9
    public final void S(zy9 zy9Var, View view) {
        kx9 kx9Var = (kx9) this.b;
        d76 K = d76.K(kx9Var, view);
        K.h0 = true;
        kx9Var.getParentActivity();
        kx9Var.getResourceProvider();
        kx9Var.B0 = nz9.b(K, kx9Var, zy9Var, false);
    }

    @Override // yy9
    public final void T() {
        kx9 kx9Var = (kx9) this.b;
        kx9Var.H0(false, true);
        int i = kx9Var.M0;
        kx9Var.K0(i != 2 ? i : 0, true);
    }

    @Override // n2d
    public final int T0() {
        go9 go9Var = (go9) this.b;
        return go9Var.n - go9Var.B();
    }

    @Override // qn2
    public final void U() {
        ((guc) this.b).h.c(false);
    }

    @Override // n2d
    public final int U1(View view) {
        return go9.v(view) + ((ViewGroup.MarginLayoutParams) ((ho9) view.getLayoutParams())).bottomMargin;
    }

    @Override // uv9
    public final e5c V0() {
        switch (this.a) {
            case 5:
                return (kv9) this.b;
            default:
                return (xz9) this.b;
        }
    }

    @Override // yy9
    public final d76 W(View view) {
        return d76.K((kx9) this.b, view);
    }

    @Override // atd
    public final void X() {
        ctd ctdVar = (ctd) this.b;
        Iterator it = ((ku) ctdVar.f.values()).iterator();
        while (it.hasNext()) {
            ((vb5) it.next()).c();
        }
        ctdVar.o.J = Collections.EMPTY_SET;
    }

    @Override // ow9
    public final void X0(CharSequence charSequence) {
        hy9 hy9Var = ((i2a) this.b).I;
        if (hy9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        hy9Var.a.D4(charSequence.toString());
    }

    @Override // yy9
    public final void Y() {
        kx9 kx9Var = (kx9) this.b;
        kx9Var.M0();
        oo3 oo3Var = kx9Var.C0;
        if (oo3Var == null) {
            return;
        }
        oo3Var.setLocked(kx9Var.q0());
    }

    @Override // tf4
    public final void Z() {
        ((tf4) this.b).Z();
    }

    @Override // uv9
    public final mn0 Z0() {
        switch (this.a) {
            case 5:
                return ((kv9) this.b).a;
            default:
                return ((xz9) this.b).a;
        }
    }

    @Override // uv9, ow9
    public final void a(pw9 pw9Var) {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null) {
                    az9 az9Var = uy9Var.a;
                    az9Var.r4(pw9Var);
                    az9Var.s3.B(pw9Var, true);
                    break;
                }
                break;
            case 6:
            default:
                hy9 hy9Var = ((i2a) this.b).I;
                if (hy9Var != null) {
                    az9 az9Var2 = hy9Var.a;
                    az9Var2.r4(pw9Var);
                    az9Var2.s3.B(pw9Var, true);
                    break;
                }
                break;
            case 7:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null) {
                    az9 az9Var3 = ty9Var.a;
                    az9Var3.r4(pw9Var);
                    az9Var3.s3.B(pw9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // yy9
    public final void a0(xy9 xy9Var, View view) {
        kx9 kx9Var = (kx9) this.b;
        d76 K = d76.K(kx9Var, view);
        K.h0 = true;
        kx9Var.B0 = nz9.c(K, kx9Var, kx9Var.getParentActivity(), kx9Var.getResourceProvider(), xy9Var, false);
    }

    @Override // uv9
    public final boolean a1() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null && uy9Var.a.e5()) {
                    break;
                }
                break;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null && ty9Var.a.e5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // atd
    public final void b() {
        ctd ctdVar = (ctd) this.b;
        ReentrantLock reentrantLock = ctdVar.a;
        reentrantLock.lock();
        try {
            ctdVar.m = new usd(ctdVar, ctdVar.j, ctdVar.k, ctdVar.d, ctdVar.l, reentrantLock, ctdVar.c);
            ctdVar.m.X();
            ctdVar.b.signalAll();
        } finally {
            ctdVar.a.unlock();
        }
    }

    public final void b0(zp9 zp9Var) {
        for (int i = 0; i < zp9Var.d; i++) {
            ((HashSet) this.b).add(new dra(((Integer) zp9Var.get(i)).intValue()));
        }
    }

    @Override // atd
    public final fj0 c(fj0 fj0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: hx4 | jl2 -> 0x0651, TryCatch #2 {hx4 | jl2 -> 0x0651, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xg8 c0(la7 la7Var) {
        rq4 rq4Var;
        rq4 rq4Var2;
        rq4 rq4Var3;
        float f;
        float f2;
        gl glVar;
        float f3;
        float f4;
        float f5;
        byte b;
        xu9[] xu9VarArr;
        jl2 jl2Var;
        hx4 e;
        mm0 mm0Var;
        int i;
        cf3 cf3Var;
        int i2;
        jxe jxeVar;
        xg8 xg8Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        wvd wvdVar = (wvd) this.b;
        mm0 mm0Var2 = (mm0) la7Var.c;
        if (mm0Var2 == null) {
            mm0Var2 = ((ma7) la7Var.b).G();
            la7Var.c = mm0Var2;
        }
        ci3 ci3Var = new ci3(mm0Var2);
        int i7 = 0;
        tq4 tq4Var = new tq4(mm0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) tq4Var.c;
        int i8 = mm0Var2.b;
        int i9 = mm0Var2.a;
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
                if (mm0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!tq4.p(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (tq4Var.u(i12, i16, iArr)) {
                        if (tq4Var.a) {
                            z2 = tq4Var.v();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                rq4 rq4Var4 = null;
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
                                    rq4 rq4Var5 = (rq4) obj;
                                    int i20 = size;
                                    if (rq4Var5.d >= 2) {
                                        if (rq4Var4 != null) {
                                            tq4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(rq4Var4.a - rq4Var5.a) - Math.abs(rq4Var4.b - rq4Var5.b))) / 2;
                                            break;
                                        }
                                        rq4Var4 = rq4Var5;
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
            if (tq4.p(iArr) && tq4Var.u(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (tq4Var.a) {
                    z2 = tq4Var.v();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw e28.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((rq4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, tq4.e);
        rq4[] rq4VarArr = new rq4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            rq4 rq4Var6 = (rq4) arrayList2.get(i22);
            float f6 = rq4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                rq4 rq4Var7 = (rq4) arrayList2.get(i24);
                double H = tq4.H(rq4Var6, rq4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    rq4 rq4Var8 = (rq4) arrayList2.get(i25);
                    if (rq4Var8.c <= 1.4f * f6) {
                        double H2 = tq4.H(rq4Var7, rq4Var8);
                        double H3 = tq4.H(rq4Var6, rq4Var8);
                        if (H < H2) {
                            if (H2 <= H3) {
                                H3 = H2;
                                H2 = H3;
                            } else if (H >= H3) {
                                d = H3;
                                H3 = H;
                                abs = Math.abs(H2 - (d * 2.0d)) + Math.abs(H2 - (H3 * 2.0d));
                                if (abs >= d2) {
                                    rq4VarArr[0] = rq4Var6;
                                    rq4VarArr[1] = rq4Var7;
                                    rq4VarArr[2] = rq4Var8;
                                    d2 = abs;
                                }
                            }
                            d = H;
                            abs = Math.abs(H2 - (d * 2.0d)) + Math.abs(H2 - (H3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (H2 < H3) {
                                d = H2;
                                if (H < H3) {
                                    H2 = H3;
                                    H3 = H;
                                    abs = Math.abs(H2 - (d * 2.0d)) + Math.abs(H2 - (H3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = H3;
                                H3 = H2;
                            }
                            H2 = H;
                            abs = Math.abs(H2 - (d * 2.0d)) + Math.abs(H2 - (H3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw e28.a();
        }
        float a = xu9.a(rq4VarArr[0], rq4VarArr[1]);
        float a2 = xu9.a(rq4VarArr[1], rq4VarArr[2]);
        float a3 = xu9.a(rq4VarArr[0], rq4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            rq4Var = rq4VarArr[0];
            rq4Var2 = rq4VarArr[1];
            rq4Var3 = rq4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            rq4Var = rq4VarArr[2];
            rq4Var2 = rq4VarArr[0];
            rq4Var3 = rq4VarArr[1];
        } else {
            rq4Var = rq4VarArr[1];
            rq4Var2 = rq4VarArr[0];
            rq4Var3 = rq4VarArr[2];
        }
        float f7 = rq4Var.a;
        float f8 = rq4Var.b;
        if (hd9.d(rq4Var2.a, f7, rq4Var3.b - f8, (rq4Var2.b - f8) * (rq4Var3.a - f7)) < 0.0f) {
            rq4 rq4Var9 = rq4Var3;
            rq4Var3 = rq4Var2;
            rq4Var2 = rq4Var9;
        }
        rq4VarArr[0] = rq4Var2;
        rq4VarArr[1] = rq4Var;
        rq4VarArr[2] = rq4Var3;
        float G0 = ci3Var.G0(rq4Var, rq4Var3);
        float f9 = rq4Var.a;
        float f10 = rq4Var3.b;
        float f11 = rq4Var3.a;
        float G02 = ci3Var.G0(rq4Var, rq4Var2);
        float f12 = rq4Var2.b;
        float f13 = rq4Var2.a;
        float f14 = (G02 + G0) / 2.0f;
        if (f14 < 1.0f) {
            throw e28.a();
        }
        float a4 = xu9.a(rq4Var, rq4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = xu9.a(rq4Var, rq4Var2) / f14;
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
        int[] iArr2 = kyc.e;
        if (i30 % 4 != 1) {
            throw hx4.a();
        }
        try {
            kyc c3 = kyc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int z3 = (int) pl4.z(f15, f9, f17, f9);
                int z4 = (int) pl4.z(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        glVar = ci3Var.I0(f14, i32, z3, z4);
                        break;
                    } catch (e28 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            glVar = null;
            float f18 = i30 - 3.5f;
            if (glVar != null) {
                f3 = glVar.a;
                f4 = glVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = rq4Var.a;
            float f21 = rq4Var.b;
            float f22 = rq4Var3.a;
            float f23 = rq4Var3.b;
            float f24 = rq4Var2.a;
            float f25 = rq4Var2.b;
            xm8 a6 = xm8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            gl glVar2 = glVar;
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
            xm8 a7 = xm8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw e28.a();
            }
            mm0 mm0Var3 = new mm0(i30, i30);
            int i33 = i30 << 1;
            rq4 rq4Var10 = rq4Var;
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
                rq4 rq4Var11 = rq4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    rq4 rq4Var12 = rq4Var3;
                    float i42 = yw2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    rq4Var3 = rq4Var12;
                }
                rq4 rq4Var13 = rq4Var3;
                int i43 = mm0Var2.b;
                float f68 = f63;
                int i44 = 0;
                boolean z5 = true;
                while (i44 < i38 && z5) {
                    int i45 = (int) fArr[i44];
                    int i46 = i44 + 1;
                    int i47 = i38;
                    int i48 = (int) fArr[i46];
                    int i49 = i44;
                    if (i45 < -1 || i45 > i9 || i48 < -1 || i48 > i43) {
                        throw e28.a();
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
                            z5 = z;
                            i44 = i49 + 2;
                            i38 = i47;
                        }
                        z5 = true;
                        i44 = i49 + 2;
                        i38 = i47;
                    }
                    z = true;
                    if (i48 != -1) {
                    }
                    z5 = true;
                    i44 = i49 + 2;
                    i38 = i47;
                }
                int i50 = i33 - 2;
                boolean z6 = true;
                while (i50 >= 0 && z6) {
                    int i51 = (int) fArr[i50];
                    int i52 = i50 + 1;
                    int i53 = i50;
                    int i54 = (int) fArr[i52];
                    if (i51 < -1 || i51 > i9 || i54 < -1 || i54 > i43) {
                        throw e28.a();
                    }
                    if (i51 == -1) {
                        fArr[i53] = 0.0f;
                    } else if (i51 == i9) {
                        fArr[i53] = i9 - 1;
                    } else {
                        z6 = false;
                        if (i54 != -1) {
                            fArr[i52] = 0.0f;
                        } else if (i54 == i43) {
                            fArr[i52] = i43 - 1;
                        } else {
                            i50 = i53 - 2;
                        }
                        z6 = true;
                        i50 = i53 - 2;
                    }
                    z6 = true;
                    if (i54 != -1) {
                    }
                    z6 = true;
                    i50 = i53 - 2;
                }
                for (int i55 = 0; i55 < i33; i55 += 2) {
                    try {
                        if (mm0Var2.b((int) fArr[i55], (int) fArr[i55 + 1])) {
                            mm0Var3.c(i55 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw e28.a();
                    }
                }
                i34++;
                i30 = i35;
                rq4Var2 = rq4Var11;
                f63 = f68;
                rq4Var3 = rq4Var13;
            }
            rq4 rq4Var14 = rq4Var2;
            rq4 rq4Var15 = rq4Var3;
            if (glVar2 == null) {
                b = 3;
                xu9VarArr = new xu9[]{rq4Var14, rq4Var10, rq4Var15};
            } else {
                b = 3;
                xu9VarArr = new xu9[]{rq4Var14, rq4Var10, rq4Var15, glVar2};
            }
            xu9[] xu9VarArr2 = xu9VarArr;
            tq4 tq4Var2 = new tq4(mm0Var3, b);
            try {
                cf3Var = wvdVar.n(tq4Var2);
            } catch (hx4 e2) {
                e = e2;
                jl2Var = null;
                try {
                    tq4Var2.B();
                    tq4Var2.c = null;
                    tq4Var2.d = null;
                    tq4Var2.a = true;
                    tq4Var2.A();
                    tq4Var2.z();
                    mm0Var = (mm0) tq4Var2.b;
                    i = 0;
                    while (i < mm0Var.a) {
                        int i56 = i + 1;
                        for (int i57 = i56; i57 < mm0Var.b; i57++) {
                            if (mm0Var.b(i, i57) != mm0Var.b(i57, i)) {
                                mm0Var.a(i57, i);
                                mm0Var.a(i, i57);
                            }
                        }
                        i = i56;
                    }
                    cf3 n = wvdVar.n(tq4Var2);
                    n.e = new jxe();
                    cf3Var = n;
                    i2 = cf3Var.f;
                    jxeVar = cf3Var.e;
                    if (jxeVar != null) {
                    }
                    xg8Var = new xg8(cf3Var.a, xu9VarArr2);
                    arrayList = cf3Var.b;
                    if (arrayList != null) {
                    }
                    str = cf3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        xg8Var.W(wu9.d, Integer.valueOf(i3));
                        xg8Var.W(wu9.e, Integer.valueOf(i2));
                    }
                    xg8Var.W(wu9.c, cf3Var.d);
                    xg8Var.W(wu9.f, "]Q" + ((int) cf3Var.h));
                    return xg8Var;
                } catch (hx4 | jl2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw jl2Var;
                }
            } catch (jl2 e3) {
                jl2Var = e3;
                e = null;
                tq4Var2.B();
                tq4Var2.c = null;
                tq4Var2.d = null;
                tq4Var2.a = true;
                tq4Var2.A();
                tq4Var2.z();
                mm0Var = (mm0) tq4Var2.b;
                i = 0;
                while (i < mm0Var.a) {
                }
                cf3 n2 = wvdVar.n(tq4Var2);
                n2.e = new jxe();
                cf3Var = n2;
                i2 = cf3Var.f;
                jxeVar = cf3Var.e;
                if (jxeVar != null) {
                }
                xg8Var = new xg8(cf3Var.a, xu9VarArr2);
                arrayList = cf3Var.b;
                if (arrayList != null) {
                }
                str = cf3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                xg8Var.W(wu9.c, cf3Var.d);
                xg8Var.W(wu9.f, "]Q" + ((int) cf3Var.h));
                return xg8Var;
            }
            i2 = cf3Var.f;
            jxeVar = cf3Var.e;
            if (jxeVar != null) {
                jxeVar.getClass();
                if (xu9VarArr2.length >= 3) {
                    xu9 xu9Var = xu9VarArr2[0];
                    xu9VarArr2[0] = xu9VarArr2[2];
                    xu9VarArr2[2] = xu9Var;
                }
            }
            xg8Var = new xg8(cf3Var.a, xu9VarArr2);
            arrayList = cf3Var.b;
            if (arrayList != null) {
                xg8Var.W(wu9.a, arrayList);
            }
            str = cf3Var.c;
            if (str != null) {
                xg8Var.W(wu9.b, str);
            }
            if (i2 >= 0 && (i3 = cf3Var.g) >= 0) {
                xg8Var.W(wu9.d, Integer.valueOf(i3));
                xg8Var.W(wu9.e, Integer.valueOf(i2));
            }
            xg8Var.W(wu9.c, cf3Var.d);
            xg8Var.W(wu9.f, "]Q" + ((int) cf3Var.h));
            return xg8Var;
        } catch (IllegalArgumentException unused4) {
            throw hx4.a();
        }
    }

    @Override // uv9
    public final void c2() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null) {
                    uy9Var.a.f4();
                    break;
                }
                break;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null) {
                    ty9Var.a.f4();
                    break;
                }
                break;
        }
    }

    @Override // zld
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) l11.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // yy9
    public final boolean d(float f) {
        kx9 kx9Var = (kx9) this.b;
        FrameLayout frameLayout = kx9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        kx9Var.H0(z, true);
        return z;
    }

    @Override // cga
    public final int e0() {
        return 0;
    }

    @Override // jtd
    public final void f(tx2 tx2Var) {
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            xudVar.l = tx2Var;
            xudVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // qn2
    public final boolean f0(float f, float f2) {
        int M = cn.M(9.0f);
        RectF rectF = ((guc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // oea
    public final void finish() {
        Point point = cn.q;
        if (point.x > point.y) {
            ((cjc) this.b).z0.finishPreviewFragment();
        }
    }

    @Override // ow9
    public final boolean g() {
        i2a i2aVar = (i2a) this.b;
        hy9 hy9Var = i2aVar.I;
        if (hy9Var == null || i2aVar.a == null) {
            return false;
        }
        return hy9Var.a.e5();
    }

    @Override // n2d
    public final int g0() {
        return ((go9) this.b).F();
    }

    @Override // cga
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // qn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // zld
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) l11.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // vca
    public final boolean h1(int i) {
        switch (this.a) {
            case 13:
                if (i != ((gwa) this.b).r) {
                }
                break;
        }
        return true;
    }

    @Override // yy9
    public final void i(v2a v2aVar, String str) {
        kx9 kx9Var = (kx9) this.b;
        ehc ehcVar = kx9Var.D0;
        if (ehcVar == null) {
            ehcVar = new ehc(new zj9((Object) this, (byte) 6), kx9Var.getResourceProvider());
            kx9Var.D0 = ehcVar;
        }
        ehcVar.k(v2aVar, str);
    }

    @Override // qn2
    public final boolean i0(View view, float f, float f2) {
        return false;
    }

    @Override // jtd
    public final void j(int i) {
        tx2 tx2Var;
        xud xudVar = (xud) this.b;
        ReentrantLock reentrantLock = xudVar.o;
        reentrantLock.lock();
        try {
            if (xudVar.n || (tx2Var = xudVar.m) == null || !tx2Var.d()) {
                xudVar.n = false;
                xudVar.b.j(i);
                xudVar.m = null;
                xudVar.l = null;
            } else {
                xudVar.n = true;
                xudVar.e.onConnectionSuspended(i);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void j0(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // uv9
    public final void j1(int i, int i2) {
        ox9 ox9Var;
        ox9 ox9Var2;
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null && (ox9Var = uy9Var.a.U3) != null) {
                    ox9Var.f(i, i2);
                    break;
                }
                break;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null && (ox9Var2 = ty9Var.a.U3) != null) {
                    ox9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // yy9
    public final void k(int i) {
        ((kx9) this.b).y0(74, i);
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // vca
    public final void l(int i) {
        switch (this.a) {
            case 13:
                gwa gwaVar = (gwa) this.b;
                jwa jwaVar = gwaVar.O;
                gwaVar.s = i;
                if (gwaVar.w != i) {
                    gwaVar.d.clear();
                }
                int i2 = gwaVar.N;
                if (gwaVar.b() != 0 || gwaVar.e.e() || gwaVar.M) {
                    jwaVar.r2.b(i2);
                } else {
                    jwaVar.K1.e(false, true);
                }
                gwaVar.f();
                int i3 = jwa.S2;
                jwaVar.z0(true);
                break;
            default:
                tgd tgdVar = (tgd) this.b;
                if (!tgdVar.r && i == tgdVar.N) {
                    tgdVar.q0(tgdVar.R.getText().toString().trim());
                    break;
                }
                break;
        }
    }

    @Override // tf4
    public final llc m1(int i, int i2) {
        llc m1 = ((tf4) this.b).m1(i, i2);
        return i2 != 1 ? m1 : new n8a(m1);
    }

    @Override // cga
    public final void n(boolean z, float f) {
        y9c y9cVar = (y9c) this.b;
        y9cVar.q1 = f;
        y9cVar.x1();
    }

    @Override // db5
    public final long o() {
        return ((pu7) this.b).i0;
    }

    @Override // yy9
    public final void onContentChanged() {
        kx9 kx9Var = (kx9) this.b;
        if (kx9Var.C0 != null) {
            boolean r3 = kx9Var.T.r3();
            kx9Var.P0 = r3;
            kx9Var.C0.h(r3);
            kx9Var.C0.invalidate();
        }
        oo3 oo3Var = kx9Var.C0;
        if (oo3Var != null) {
            oo3Var.setLocked(kx9Var.q0());
        }
        Runnable runnable = kx9Var.Q0;
        cn.r(runnable);
        cn.h3(runnable, 1000L);
    }

    @Override // uv9
    public final void p() {
        switch (this.a) {
            case 5:
                kv9 kv9Var = (kv9) this.b;
                uy9 uy9Var = kv9Var.S;
                if (uy9Var != null) {
                    uy9Var.a.c4(kv9Var.a);
                    break;
                }
                break;
            default:
                xz9 xz9Var = (xz9) this.b;
                ty9 ty9Var = xz9Var.R;
                if (ty9Var != null) {
                    ty9Var.a.c4(xz9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // zva
    public final boolean p0() {
        ((StickersActivity) this.b).l0();
        return true;
    }

    @Override // oea
    public final void r(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            ((cjc) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override // p2b
    public final void s(boolean z) {
        switch (this.a) {
            case 17:
                eib eibVar = (eib) this.b;
                ep0 ep0Var = eibVar.c0;
                if (ep0Var != null) {
                    ep0Var.a(z, true);
                }
                dd5 dd5Var = eibVar.s;
                if (dd5Var != null) {
                    dd5Var.invalidate();
                    break;
                }
                break;
            default:
                x0c x0cVar = (x0c) this.b;
                ep0 ep0Var2 = x0cVar.c0;
                if (ep0Var2 != null) {
                    ep0Var2.a(z, true);
                }
                dd5 dd5Var2 = x0cVar.s;
                if (dd5Var2 != null) {
                    dd5Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // ow9
    public final void t(int i, int i2) {
        ox9 ox9Var;
        i2a i2aVar = (i2a) this.b;
        hy9 hy9Var = i2aVar.I;
        if (hy9Var == null || i2aVar.a == null || (ox9Var = hy9Var.a.U3) == null) {
            return;
        }
        ox9Var.f(i, i2);
    }

    @Override // vca
    public final jv6 t0() {
        byte b = this.a;
        return null;
    }

    @Override // u0d
    public final boolean u() {
        return ((qfa) this.b).a0.i != null;
    }

    @Override // ow9
    public final boolean u0(pw9 pw9Var) {
        return false;
    }

    @Override // ow9
    public final void u1(Editable editable) {
        i2a i2aVar = (i2a) this.b;
        mn0 mn0Var = i2aVar.a;
        if (mn0Var != null) {
            mn0Var.s = true;
            mn0Var.r = i2aVar.r.u2;
        }
        i2aVar.w();
        hy9 hy9Var = i2aVar.I;
        if (hy9Var == null || i2aVar.a == null) {
            return;
        }
        hy9Var.a();
    }

    @Override // qn2
    public final void v(float f, float f2) {
        Runnable runnable = ((guc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ow9
    public final void x(pw9 pw9Var, int i, int i2) {
        hy9 hy9Var;
        f5c textSelectionHelper;
        i2a i2aVar = (i2a) this.b;
        if (i2aVar.K || i == i2 || (hy9Var = i2aVar.I) == null || (textSelectionHelper = hy9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == i2aVar) {
            return;
        }
        i2aVar.post(new e21((Object) this, (Object) pw9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // qn2
    public final boolean x0() {
        return false;
    }

    @Override // yy9
    public final void y() {
        kx9 kx9Var = (kx9) this.b;
        ny9 ny9Var = kx9Var.T.y3;
        kx9Var.K0((ny9Var != null && ny9Var.w() && kx9Var.T.N4()) ? 1 : 0, true);
        kx9Var.L0();
        kx9Var.J0();
    }

    @Override // uv9
    public final void y1() {
        switch (this.a) {
            case 5:
                uy9 uy9Var = ((kv9) this.b).S;
                if (uy9Var != null) {
                    az9 az9Var = uy9Var.a;
                    ox9 ox9Var = az9Var.U3;
                    if (ox9Var != null) {
                        ox9Var.g();
                    }
                    az9Var.s3.onContentChanged();
                    break;
                }
                break;
            default:
                ty9 ty9Var = ((xz9) this.b).R;
                if (ty9Var != null) {
                    az9 az9Var2 = ty9Var.a;
                    ox9 ox9Var2 = az9Var2.U3;
                    if (ox9Var2 != null) {
                        ox9Var2.g();
                    }
                    az9Var2.s3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // db5
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        pu7 pu7Var = (pu7) this.b;
        if (!(pu7Var.t != null)) {
            pu7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = pu7Var.getIntrinsicWidth();
        float intrinsicHeight = pu7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((pu7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // tf4
    public final void z1(iga igaVar) {
        ((tf4) this.b).z1(igaVar);
    }

    @Override // yy9
    public final void F() {
    }

    @Override // ow9
    public final void v0() {
    }

    @Override // cga
    public final void w() {
    }

    private final void d0(ArrayList arrayList) {
    }

    private final void h0(ArrayList arrayList) {
    }

    @Override // atd
    public final void E(int i) {
    }

    @Override // ow9
    public final void E1(pw9 pw9Var) {
    }

    @Override // yy9
    public final void H(int i) {
    }

    @Override // atd
    public final void e(Bundle bundle) {
    }

    @Override // yy9
    public final void B(pw9 pw9Var, boolean z) {
    }

    @Override // qn2
    public final void m(float f, float f2) {
    }

    public /* synthetic */ ef9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ef9(View view) {
        this.a = (byte) 16;
        if (Build.VERSION.SDK_INT >= 30) {
            n6b n6bVar = new n6b(view, (byte) 20);
            n6bVar.c = view;
            this.b = n6bVar;
            return;
        }
        this.b = new dv8(view, (byte) 20);
    }

    @Override // atd
    public final void V(tx2 tx2Var, bq bqVar, boolean z) {
    }

    @Override // qn2
    public final void h(View view, float f, float f2) {
    }

    @Override // qn2
    public final void q(View view, float f, float f2) {
    }

    @Override // qn2
    public final void r0(View view, float f, float f2) {
    }
}
