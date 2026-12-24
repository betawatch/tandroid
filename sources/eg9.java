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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class eg9 implements y3d, uw9, zz9, ox9, vf4, g2d, vda, fb5, p3b, zwa, syb, cha, ofa, sn2, hnd, jud, sud {
    public final /* synthetic */ byte a;
    public Object b;

    public eg9(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                break;
            case 12:
                this.b = new HashSet();
                break;
            case 19:
                this.b = new wuf((byte) 18);
                break;
            case 22:
                this.b = new SparseArray();
                break;
            default:
                this.b = new fxd((byte) 25);
                break;
        }
    }

    @Override // zz9
    public final void A() {
        ly9 ly9Var = (ly9) this.b;
        ly9Var.M0 = ly9Var.O0;
        ly9Var.H0(false, false);
        ly9Var.K0(2, true);
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
        ((vf4) this.b).A1(ihaVar);
    }

    @Override // y3d
    public final int C(View view) {
        return gp9.y(view) - ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).topMargin;
    }

    @Override // sn2
    public final boolean D() {
        return true;
    }

    @Override // uw9
    public final m6c E0() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null) {
                    return vz9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null) {
                    return uz9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // zz9
    public final void G(nn0 nn0Var) {
        ly9 ly9Var = (ly9) this.b;
        if (nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockMap) && cn.L1(ly9Var)) {
            a52 a52Var = new a52(ly9Var.getParentActivity(), ly9Var, false, false, false, ly9Var.getResourceProvider());
            a52Var.g3 = new q6g((byte) 25);
            a52Var.T0 = true;
            a52Var.E2.setVisibility(8);
            a52Var.y4 = new kl8((Object) ly9Var, (Object) nn0Var, (Object) a52Var, (byte) 6);
            a52Var.u0();
            a52Var.show();
        }
    }

    @Override // vda
    public final mv6 H0() {
        byte b = this.a;
        return null;
    }

    @Override // hnd
    public final String[] I() {
        return ((WebViewProviderFactoryBoundaryInterface) this.b).getSupportedFeatures();
    }

    @Override // zwa
    public final void J() {
        ((StickersActivity) this.b).l0();
    }

    @Override // ofa
    public final void K(cm3 cm3Var) {
        qkc qkcVar = ((mkc) this.b).z0;
        HashSet hashSet = qkc.v1;
        qkcVar.Y0(cm3Var);
    }

    @Override // ox9
    public final boolean L(px9 px9Var) {
        return false;
    }

    @Override // y3d
    public final View L1(int i) {
        return ((gp9) this.b).q(i);
    }

    @Override // g2d
    public final void M(boolean z, float[] fArr) {
        ((pga) this.b).a0.d(z, fArr);
    }

    @Override // p3b
    public final float N() {
        int h;
        switch (this.a) {
            case 17:
                h = zi0.h(((djb) this.b).f0);
                break;
            default:
                h = zi0.h(((d2c) this.b).f0);
                break;
        }
        return y50.d(9.66f, h, 0);
    }

    @Override // uw9
    public final void N0(CharSequence charSequence) {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null && charSequence != null && charSequence.length() > 0) {
                    vz9Var.a.C4(charSequence.toString());
                    break;
                }
                break;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null && charSequence != null && charSequence.length() > 0) {
                    uz9Var.a.C4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // ox9
    public final boolean N1(boolean z) {
        return false;
    }

    @Override // sud
    public final void O(Bundle bundle) {
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            Bundle bundle2 = gwdVar.k;
            if (bundle2 == null) {
                gwdVar.k = bundle;
            } else if (bundle != null) {
                bundle2.putAll(bundle);
            }
            gwdVar.l = vx2.f;
            gwdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // sn2
    public final void P() {
        ((pvc) this.b).h.c(true);
    }

    @Override // jud
    public final boolean Q() {
        return true;
    }

    @Override // p3b
    public final int R() {
        switch (this.a) {
            case 17:
                return ((djb) this.b).g0;
            default:
                return ((d2c) this.b).g0;
        }
    }

    @Override // zz9
    public final void S(a0a a0aVar, View view) {
        ly9 ly9Var = (ly9) this.b;
        g76 K = g76.K(ly9Var, view);
        K.h0 = true;
        ly9Var.getParentActivity();
        ly9Var.getResourceProvider();
        ly9Var.B0 = o0a.b(K, ly9Var, a0aVar, false);
    }

    @Override // zz9
    public final void T() {
        ly9 ly9Var = (ly9) this.b;
        ly9Var.H0(false, true);
        int i = ly9Var.M0;
        ly9Var.K0(i != 2 ? i : 0, true);
    }

    @Override // sn2
    public final void U() {
        ((pvc) this.b).h.c(false);
    }

    @Override // y3d
    public final int U0() {
        gp9 gp9Var = (gp9) this.b;
        return gp9Var.n - gp9Var.B();
    }

    @Override // y3d
    public final int U1(View view) {
        return gp9.v(view) + ((ViewGroup.MarginLayoutParams) ((hp9) view.getLayoutParams())).bottomMargin;
    }

    @Override // zz9
    public final g76 W(View view) {
        return g76.K((ly9) this.b, view);
    }

    @Override // uw9
    public final l6c W0() {
        switch (this.a) {
            case 5:
                return (lw9) this.b;
            default:
                return (y0a) this.b;
        }
    }

    @Override // jud
    public final void X() {
        lud ludVar = (lud) this.b;
        Iterator it = ((ku) ludVar.f.values()).iterator();
        while (it.hasNext()) {
            ((yb5) it.next()).c();
        }
        ludVar.o.J = Collections.EMPTY_SET;
    }

    @Override // zz9
    public final void Y() {
        ly9 ly9Var = (ly9) this.b;
        ly9Var.M0();
        qo3 qo3Var = ly9Var.C0;
        if (qo3Var == null) {
            return;
        }
        qo3Var.setLocked(ly9Var.q0());
    }

    @Override // ox9
    public final void Y0(CharSequence charSequence) {
        jz9 jz9Var = ((j3a) this.b).I;
        if (jz9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        jz9Var.a.C4(charSequence.toString());
    }

    @Override // zz9
    public final void Z(yz9 yz9Var, View view) {
        ly9 ly9Var = (ly9) this.b;
        g76 K = g76.K(ly9Var, view);
        K.h0 = true;
        ly9Var.B0 = o0a.c(K, ly9Var, ly9Var.getParentActivity(), ly9Var.getResourceProvider(), yz9Var, false);
    }

    @Override // uw9, ox9
    public final void a(px9 px9Var) {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null) {
                    b0a b0aVar = vz9Var.a;
                    b0aVar.q4(px9Var);
                    b0aVar.s3.B(px9Var, true);
                    break;
                }
                break;
            case 6:
            default:
                jz9 jz9Var = ((j3a) this.b).I;
                if (jz9Var != null) {
                    b0a b0aVar2 = jz9Var.a;
                    b0aVar2.q4(px9Var);
                    b0aVar2.s3.B(px9Var, true);
                    break;
                }
                break;
            case 7:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null) {
                    b0a b0aVar3 = uz9Var.a;
                    b0aVar3.q4(px9Var);
                    b0aVar3.s3.B(px9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // vf4
    public final void a0() {
        ((vf4) this.b).a0();
    }

    @Override // uw9
    public final nn0 a1() {
        switch (this.a) {
            case 5:
                return ((lw9) this.b).a;
            default:
                return ((y0a) this.b).a;
        }
    }

    @Override // jud
    public final void b() {
        lud ludVar = (lud) this.b;
        ReentrantLock reentrantLock = ludVar.a;
        reentrantLock.lock();
        try {
            ludVar.m = new dud(ludVar, ludVar.j, ludVar.k, ludVar.d, ludVar.l, reentrantLock, ludVar.c);
            ludVar.m.X();
            ludVar.b.signalAll();
        } finally {
            ludVar.a.unlock();
        }
    }

    public final void b0(zq9 zq9Var) {
        for (int i = 0; i < zq9Var.d; i++) {
            ((HashSet) this.b).add(new dsa(((Integer) zq9Var.get(i)).intValue()));
        }
    }

    @Override // uw9
    public final boolean b1() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null && vz9Var.a.d5()) {
                    break;
                }
                break;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null && uz9Var.a.d5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // jud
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
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: jx4 | ll2 -> 0x0651, TryCatch #3 {jx4 | ll2 -> 0x0651, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xh8 c0(ab7 ab7Var) {
        tq4 tq4Var;
        tq4 tq4Var2;
        tq4 tq4Var3;
        float f;
        float f2;
        gl glVar;
        float f3;
        float f4;
        float f5;
        byte b;
        xv9[] xv9VarArr;
        ll2 ll2Var;
        jx4 e;
        mm0 mm0Var;
        int i;
        ef3 ef3Var;
        int i2;
        sye syeVar;
        xh8 xh8Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        fxd fxdVar = (fxd) this.b;
        mm0 mm0Var2 = (mm0) ab7Var.c;
        if (mm0Var2 == null) {
            mm0Var2 = ((bb7) ab7Var.b).G();
            ab7Var.c = mm0Var2;
        }
        ei3 ei3Var = new ei3(mm0Var2);
        int i7 = 0;
        vq4 vq4Var = new vq4(mm0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) vq4Var.c;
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
                    if (!vq4.p(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (vq4Var.u(i12, i16, iArr)) {
                        if (vq4Var.a) {
                            z2 = vq4Var.v();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                tq4 tq4Var4 = null;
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
                                    tq4 tq4Var5 = (tq4) obj;
                                    int i20 = size;
                                    if (tq4Var5.d >= 2) {
                                        if (tq4Var4 != null) {
                                            vq4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(tq4Var4.a - tq4Var5.a) - Math.abs(tq4Var4.b - tq4Var5.b))) / 2;
                                            break;
                                        }
                                        tq4Var4 = tq4Var5;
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
            if (vq4.p(iArr) && vq4Var.u(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (vq4Var.a) {
                    z2 = vq4Var.v();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw r28.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((tq4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, vq4.e);
        tq4[] tq4VarArr = new tq4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            tq4 tq4Var6 = (tq4) arrayList2.get(i22);
            float f6 = tq4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                tq4 tq4Var7 = (tq4) arrayList2.get(i24);
                double H = vq4.H(tq4Var6, tq4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    tq4 tq4Var8 = (tq4) arrayList2.get(i25);
                    if (tq4Var8.c <= 1.4f * f6) {
                        double H2 = vq4.H(tq4Var7, tq4Var8);
                        double H3 = vq4.H(tq4Var6, tq4Var8);
                        if (H < H2) {
                            if (H2 <= H3) {
                                H3 = H2;
                                H2 = H3;
                            } else if (H >= H3) {
                                d = H3;
                                H3 = H;
                                abs = Math.abs(H2 - (d * 2.0d)) + Math.abs(H2 - (H3 * 2.0d));
                                if (abs >= d2) {
                                    tq4VarArr[0] = tq4Var6;
                                    tq4VarArr[1] = tq4Var7;
                                    tq4VarArr[2] = tq4Var8;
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
            throw r28.a();
        }
        float a = xv9.a(tq4VarArr[0], tq4VarArr[1]);
        float a2 = xv9.a(tq4VarArr[1], tq4VarArr[2]);
        float a3 = xv9.a(tq4VarArr[0], tq4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            tq4Var = tq4VarArr[0];
            tq4Var2 = tq4VarArr[1];
            tq4Var3 = tq4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            tq4Var = tq4VarArr[2];
            tq4Var2 = tq4VarArr[0];
            tq4Var3 = tq4VarArr[1];
        } else {
            tq4Var = tq4VarArr[1];
            tq4Var2 = tq4VarArr[0];
            tq4Var3 = tq4VarArr[2];
        }
        float f7 = tq4Var.a;
        float f8 = tq4Var.b;
        if (dg9.d(tq4Var2.a, f7, tq4Var3.b - f8, (tq4Var2.b - f8) * (tq4Var3.a - f7)) < 0.0f) {
            tq4 tq4Var9 = tq4Var3;
            tq4Var3 = tq4Var2;
            tq4Var2 = tq4Var9;
        }
        tq4VarArr[0] = tq4Var2;
        tq4VarArr[1] = tq4Var;
        tq4VarArr[2] = tq4Var3;
        float G0 = ei3Var.G0(tq4Var, tq4Var3);
        float f9 = tq4Var.a;
        float f10 = tq4Var3.b;
        float f11 = tq4Var3.a;
        float G02 = ei3Var.G0(tq4Var, tq4Var2);
        float f12 = tq4Var2.b;
        float f13 = tq4Var2.a;
        float f14 = (G02 + G0) / 2.0f;
        if (f14 < 1.0f) {
            throw r28.a();
        }
        float a4 = xv9.a(tq4Var, tq4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = xv9.a(tq4Var, tq4Var2) / f14;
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
        int[] iArr2 = vzc.e;
        if (i30 % 4 != 1) {
            throw jx4.a();
        }
        try {
            vzc c3 = vzc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int z3 = (int) rl4.z(f15, f9, f17, f9);
                int z4 = (int) rl4.z(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        glVar = ei3Var.I0(f14, i32, z3, z4);
                        break;
                    } catch (r28 unused) {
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
            float f20 = tq4Var.a;
            float f21 = tq4Var.b;
            float f22 = tq4Var3.a;
            float f23 = tq4Var3.b;
            float f24 = tq4Var2.a;
            float f25 = tq4Var2.b;
            xn8 a6 = xn8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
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
            xn8 a7 = xn8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw r28.a();
            }
            mm0 mm0Var3 = new mm0(i30, i30);
            int i33 = i30 << 1;
            tq4 tq4Var10 = tq4Var;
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
                tq4 tq4Var11 = tq4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    tq4 tq4Var12 = tq4Var3;
                    float i42 = ax2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    tq4Var3 = tq4Var12;
                }
                tq4 tq4Var13 = tq4Var3;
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
                        throw r28.a();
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
                        throw r28.a();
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
                        throw r28.a();
                    }
                }
                i34++;
                i30 = i35;
                tq4Var2 = tq4Var11;
                f63 = f68;
                tq4Var3 = tq4Var13;
            }
            tq4 tq4Var14 = tq4Var2;
            tq4 tq4Var15 = tq4Var3;
            if (glVar2 == null) {
                b = 3;
                xv9VarArr = new xv9[]{tq4Var14, tq4Var10, tq4Var15};
            } else {
                b = 3;
                xv9VarArr = new xv9[]{tq4Var14, tq4Var10, tq4Var15, glVar2};
            }
            xv9[] xv9VarArr2 = xv9VarArr;
            vq4 vq4Var2 = new vq4(mm0Var3, b);
            try {
                ef3Var = fxdVar.n(vq4Var2);
            } catch (jx4 e2) {
                e = e2;
                ll2Var = null;
                try {
                    vq4Var2.B();
                    vq4Var2.c = null;
                    vq4Var2.d = null;
                    vq4Var2.a = true;
                    vq4Var2.A();
                    vq4Var2.z();
                    mm0Var = (mm0) vq4Var2.b;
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
                    ef3 n = fxdVar.n(vq4Var2);
                    n.e = new sye();
                    ef3Var = n;
                    i2 = ef3Var.f;
                    syeVar = ef3Var.e;
                    if (syeVar != null) {
                    }
                    xh8Var = new xh8(ef3Var.a, xv9VarArr2);
                    arrayList = ef3Var.b;
                    if (arrayList != null) {
                    }
                    str = ef3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        xh8Var.W(wv9.d, Integer.valueOf(i3));
                        xh8Var.W(wv9.e, Integer.valueOf(i2));
                    }
                    xh8Var.W(wv9.c, ef3Var.d);
                    xh8Var.W(wv9.f, "]Q" + ((int) ef3Var.h));
                    return xh8Var;
                } catch (jx4 | ll2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ll2Var;
                }
            } catch (ll2 e3) {
                ll2Var = e3;
                e = null;
                vq4Var2.B();
                vq4Var2.c = null;
                vq4Var2.d = null;
                vq4Var2.a = true;
                vq4Var2.A();
                vq4Var2.z();
                mm0Var = (mm0) vq4Var2.b;
                i = 0;
                while (i < mm0Var.a) {
                }
                ef3 n2 = fxdVar.n(vq4Var2);
                n2.e = new sye();
                ef3Var = n2;
                i2 = ef3Var.f;
                syeVar = ef3Var.e;
                if (syeVar != null) {
                }
                xh8Var = new xh8(ef3Var.a, xv9VarArr2);
                arrayList = ef3Var.b;
                if (arrayList != null) {
                }
                str = ef3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                xh8Var.W(wv9.c, ef3Var.d);
                xh8Var.W(wv9.f, "]Q" + ((int) ef3Var.h));
                return xh8Var;
            }
            i2 = ef3Var.f;
            syeVar = ef3Var.e;
            if (syeVar != null) {
                syeVar.getClass();
                if (xv9VarArr2.length >= 3) {
                    xv9 xv9Var = xv9VarArr2[0];
                    xv9VarArr2[0] = xv9VarArr2[2];
                    xv9VarArr2[2] = xv9Var;
                }
            }
            xh8Var = new xh8(ef3Var.a, xv9VarArr2);
            arrayList = ef3Var.b;
            if (arrayList != null) {
                xh8Var.W(wv9.a, arrayList);
            }
            str = ef3Var.c;
            if (str != null) {
                xh8Var.W(wv9.b, str);
            }
            if (i2 >= 0 && (i3 = ef3Var.g) >= 0) {
                xh8Var.W(wv9.d, Integer.valueOf(i3));
                xh8Var.W(wv9.e, Integer.valueOf(i2));
            }
            xh8Var.W(wv9.c, ef3Var.d);
            xh8Var.W(wv9.f, "]Q" + ((int) ef3Var.h));
            return xh8Var;
        } catch (IllegalArgumentException unused4) {
            throw jx4.a();
        }
    }

    @Override // uw9
    public final void c2() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null) {
                    vz9Var.a.e4();
                    break;
                }
                break;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null) {
                    uz9Var.a.e4();
                    break;
                }
                break;
        }
    }

    @Override // hnd
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) m11.a(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).createWebView(webView));
    }

    @Override // zz9
    public final boolean d(float f) {
        ly9 ly9Var = (ly9) this.b;
        FrameLayout frameLayout = ly9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        ly9Var.H0(z, true);
        return z;
    }

    @Override // sn2
    public final boolean e0(float f, float f2) {
        int M = cn.M(9.0f);
        RectF rectF = ((pvc) this.b).g;
        float f3 = -M;
        rectF.inset(f3, f3);
        boolean contains = rectF.contains(f, f2);
        float f4 = M;
        rectF.inset(f4, f4);
        return contains;
    }

    @Override // sud
    public final void f(vx2 vx2Var) {
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            gwdVar.l = vx2Var;
            gwdVar.j();
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // cha
    public final int f0() {
        return 0;
    }

    @Override // ofa
    public final void finish() {
        Point point = cn.q;
        if (point.x > point.y) {
            ((mkc) this.b).z0.finishPreviewFragment();
        }
    }

    @Override // ox9
    public final boolean g() {
        j3a j3aVar = (j3a) this.b;
        jz9 jz9Var = j3aVar.I;
        if (jz9Var == null || j3aVar.a == null) {
            return false;
        }
        return jz9Var.a.d5();
    }

    @Override // cha
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // sn2
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // hnd
    public final StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) m11.a(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.b).getStatics());
    }

    @Override // y3d
    public final int h0() {
        return ((gp9) this.b).F();
    }

    @Override // zz9
    public final void i(w3a w3aVar, String str) {
        ly9 ly9Var = (ly9) this.b;
        oic oicVar = ly9Var.D0;
        if (oicVar == null) {
            oicVar = new oic(new jk9((Object) this, (byte) 7), ly9Var.getResourceProvider());
            ly9Var.D0 = oicVar;
        }
        oicVar.k(w3aVar, str);
    }

    @Override // sn2
    public final boolean i0(View view, float f, float f2) {
        return false;
    }

    @Override // vda
    public final boolean i1(int i) {
        switch (this.a) {
            case 13:
                if (i != ((gxa) this.b).r) {
                }
                break;
        }
        return true;
    }

    @Override // sud
    public final void j(int i) {
        vx2 vx2Var;
        gwd gwdVar = (gwd) this.b;
        ReentrantLock reentrantLock = gwdVar.o;
        reentrantLock.lock();
        try {
            if (gwdVar.n || (vx2Var = gwdVar.m) == null || !vx2Var.d()) {
                gwdVar.n = false;
                gwdVar.b.j(i);
                gwdVar.m = null;
                gwdVar.l = null;
            } else {
                gwdVar.n = true;
                gwdVar.e.onConnectionSuspended(i);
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

    @Override // zz9
    public final void k(int i) {
        ((ly9) this.b).y0(74, i);
    }

    @Override // uw9
    public final void k1(int i, int i2) {
        py9 py9Var;
        py9 py9Var2;
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null && (py9Var = vz9Var.a.U3) != null) {
                    py9Var.f(i, i2);
                    break;
                }
                break;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null && (py9Var2 = uz9Var.a.U3) != null) {
                    py9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // vda
    public final void l(int i) {
        switch (this.a) {
            case 13:
                gxa gxaVar = (gxa) this.b;
                jxa jxaVar = gxaVar.O;
                gxaVar.s = i;
                if (gxaVar.w != i) {
                    gxaVar.d.clear();
                }
                int i2 = gxaVar.N;
                if (gxaVar.b() != 0 || gxaVar.e.e() || gxaVar.M) {
                    jxaVar.r2.b(i2);
                } else {
                    jxaVar.K1.e(false, true);
                }
                gxaVar.f();
                int i3 = jxa.S2;
                jxaVar.z0(true);
                break;
            default:
                cid cidVar = (cid) this.b;
                if (!cidVar.r && i == cidVar.N) {
                    cidVar.q0(cidVar.R.getText().toString().trim());
                    break;
                }
                break;
        }
    }

    @Override // vda
    public final void l1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // cha
    public final void n(boolean z, float f) {
        hbc hbcVar = (hbc) this.b;
        hbcVar.q1 = f;
        hbcVar.x1();
    }

    @Override // vf4
    public final vmc n1(int i, int i2) {
        vmc n1 = ((vf4) this.b).n1(i, i2);
        return i2 != 1 ? n1 : new n9a(n1);
    }

    @Override // fb5
    public final long o() {
        return ((dv7) this.b).i0;
    }

    @Override // zz9
    public final void onContentChanged() {
        ly9 ly9Var = (ly9) this.b;
        if (ly9Var.C0 != null) {
            boolean q3 = ly9Var.T.q3();
            ly9Var.P0 = q3;
            ly9Var.C0.h(q3);
            ly9Var.C0.invalidate();
        }
        qo3 qo3Var = ly9Var.C0;
        if (qo3Var != null) {
            qo3Var.setLocked(ly9Var.q0());
        }
        Runnable runnable = ly9Var.Q0;
        cn.r(runnable);
        cn.h3(runnable, 1000L);
    }

    @Override // uw9
    public final void p() {
        switch (this.a) {
            case 5:
                lw9 lw9Var = (lw9) this.b;
                vz9 vz9Var = lw9Var.S;
                if (vz9Var != null) {
                    vz9Var.a.b4(lw9Var.a);
                    break;
                }
                break;
            default:
                y0a y0aVar = (y0a) this.b;
                uz9 uz9Var = y0aVar.R;
                if (uz9Var != null) {
                    uz9Var.a.b4(y0aVar.a);
                    break;
                }
                break;
        }
    }

    @Override // zwa
    public final boolean q0() {
        ((StickersActivity) this.b).l0();
        return true;
    }

    @Override // ofa
    public final void r(float f) {
        Point point = cn.q;
        if (point.x > point.y) {
            ((mkc) this.b).z0.movePreviewFragment(f);
        }
    }

    @Override // p3b
    public final void s(boolean z) {
        switch (this.a) {
            case 17:
                djb djbVar = (djb) this.b;
                fp0 fp0Var = djbVar.c0;
                if (fp0Var != null) {
                    fp0Var.a(z, true);
                }
                gd5 gd5Var = djbVar.s;
                if (gd5Var != null) {
                    gd5Var.invalidate();
                    break;
                }
                break;
            default:
                d2c d2cVar = (d2c) this.b;
                fp0 fp0Var2 = d2cVar.c0;
                if (fp0Var2 != null) {
                    fp0Var2.a(z, true);
                }
                gd5 gd5Var2 = d2cVar.s;
                if (gd5Var2 != null) {
                    gd5Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // ox9
    public final void t(int i, int i2) {
        py9 py9Var;
        j3a j3aVar = (j3a) this.b;
        jz9 jz9Var = j3aVar.I;
        if (jz9Var == null || j3aVar.a == null || (py9Var = jz9Var.a.U3) == null) {
            return;
        }
        py9Var.f(i, i2);
    }

    @Override // g2d
    public final boolean u() {
        return ((pga) this.b).a0.i != null;
    }

    @Override // vda
    public final mv6 u0() {
        byte b = this.a;
        return null;
    }

    @Override // sn2
    public final void v(float f, float f2) {
        Runnable runnable = ((pvc) this.b).j;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // ox9
    public final boolean v0(px9 px9Var) {
        return false;
    }

    @Override // ox9
    public final void v1(Editable editable) {
        j3a j3aVar = (j3a) this.b;
        nn0 nn0Var = j3aVar.a;
        if (nn0Var != null) {
            nn0Var.s = true;
            nn0Var.r = j3aVar.r.u2;
        }
        j3aVar.w();
        jz9 jz9Var = j3aVar.I;
        if (jz9Var == null || j3aVar.a == null) {
            return;
        }
        jz9Var.a();
    }

    @Override // ox9
    public final void x(px9 px9Var, int i, int i2) {
        jz9 jz9Var;
        m6c textSelectionHelper;
        j3a j3aVar = (j3a) this.b;
        if (j3aVar.K || i == i2 || (jz9Var = j3aVar.I) == null || (textSelectionHelper = jz9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == j3aVar) {
            return;
        }
        j3aVar.post(new g21((Object) this, (Object) px9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // sn2
    public final boolean x0() {
        return false;
    }

    @Override // zz9
    public final void y() {
        ly9 ly9Var = (ly9) this.b;
        pz9 pz9Var = ly9Var.T.y3;
        ly9Var.K0((pz9Var != null && pz9Var.w() && ly9Var.T.M4()) ? 1 : 0, true);
        ly9Var.L0();
        ly9Var.J0();
    }

    @Override // fb5
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        dv7 dv7Var = (dv7) this.b;
        if (!(dv7Var.t != null)) {
            dv7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = dv7Var.getIntrinsicWidth();
        float intrinsicHeight = dv7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((dv7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // uw9
    public final void z1() {
        switch (this.a) {
            case 5:
                vz9 vz9Var = ((lw9) this.b).S;
                if (vz9Var != null) {
                    b0a b0aVar = vz9Var.a;
                    py9 py9Var = b0aVar.U3;
                    if (py9Var != null) {
                        py9Var.g();
                    }
                    b0aVar.s3.onContentChanged();
                    break;
                }
                break;
            default:
                uz9 uz9Var = ((y0a) this.b).R;
                if (uz9Var != null) {
                    b0a b0aVar2 = uz9Var.a;
                    py9 py9Var2 = b0aVar2.U3;
                    if (py9Var2 != null) {
                        py9Var2.g();
                    }
                    b0aVar2.s3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // zz9
    public final void F() {
    }

    @Override // cha
    public final void w() {
    }

    @Override // ox9
    public final void w0() {
    }

    private final void d0(ArrayList arrayList) {
    }

    private final void g0(ArrayList arrayList) {
    }

    @Override // jud
    public final void E(int i) {
    }

    @Override // ox9
    public final void F1(px9 px9Var) {
    }

    @Override // zz9
    public final void H(int i) {
    }

    @Override // jud
    public final void e(Bundle bundle) {
    }

    @Override // zz9
    public final void B(px9 px9Var, boolean z) {
    }

    @Override // sn2
    public final void m(float f, float f2) {
    }

    public /* synthetic */ eg9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public eg9(View view) {
        this.a = (byte) 16;
        if (Build.VERSION.SDK_INT >= 30) {
            m7b m7bVar = new m7b(view, (byte) 20);
            m7bVar.c = view;
            this.b = m7bVar;
            return;
        }
        this.b = new dw8(view, (byte) 20);
    }

    @Override // jud
    public final void V(vx2 vx2Var, bq bqVar, boolean z) {
    }

    @Override // sn2
    public final void h(View view, float f, float f2) {
    }

    @Override // sn2
    public final void q(View view, float f, float f2) {
    }

    @Override // sn2
    public final void r0(View view, float f, float f2) {
    }
}
