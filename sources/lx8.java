// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lx8 implements jm0, e55, frc, do9, ir9, yo9, eb4, ppc, p4a, h55, fua, jna, pob, s7a, g6a, mg8 {
    public final /* synthetic */ byte a;
    public Object b;

    public lx8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                break;
            case 21:
                this.b = new wtf((byte) 17);
                break;
            case 24:
                this.b = new SparseArray();
                break;
            default:
                this.b = new yi9((byte) 22);
                break;
        }
    }

    @Override // jm0
    public final int A0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return hp2.f(profileActivity.n2(), 352321535, xm0Var.a(xm0Var.d));
    }

    @Override // fua
    public final float B() {
        int h;
        switch (this.a) {
            case 19:
                h = oh0.h(((k9b) this.b).c0);
                break;
            default:
                h = oh0.h(((yrb) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override // eb4
    public final void C() {
        ((eb4) this.b).C();
    }

    @Override // frc
    public final View C1(int i) {
        return ((qg9) this.b).q(i);
    }

    @Override // fua
    public final int D() {
        switch (this.a) {
            case 19:
                return ((k9b) this.b).d0;
            default:
                return ((yrb) this.b).d0;
        }
    }

    @Override // ir9
    public final void E(jr9 jr9Var, View view) {
        up9 up9Var = (up9) this.b;
        t06 K = t06.K(up9Var, view);
        K.h0 = true;
        up9Var.getParentActivity();
        up9Var.getResourceProvider();
        up9Var.y0 = xr9.b(K, up9Var, jr9Var, false);
    }

    @Override // do9
    public final hwb E0() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null) {
                    return er9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null) {
                    return dr9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // ir9
    public final void F() {
        up9 up9Var = (up9) this.b;
        up9Var.A0(false, true);
        int i = up9Var.J0;
        up9Var.D0(i != 2 ? i : 0, true);
    }

    @Override // ir9
    public final t06 G(View view) {
        return t06.K((up9) this.b, view);
    }

    @Override // ir9
    public final void H() {
        up9 up9Var = (up9) this.b;
        up9Var.F0();
        yk3 yk3Var = up9Var.z0;
        if (yk3Var == null) {
            return;
        }
        yk3Var.setLocked(up9Var.k0());
    }

    @Override // yo9
    public final void I(zo9 zo9Var, int i, int i2) {
        sq9 sq9Var;
        hwb textSelectionHelper;
        tu9 tu9Var = (tu9) this.b;
        if (tu9Var.H || i == i2 || (sq9Var = tu9Var.F) == null || (textSelectionHelper = sq9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == tu9Var) {
            return;
        }
        tu9Var.post(new q01((Object) this, (Object) zo9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // e55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        o19 o19Var = (o19) this.b;
        RectF rectF = o19Var.q;
        i55 i55Var = o19Var.h;
        if (o19Var.b == null) {
            return;
        }
        i55Var.d(o19Var.f);
        rectF.set(f, f2, f3, f4);
        i55Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // ir9
    public final void K(hr9 hr9Var, View view) {
        up9 up9Var = (up9) this.b;
        t06 K = t06.K(up9Var, view);
        K.h0 = true;
        up9Var.y0 = xr9.c(K, up9Var, up9Var.getParentActivity(), up9Var.getResourceProvider(), hr9Var, false);
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return eyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override // frc
    public final int L(View view) {
        return qg9.y(view) - ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).topMargin;
    }

    @Override // do9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null && charSequence != null && charSequence.length() > 0) {
                    er9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null && charSequence != null && charSequence.length() > 0) {
                    dr9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // jm0
    public final int M() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return hp2.f(profileActivity.n2(), 553648127, xm0Var.a(xm0Var.c));
    }

    @Override // mg8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((mo2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // frc
    public final int O0() {
        qg9 qg9Var = (qg9) this.b;
        return qg9Var.n - qg9Var.B();
    }

    @Override // yo9
    public final boolean O1(boolean z) {
        return false;
    }

    public final boolean P() {
        rhd rhdVar = ((ehd) this.b).d;
        return rhdVar != null && rhdVar.f();
    }

    @Override // do9
    public final gwb P0() {
        switch (this.a) {
            case 8:
                return (tn9) this.b;
            default:
                return (hs9) this.b;
        }
    }

    public final void Q(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.t(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // jna
    public final void S() {
        ((StickersActivity) this.b).f0();
    }

    @Override // p4a
    public final uo6 S0() {
        return null;
    }

    @Override // p4a
    public final boolean T1(int i) {
        return i == ((rna) this.b).r;
    }

    @Override // yo9
    public final boolean U(zo9 zo9Var) {
        return false;
    }

    @Override // yo9
    public final void U0(CharSequence charSequence) {
        sq9 sq9Var = ((tu9) this.b).F;
        if (sq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        sq9Var.a.B4(charSequence.toString());
    }

    @Override // frc
    public final int U1(View view) {
        return qg9.v(view) + ((ViewGroup.MarginLayoutParams) ((rg9) view.getLayoutParams())).bottomMargin;
    }

    @Override // do9
    public final wl0 V0() {
        switch (this.a) {
            case 8:
                return ((tn9) this.b).a;
            default:
                return ((hs9) this.b).a;
        }
    }

    @Override // do9
    public final boolean Y0() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null && er9Var.a.c5()) {
                    break;
                }
                break;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null && dr9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // ir9
    public final boolean a(float f) {
        up9 up9Var = (up9) this.b;
        FrameLayout frameLayout = up9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        up9Var.A0(z, true);
        return z;
    }

    @Override // ir9
    public final void b(gv9 gv9Var, String str) {
        up9 up9Var = (up9) this.b;
        z7c z7cVar = up9Var.A0;
        if (z7cVar == null) {
            z7cVar = new z7c(new un9(this, (byte) 2), up9Var.getResourceProvider());
            up9Var.A0 = z7cVar;
        }
        z7cVar.e(gv9Var, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0615  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05c7 A[Catch: fj2 | js4 -> 0x0658, TryCatch #4 {fj2 | js4 -> 0x0658, blocks: (B:288:0x05ad, B:289:0x05c3, B:291:0x05c7, B:292:0x05ca, B:294:0x05ce, B:296:0x05d8, B:298:0x05de, B:303:0x05e3), top: B:287:0x05ad }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cn9 c(vj2 vj2Var) {
        ul4 ul4Var;
        ul4 ul4Var2;
        ul4 ul4Var3;
        float f;
        float f2;
        fk fkVar;
        float f3;
        float f4;
        float f5;
        byte b;
        gn9[] gn9VarArr;
        fj2 fj2Var;
        bl0 bl0Var;
        int i;
        qc3 qc3Var;
        int i2;
        aff affVar;
        cn9 cn9Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        yi9 yi9Var = (yi9) this.b;
        bl0 bl0Var2 = (bl0) vj2Var.c;
        if (bl0Var2 == null) {
            bl0Var2 = ((w37) vj2Var.b).I();
            vj2Var.c = bl0Var2;
        }
        byte b2 = 1;
        pd3 pd3Var = new pd3(bl0Var2, b2);
        int i7 = 0;
        wl4 wl4Var = new wl4(bl0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) wl4Var.c;
        int i8 = bl0Var2.b;
        int i9 = bl0Var2.a;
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
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i14 = i11;
            int i15 = i7;
            while (i15 < i9) {
                int i16 = i7 & 1;
                if (bl0Var2.b(i15, i12)) {
                    if (i16 == b2) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + b2;
                    i4 = i13;
                } else if (i16 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!wl4.s(iArr)) {
                        byte b3 = b2;
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[b3] = iArr[i14];
                        iArr[2] = iArr[i4];
                        iArr[i14] = b3;
                        iArr[i4] = 0;
                    } else if (wl4Var.w(i12, i15, iArr)) {
                        if (wl4Var.a) {
                            z2 = wl4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > b2) {
                                int size = arrayList2.size();
                                int i17 = 0;
                                ul4 ul4Var4 = null;
                                while (true) {
                                    if (i17 >= size) {
                                        i4 = i13;
                                        i5 = 2;
                                        i6 = 0;
                                        break;
                                    }
                                    Object obj = arrayList2.get(i17);
                                    i17++;
                                    i4 = i13;
                                    ul4 ul4Var5 = (ul4) obj;
                                    int i18 = size;
                                    if (ul4Var5.d >= 2) {
                                        if (ul4Var4 != null) {
                                            wl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(ul4Var4.a - ul4Var5.a) - Math.abs(ul4Var4.b - ul4Var5.b))) / 2;
                                            break;
                                        }
                                        ul4Var4 = ul4Var5;
                                    }
                                    i13 = i4;
                                    size = i18;
                                }
                            } else {
                                i4 = i13;
                                i6 = 0;
                                i5 = 2;
                            }
                            if (i6 > iArr[i5]) {
                                i12 += (i6 - r5) - 2;
                                i15 = i9 - 1;
                            }
                        }
                        Arrays.fill(iArr, 0);
                        i7 = 0;
                        i10 = i5;
                    } else {
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[1] = iArr[i14];
                        iArr[2] = iArr[i4];
                        iArr[i14] = 1;
                        iArr[i4] = 0;
                    }
                    i7 = i14;
                } else {
                    i4 = i13;
                    int i19 = i7 + 1;
                    iArr[i19] = iArr[i19] + 1;
                    i7 = i19;
                }
                i15++;
                i13 = i4;
                b2 = 1;
            }
            if (wl4.s(iArr) && wl4Var.w(i12, i9, iArr)) {
                int i20 = iArr[0];
                if (wl4Var.a) {
                    i10 = i20;
                    z2 = wl4Var.x();
                } else {
                    i10 = i20;
                }
            }
            i12 += i10;
            c = c2;
            i11 = i14;
            b2 = 1;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw bv7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((ul4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, wl4.e);
        ul4[] ul4VarArr = new ul4[3];
        int i21 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i22 = 2; i21 < arrayList2.size() - i22; i22 = 2) {
            ul4 ul4Var6 = (ul4) arrayList2.get(i21);
            float f6 = ul4Var6.c;
            i21++;
            int i23 = i21;
            while (i23 < arrayList2.size() - 1) {
                ul4 ul4Var7 = (ul4) arrayList2.get(i23);
                double K = wl4.K(ul4Var6, ul4Var7);
                i23++;
                for (int i24 = i23; i24 < arrayList2.size(); i24++) {
                    ul4 ul4Var8 = (ul4) arrayList2.get(i24);
                    if (ul4Var8.c <= 1.4f * f6) {
                        double K2 = wl4.K(ul4Var7, ul4Var8);
                        double K3 = wl4.K(ul4Var6, ul4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    ul4VarArr[0] = ul4Var6;
                                    ul4VarArr[1] = ul4Var7;
                                    ul4VarArr[2] = ul4Var8;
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
            throw bv7.a();
        }
        float a = gn9.a(ul4VarArr[0], ul4VarArr[1]);
        float a2 = gn9.a(ul4VarArr[1], ul4VarArr[2]);
        float a3 = gn9.a(ul4VarArr[0], ul4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            ul4Var = ul4VarArr[0];
            ul4Var2 = ul4VarArr[1];
            ul4Var3 = ul4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            ul4Var = ul4VarArr[2];
            ul4Var2 = ul4VarArr[0];
            ul4Var3 = ul4VarArr[1];
        } else {
            ul4Var = ul4VarArr[1];
            ul4Var2 = ul4VarArr[0];
            ul4Var3 = ul4VarArr[2];
        }
        float f7 = ul4Var.a;
        float f8 = ul4Var.b;
        if (e37.z(ul4Var2.a, f7, ul4Var3.b - f8, (ul4Var2.b - f8) * (ul4Var3.a - f7)) < 0.0f) {
            ul4 ul4Var9 = ul4Var3;
            ul4Var3 = ul4Var2;
            ul4Var2 = ul4Var9;
        }
        ul4VarArr[0] = ul4Var2;
        ul4VarArr[1] = ul4Var;
        ul4VarArr[2] = ul4Var3;
        float x = pd3Var.x(ul4Var, ul4Var3);
        float f9 = ul4Var.a;
        float f10 = ul4Var3.b;
        float f11 = ul4Var3.a;
        float x2 = pd3Var.x(ul4Var, ul4Var2);
        float f12 = ul4Var2.b;
        float f13 = ul4Var2.a;
        float f14 = (x2 + x) / 2.0f;
        if (f14 < 1.0f) {
            throw bv7.a();
        }
        float a4 = gn9.a(ul4Var, ul4Var3) / f14;
        int i25 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = gn9.a(ul4Var, ul4Var2) / f14;
        int i26 = (((int) (a5 + (a5 >= 0.0f ? 0.5f : -0.5f))) + i25) / 2;
        int i27 = i26 + 7;
        int i28 = i27 & 3;
        if (i28 == 0) {
            i27 = i26 + 8;
        } else if (i28 == 2) {
            i27 = i26 + 6;
        } else if (i28 == 3) {
            i27 = i26 + 5;
        }
        int i29 = i27;
        int[] iArr2 = hoc.e;
        if (i29 % 4 != 1) {
            throw js4.a();
        }
        try {
            hoc c3 = hoc.c((i29 - 17) / 4);
            int i30 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i30);
                int z3 = (int) jo4.z(f15, f9, f17, f9);
                int z4 = (int) jo4.z(f16, f8, f17, f8);
                f = f9;
                for (int i31 = 4; i31 <= 16; i31 <<= 1) {
                    try {
                        fkVar = pd3Var.y(f14, i31, z3, z4);
                        break;
                    } catch (bv7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            fkVar = null;
            float f18 = i29 - 3.5f;
            if (fkVar != null) {
                f3 = fkVar.a;
                f4 = fkVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = ul4Var.a;
            float f21 = ul4Var.b;
            float f22 = ul4Var3.a;
            float f23 = ul4Var3.b;
            float f24 = ul4Var2.a;
            float f25 = ul4Var2.b;
            tf8 a6 = tf8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            fk fkVar2 = fkVar;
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
            tf8 a7 = tf8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
            if (i29 <= 0 || i29 <= 0) {
                throw bv7.a();
            }
            bl0 bl0Var3 = new bl0(i29, i29);
            int i32 = i29 << 1;
            ul4 ul4Var10 = ul4Var;
            float[] fArr = new float[i32];
            int i33 = 0;
            while (i33 < i29) {
                int i34 = i29;
                float f65 = i33 + 0.5f;
                int i35 = 0;
                while (i35 < i32) {
                    int i36 = i35;
                    fArr[i36] = (i36 / 2) + 0.5f;
                    fArr[i36 + 1] = f65;
                    i35 = i36 + 2;
                }
                int i37 = i32 - 1;
                ul4 ul4Var11 = ul4Var2;
                int i38 = 0;
                while (i38 < i37) {
                    float f66 = fArr[i38];
                    int i39 = i38 + 1;
                    int i40 = i38;
                    float f67 = fArr[i39];
                    ul4 ul4Var12 = ul4Var3;
                    float f68 = zu2.f(f63, f67, f62 * f66, f64);
                    fArr[i40] = (((f51 * f67) + (f50 * f66)) + f52) / f68;
                    fArr[i39] = (((f67 * f57) + (f66 * f56)) + f58) / f68;
                    i38 = i40 + 2;
                    ul4Var3 = ul4Var12;
                }
                ul4 ul4Var13 = ul4Var3;
                int i41 = bl0Var2.b;
                float f69 = f63;
                int i42 = 0;
                boolean z5 = true;
                while (i42 < i37 && z5) {
                    int i43 = (int) fArr[i42];
                    int i44 = i42 + 1;
                    int i45 = i37;
                    int i46 = (int) fArr[i44];
                    int i47 = i42;
                    if (i43 < -1 || i43 > i9 || i46 < -1 || i46 > i41) {
                        throw bv7.a();
                    }
                    if (i43 == -1) {
                        fArr[i47] = 0.0f;
                    } else if (i43 == i9) {
                        fArr[i47] = i9 - 1;
                    } else {
                        z = false;
                        if (i46 != -1) {
                            fArr[i44] = 0.0f;
                        } else if (i46 == i41) {
                            fArr[i44] = i41 - 1;
                        } else {
                            z5 = z;
                            i42 = i47 + 2;
                            i37 = i45;
                        }
                        z5 = true;
                        i42 = i47 + 2;
                        i37 = i45;
                    }
                    z = true;
                    if (i46 != -1) {
                    }
                    z5 = true;
                    i42 = i47 + 2;
                    i37 = i45;
                }
                int i48 = i32 - 2;
                boolean z6 = true;
                while (i48 >= 0 && z6) {
                    int i49 = (int) fArr[i48];
                    int i50 = i48 + 1;
                    int i51 = i48;
                    int i52 = (int) fArr[i50];
                    if (i49 < -1 || i49 > i9 || i52 < -1 || i52 > i41) {
                        throw bv7.a();
                    }
                    if (i49 == -1) {
                        fArr[i51] = 0.0f;
                    } else if (i49 == i9) {
                        fArr[i51] = i9 - 1;
                    } else {
                        z6 = false;
                        if (i52 != -1) {
                            fArr[i50] = 0.0f;
                        } else if (i52 == i41) {
                            fArr[i50] = i41 - 1;
                        } else {
                            i48 = i51 - 2;
                        }
                        z6 = true;
                        i48 = i51 - 2;
                    }
                    z6 = true;
                    if (i52 != -1) {
                    }
                    z6 = true;
                    i48 = i51 - 2;
                }
                for (int i53 = 0; i53 < i32; i53 += 2) {
                    try {
                        if (bl0Var2.b((int) fArr[i53], (int) fArr[i53 + 1])) {
                            bl0Var3.c(i53 / 2, i33);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw bv7.a();
                    }
                }
                i33++;
                i29 = i34;
                ul4Var2 = ul4Var11;
                f63 = f69;
                ul4Var3 = ul4Var13;
            }
            ul4 ul4Var14 = ul4Var2;
            ul4 ul4Var15 = ul4Var3;
            if (fkVar2 == null) {
                b = 3;
                gn9VarArr = new gn9[]{ul4Var14, ul4Var10, ul4Var15};
            } else {
                b = 3;
                gn9VarArr = new gn9[]{ul4Var14, ul4Var10, ul4Var15, fkVar2};
            }
            gn9[] gn9VarArr2 = gn9VarArr;
            wl4 wl4Var2 = new wl4(bl0Var3, b);
            try {
                qc3Var = yi9Var.K(wl4Var2);
            } catch (fj2 e) {
                fj2Var = e;
                e = null;
                try {
                    wl4Var2.E();
                    wl4Var2.c = null;
                    wl4Var2.d = null;
                    wl4Var2.a = true;
                    wl4Var2.D();
                    wl4Var2.B();
                    bl0Var = (bl0) wl4Var2.b;
                    i = 0;
                    while (i < bl0Var.a) {
                        int i54 = i + 1;
                        for (int i55 = i54; i55 < bl0Var.b; i55++) {
                            if (bl0Var.b(i, i55) != bl0Var.b(i55, i)) {
                                bl0Var.a(i55, i);
                                bl0Var.a(i, i55);
                            }
                        }
                        i = i54;
                    }
                    qc3 K4 = yi9Var.K(wl4Var2);
                    K4.e = new aff((byte) 24);
                    qc3Var = K4;
                    i2 = qc3Var.f;
                    affVar = qc3Var.e;
                    if (affVar != null) {
                    }
                    cn9Var = new cn9(qc3Var.a, gn9VarArr2);
                    arrayList = qc3Var.b;
                    if (arrayList != null) {
                    }
                    str = qc3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        cn9Var.y(fn9.d, Integer.valueOf(i3));
                        cn9Var.y(fn9.e, Integer.valueOf(i2));
                    }
                    cn9Var.y(fn9.c, qc3Var.d);
                    cn9Var.y(fn9.f, "]Q" + ((int) qc3Var.h));
                    return cn9Var;
                } catch (fj2 | js4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw fj2Var;
                }
            } catch (js4 e2) {
                e = e2;
                fj2Var = null;
                wl4Var2.E();
                wl4Var2.c = null;
                wl4Var2.d = null;
                wl4Var2.a = true;
                wl4Var2.D();
                wl4Var2.B();
                bl0Var = (bl0) wl4Var2.b;
                i = 0;
                while (i < bl0Var.a) {
                }
                qc3 K42 = yi9Var.K(wl4Var2);
                K42.e = new aff((byte) 24);
                qc3Var = K42;
                i2 = qc3Var.f;
                affVar = qc3Var.e;
                if (affVar != null) {
                }
                cn9Var = new cn9(qc3Var.a, gn9VarArr2);
                arrayList = qc3Var.b;
                if (arrayList != null) {
                }
                str = qc3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                cn9Var.y(fn9.c, qc3Var.d);
                cn9Var.y(fn9.f, "]Q" + ((int) qc3Var.h));
                return cn9Var;
            }
            i2 = qc3Var.f;
            affVar = qc3Var.e;
            if (affVar != null) {
                affVar.getClass();
                if (gn9VarArr2.length >= 3) {
                    gn9 gn9Var = gn9VarArr2[0];
                    gn9VarArr2[0] = gn9VarArr2[2];
                    gn9VarArr2[2] = gn9Var;
                }
            }
            cn9Var = new cn9(qc3Var.a, gn9VarArr2);
            arrayList = qc3Var.b;
            if (arrayList != null) {
                cn9Var.y(fn9.a, arrayList);
            }
            str = qc3Var.c;
            if (str != null) {
                cn9Var.y(fn9.b, str);
            }
            if (i2 >= 0 && (i3 = qc3Var.g) >= 0) {
                cn9Var.y(fn9.d, Integer.valueOf(i3));
                cn9Var.y(fn9.e, Integer.valueOf(i2));
            }
            cn9Var.y(fn9.c, qc3Var.d);
            cn9Var.y(fn9.f, "]Q" + ((int) qc3Var.h));
            return cn9Var;
        } catch (IllegalArgumentException unused4) {
            throw js4.a();
        }
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // do9
    public final void d(zo9 zo9Var) {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null) {
                    kr9 kr9Var = er9Var.a;
                    kr9Var.p4(zo9Var);
                    kr9Var.q3.r(zo9Var, true);
                    break;
                }
                break;
            case 9:
            default:
                sq9 sq9Var = ((tu9) this.b).F;
                if (sq9Var != null) {
                    kr9 kr9Var2 = sq9Var.a;
                    kr9Var2.p4(zo9Var);
                    kr9Var2.q3.r(zo9Var, true);
                    break;
                }
                break;
            case 10:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null) {
                    kr9 kr9Var3 = dr9Var.a;
                    kr9Var3.p4(zo9Var);
                    kr9Var3.q3.r(zo9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // do9
    public final void d1(int i, int i2) {
        yp9 yp9Var;
        yp9 yp9Var2;
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null && (yp9Var = er9Var.a.S3) != null) {
                    yp9Var.f(i, i2);
                    break;
                }
                break;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null && (yp9Var2 = dr9Var.a.S3) != null) {
                    yp9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // h55
    public final long e() {
        return ((yn7) this.b).i0;
    }

    @Override // mg8
    public final void f(ArrayList arrayList) {
        mo2 mo2Var = (mo2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            qga qgaVar = (qga) arrayList.get(0);
            if (qgaVar.c != null) {
                mo2Var.f = new File(xf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = st5.H(qgaVar.c, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) mo2Var.f));
                ((t6d) mo2Var.e).b((File) mo2Var.f, H, true);
            }
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override // g6a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((x9c) this.b).w0.finishPreviewFragment();
        }
    }

    public final yrc g(Class cls) {
        String str;
        String a;
        uk2 a2 = sh9.a(cls);
        cn9 cn9Var = (cn9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = j7e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = j7e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return cn9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        hi6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // s7a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // g6a
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((x9c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // frc
    public final int h0() {
        return ((qg9) this.b).F();
    }

    @Override // jm0
    public final int h1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return eyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override // ir9
    public final void i(int i) {
        ((up9) this.b).r0(74, i);
    }

    @Override // ppc
    public final boolean j() {
        return ((h7a) this.b).W.i != null;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // s7a
    public final void k(boolean z, float f) {
        y0c y0cVar = (y0c) this.b;
        y0cVar.n1 = f;
        y0cVar.q1();
    }

    @Override // yo9
    public final boolean l() {
        tu9 tu9Var = (tu9) this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var == null || tu9Var.a == null) {
            return false;
        }
        return sq9Var.a.c5();
    }

    @Override // yo9
    public final void l1(Editable editable) {
        tu9 tu9Var = (tu9) this.b;
        wl0 wl0Var = tu9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = tu9Var.r.r2;
        }
        tu9Var.w();
        sq9 sq9Var = tu9Var.F;
        if (sq9Var == null || tu9Var.a == null) {
            return;
        }
        sq9Var.a();
    }

    @Override // h55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        yn7 yn7Var = (yn7) this.b;
        if (!(yn7Var.t != null)) {
            yn7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = yn7Var.getIntrinsicWidth();
        float intrinsicHeight = yn7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((yn7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // eb4
    public final fcc m0(int i, int i2) {
        fcc m0 = ((eb4) this.b).m0(i, i2);
        return i2 != 1 ? m0 : new k0a(m0);
    }

    @Override // do9
    public final void m1() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null) {
                    kr9 kr9Var = er9Var.a;
                    yp9 yp9Var = kr9Var.S3;
                    if (yp9Var != null) {
                        yp9Var.g();
                    }
                    kr9Var.q3.onContentChanged();
                    break;
                }
                break;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null) {
                    kr9 kr9Var2 = dr9Var.a;
                    yp9 yp9Var2 = kr9Var2.S3;
                    if (yp9Var2 != null) {
                        yp9Var2.g();
                    }
                    kr9Var2.q3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // ir9
    public final void n() {
        up9 up9Var = (up9) this.b;
        yq9 yq9Var = up9Var.Q.w3;
        up9Var.D0((yq9Var != null && yq9Var.w() && up9Var.Q.L4()) ? 1 : 0, true);
        up9Var.E0();
        up9Var.C0();
    }

    @Override // do9
    public final void n2() {
        switch (this.a) {
            case 8:
                er9 er9Var = ((tn9) this.b).P;
                if (er9Var != null) {
                    er9Var.a.d4();
                    break;
                }
                break;
            default:
                dr9 dr9Var = ((hs9) this.b).O;
                if (dr9Var != null) {
                    dr9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // ir9
    public final void o() {
        up9 up9Var = (up9) this.b;
        up9Var.J0 = up9Var.L0;
        up9Var.A0(false, false);
        up9Var.D0(2, true);
    }

    @Override // ir9
    public final void onContentChanged() {
        up9 up9Var = (up9) this.b;
        if (up9Var.z0 != null) {
            boolean p3 = up9Var.Q.p3();
            up9Var.M0 = p3;
            up9Var.z0.h(p3);
            up9Var.z0.invalidate();
        }
        yk3 yk3Var = up9Var.z0;
        if (yk3Var != null) {
            yk3Var.setLocked(up9Var.k0());
        }
        Runnable runnable = up9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override // do9
    public final void p() {
        switch (this.a) {
            case 8:
                tn9 tn9Var = (tn9) this.b;
                er9 er9Var = tn9Var.P;
                if (er9Var != null) {
                    er9Var.a.a4(tn9Var.a);
                    break;
                }
                break;
            default:
                hs9 hs9Var = (hs9) this.b;
                dr9 dr9Var = hs9Var.O;
                if (dr9Var != null) {
                    dr9Var.a.a4(hs9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // s7a
    public final int p0() {
        return 0;
    }

    @Override // fua
    public final void q(boolean z) {
        switch (this.a) {
            case 19:
                k9b k9bVar = (k9b) this.b;
                on0 on0Var = k9bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                h75 h75Var = k9bVar.s;
                if (h75Var != null) {
                    h75Var.invalidate();
                    break;
                }
                break;
            default:
                yrb yrbVar = (yrb) this.b;
                on0 on0Var2 = yrbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                h75 h75Var2 = yrbVar.s;
                if (h75Var2 != null) {
                    h75Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // jna
    public final boolean q0() {
        ((StickersActivity) this.b).f0();
        return true;
    }

    @Override // p4a
    public final void s(int i) {
        rna rnaVar = (rna) this.b;
        una unaVar = rnaVar.L;
        rnaVar.s = i;
        if (rnaVar.w != i) {
            rnaVar.d.clear();
        }
        int i2 = rnaVar.K;
        if (rnaVar.b() != 0 || rnaVar.e.e() || rnaVar.J) {
            unaVar.o2.b(i2);
        } else {
            unaVar.H1.e(false, true);
        }
        rnaVar.f();
        int i3 = una.P2;
        unaVar.y0(true);
    }

    @Override // yo9
    public final boolean s0(zo9 zo9Var) {
        return false;
    }

    @Override // p4a
    public final uo6 u1() {
        return null;
    }

    @Override // ppc
    public final void v(boolean z, float[] fArr) {
        ((h7a) this.b).W.d(z, fArr);
    }

    @Override // g6a
    public final void w(ki3 ki3Var) {
        bac bacVar = ((x9c) this.b).w0;
        HashSet hashSet = bac.s1;
        bacVar.R0(ki3Var);
    }

    @Override // eb4
    public final void w0(y7a y7aVar) {
        ((eb4) this.b).w0(y7aVar);
    }

    @Override // ir9
    public final void x(wl0 wl0Var) {
        up9 up9Var = (up9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(up9Var)) {
            b32 b32Var = new b32(up9Var.getParentActivity(), up9Var, false, false, false, up9Var.getResourceProvider());
            b32Var.d3 = new uuf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new fd8((Object) up9Var, (Object) wl0Var, (Object) b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override // yo9
    public final void z(int i, int i2) {
        yp9 yp9Var;
        tu9 tu9Var = (tu9) this.b;
        sq9 sq9Var = tu9Var.F;
        if (sq9Var == null || tu9Var.a == null || (yp9Var = sq9Var.a.S3) == null) {
            return;
        }
        yp9Var.f(i, i2);
    }

    @Override // s7a
    public final void A() {
    }

    @Override // ir9
    public final void u() {
    }

    @Override // yo9
    public final void v0() {
    }

    @Override // yo9
    public final void F1(zo9 zo9Var) {
    }

    @Override // p4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // ir9
    public final void y(int i) {
    }

    @Override // ir9
    public final void r(zo9 zo9Var, boolean z) {
    }

    public /* synthetic */ lx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public lx8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            sxa sxaVar = new sxa(view, (byte) 17);
            sxaVar.c = view;
            this.b = sxaVar;
            return;
        }
        this.b = new jv8(view, (byte) 17);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lx8(csc cscVar, bsc bscVar) {
        this(cscVar, bscVar, v43.b);
        this.a = (byte) 26;
        cscVar.getClass();
    }

    public lx8(csc cscVar, bsc bscVar, x43 x43Var) {
        this.a = (byte) 26;
        cscVar.getClass();
        bscVar.getClass();
        x43Var.getClass();
        this.b = new cn9(cscVar, bscVar, x43Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lx8(ht4 ht4Var) {
        this(ht4Var.f(), ht4Var.c(), ht4Var.d());
        this.a = (byte) 26;
        ht4Var.getClass();
    }
}
