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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class hx8 implements jm0, b55, vqc, zn9, er9, uo9, bb4, gpc, l4a, e55, bua, fna, fob, o7a, c6a, ig8 {
    public final /* synthetic */ byte a;
    public Object b;

    public hx8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                break;
            case 21:
                this.b = new ktf((byte) 17);
                break;
            case 24:
                this.b = new SparseArray();
                break;
            default:
                this.b = new ui9((byte) 22);
                break;
        }
    }

    @Override // jm0
    public final int A0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return hp2.f(profileActivity.n2(), 352321535, xm0Var.a(xm0Var.d));
    }

    @Override // bua
    public final float B() {
        int h;
        switch (this.a) {
            case 19:
                h = oh0.h(((g9b) this.b).c0);
                break;
            default:
                h = oh0.h(((nrb) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override // bb4
    public final void C() {
        ((bb4) this.b).C();
    }

    @Override // vqc
    public final View C1(int i) {
        return ((mg9) this.b).q(i);
    }

    @Override // bua
    public final int D() {
        switch (this.a) {
            case 19:
                return ((g9b) this.b).d0;
            default:
                return ((nrb) this.b).d0;
        }
    }

    @Override // er9
    public final void E(fr9 fr9Var, View view) {
        pp9 pp9Var = (pp9) this.b;
        q06 K = q06.K(pp9Var, view);
        K.h0 = true;
        pp9Var.getParentActivity();
        pp9Var.getResourceProvider();
        pp9Var.y0 = tr9.b(K, pp9Var, fr9Var, false);
    }

    @Override // zn9
    public final yvb E0() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null) {
                    return ar9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null) {
                    return zq9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // er9
    public final void F() {
        pp9 pp9Var = (pp9) this.b;
        pp9Var.A0(false, true);
        int i = pp9Var.J0;
        pp9Var.D0(i != 2 ? i : 0, true);
    }

    @Override // er9
    public final q06 G(View view) {
        return q06.K((pp9) this.b, view);
    }

    @Override // er9
    public final void H() {
        pp9 pp9Var = (pp9) this.b;
        pp9Var.F0();
        xk3 xk3Var = pp9Var.z0;
        if (xk3Var == null) {
            return;
        }
        xk3Var.setLocked(pp9Var.k0());
    }

    @Override // uo9
    public final void I(vo9 vo9Var, int i, int i2) {
        oq9 oq9Var;
        yvb textSelectionHelper;
        pu9 pu9Var = (pu9) this.b;
        if (pu9Var.H || i == i2 || (oq9Var = pu9Var.F) == null || (textSelectionHelper = oq9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == pu9Var) {
            return;
        }
        pu9Var.post(new q01((Object) this, (Object) vo9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // b55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        k19 k19Var = (k19) this.b;
        RectF rectF = k19Var.q;
        f55 f55Var = k19Var.h;
        if (k19Var.b == null) {
            return;
        }
        f55Var.d(k19Var.f);
        rectF.set(f, f2, f3, f4);
        f55Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // er9
    public final void K(dr9 dr9Var, View view) {
        pp9 pp9Var = (pp9) this.b;
        q06 K = q06.K(pp9Var, view);
        K.h0 = true;
        pp9Var.y0 = tr9.c(K, pp9Var, pp9Var.getParentActivity(), pp9Var.getResourceProvider(), dr9Var, false);
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vxb.p1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override // vqc
    public final int L(View view) {
        return mg9.y(view) - ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).topMargin;
    }

    @Override // zn9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null && charSequence != null && charSequence.length() > 0) {
                    ar9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null && charSequence != null && charSequence.length() > 0) {
                    zq9Var.a.B4(charSequence.toString());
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

    @Override // ig8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((mo2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // vqc
    public final int O0() {
        mg9 mg9Var = (mg9) this.b;
        return mg9Var.n - mg9Var.B();
    }

    @Override // uo9
    public final boolean O1(boolean z) {
        return false;
    }

    public final boolean P() {
        ghd ghdVar = ((tgd) this.b).d;
        return ghdVar != null && ghdVar.f();
    }

    @Override // zn9
    public final xvb P0() {
        switch (this.a) {
            case 8:
                return (pn9) this.b;
            default:
                return (ds9) this.b;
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

    @Override // fna
    public final void S() {
        ((StickersActivity) this.b).f0();
    }

    @Override // l4a
    public final ro6 S0() {
        return null;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return i == ((nna) this.b).r;
    }

    @Override // uo9
    public final boolean U(vo9 vo9Var) {
        return false;
    }

    @Override // uo9
    public final void U0(CharSequence charSequence) {
        oq9 oq9Var = ((pu9) this.b).F;
        if (oq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        oq9Var.a.B4(charSequence.toString());
    }

    @Override // vqc
    public final int U1(View view) {
        return mg9.v(view) + ((ViewGroup.MarginLayoutParams) ((ng9) view.getLayoutParams())).bottomMargin;
    }

    @Override // zn9
    public final wl0 V0() {
        switch (this.a) {
            case 8:
                return ((pn9) this.b).a;
            default:
                return ((ds9) this.b).a;
        }
    }

    @Override // zn9
    public final boolean Y0() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null && ar9Var.a.c5()) {
                    break;
                }
                break;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null && zq9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // er9
    public final boolean a(float f) {
        pp9 pp9Var = (pp9) this.b;
        FrameLayout frameLayout = pp9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        pp9Var.A0(z, true);
        return z;
    }

    @Override // er9
    public final void b(cv9 cv9Var, String str) {
        pp9 pp9Var = (pp9) this.b;
        q7c q7cVar = pp9Var.A0;
        if (q7cVar == null) {
            q7cVar = new q7c(new qn9(this, (byte) 2), pp9Var.getResourceProvider());
            pp9Var.A0 = q7cVar;
        }
        q7cVar.e(cv9Var, str);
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
    /* JADX WARN: Removed duplicated region for block: B:291:0x05c7 A[Catch: fj2 | gs4 -> 0x0658, TryCatch #1 {fj2 | gs4 -> 0x0658, blocks: (B:288:0x05ad, B:289:0x05c3, B:291:0x05c7, B:292:0x05ca, B:294:0x05ce, B:296:0x05d8, B:298:0x05de, B:303:0x05e3), top: B:287:0x05ad }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ym9 c(vj2 vj2Var) {
        rl4 rl4Var;
        rl4 rl4Var2;
        rl4 rl4Var3;
        float f;
        float f2;
        fk fkVar;
        float f3;
        float f4;
        float f5;
        byte b;
        cn9[] cn9VarArr;
        fj2 fj2Var;
        bl0 bl0Var;
        int i;
        qc3 qc3Var;
        int i2;
        oef oefVar;
        ym9 ym9Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        ui9 ui9Var = (ui9) this.b;
        bl0 bl0Var2 = (bl0) vj2Var.c;
        if (bl0Var2 == null) {
            bl0Var2 = ((s37) vj2Var.b).I();
            vj2Var.c = bl0Var2;
        }
        byte b2 = 1;
        pd3 pd3Var = new pd3(bl0Var2, b2);
        int i7 = 0;
        tl4 tl4Var = new tl4(bl0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) tl4Var.c;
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
                    if (!tl4.s(iArr)) {
                        byte b3 = b2;
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[b3] = iArr[i14];
                        iArr[2] = iArr[i4];
                        iArr[i14] = b3;
                        iArr[i4] = 0;
                    } else if (tl4Var.w(i12, i15, iArr)) {
                        if (tl4Var.a) {
                            z2 = tl4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > b2) {
                                int size = arrayList2.size();
                                int i17 = 0;
                                rl4 rl4Var4 = null;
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
                                    rl4 rl4Var5 = (rl4) obj;
                                    int i18 = size;
                                    if (rl4Var5.d >= 2) {
                                        if (rl4Var4 != null) {
                                            tl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(rl4Var4.a - rl4Var5.a) - Math.abs(rl4Var4.b - rl4Var5.b))) / 2;
                                            break;
                                        }
                                        rl4Var4 = rl4Var5;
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
            if (tl4.s(iArr) && tl4Var.w(i12, i9, iArr)) {
                int i20 = iArr[0];
                if (tl4Var.a) {
                    i10 = i20;
                    z2 = tl4Var.x();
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
            throw xu7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((rl4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, tl4.e);
        rl4[] rl4VarArr = new rl4[3];
        int i21 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i22 = 2; i21 < arrayList2.size() - i22; i22 = 2) {
            rl4 rl4Var6 = (rl4) arrayList2.get(i21);
            float f6 = rl4Var6.c;
            i21++;
            int i23 = i21;
            while (i23 < arrayList2.size() - 1) {
                rl4 rl4Var7 = (rl4) arrayList2.get(i23);
                double K = tl4.K(rl4Var6, rl4Var7);
                i23++;
                for (int i24 = i23; i24 < arrayList2.size(); i24++) {
                    rl4 rl4Var8 = (rl4) arrayList2.get(i24);
                    if (rl4Var8.c <= 1.4f * f6) {
                        double K2 = tl4.K(rl4Var7, rl4Var8);
                        double K3 = tl4.K(rl4Var6, rl4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    rl4VarArr[0] = rl4Var6;
                                    rl4VarArr[1] = rl4Var7;
                                    rl4VarArr[2] = rl4Var8;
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
            throw xu7.a();
        }
        float a = cn9.a(rl4VarArr[0], rl4VarArr[1]);
        float a2 = cn9.a(rl4VarArr[1], rl4VarArr[2]);
        float a3 = cn9.a(rl4VarArr[0], rl4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            rl4Var = rl4VarArr[0];
            rl4Var2 = rl4VarArr[1];
            rl4Var3 = rl4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            rl4Var = rl4VarArr[2];
            rl4Var2 = rl4VarArr[0];
            rl4Var3 = rl4VarArr[1];
        } else {
            rl4Var = rl4VarArr[1];
            rl4Var2 = rl4VarArr[0];
            rl4Var3 = rl4VarArr[2];
        }
        float f7 = rl4Var.a;
        float f8 = rl4Var.b;
        if (a37.z(rl4Var2.a, f7, rl4Var3.b - f8, (rl4Var2.b - f8) * (rl4Var3.a - f7)) < 0.0f) {
            rl4 rl4Var9 = rl4Var3;
            rl4Var3 = rl4Var2;
            rl4Var2 = rl4Var9;
        }
        rl4VarArr[0] = rl4Var2;
        rl4VarArr[1] = rl4Var;
        rl4VarArr[2] = rl4Var3;
        float x = pd3Var.x(rl4Var, rl4Var3);
        float f9 = rl4Var.a;
        float f10 = rl4Var3.b;
        float f11 = rl4Var3.a;
        float x2 = pd3Var.x(rl4Var, rl4Var2);
        float f12 = rl4Var2.b;
        float f13 = rl4Var2.a;
        float f14 = (x2 + x) / 2.0f;
        if (f14 < 1.0f) {
            throw xu7.a();
        }
        float a4 = cn9.a(rl4Var, rl4Var3) / f14;
        int i25 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = cn9.a(rl4Var, rl4Var2) / f14;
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
        int[] iArr2 = ync.e;
        if (i29 % 4 != 1) {
            throw gs4.a();
        }
        try {
            ync c3 = ync.c((i29 - 17) / 4);
            int i30 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i30);
                int z3 = (int) go4.z(f15, f9, f17, f9);
                int z4 = (int) go4.z(f16, f8, f17, f8);
                f = f9;
                for (int i31 = 4; i31 <= 16; i31 <<= 1) {
                    try {
                        fkVar = pd3Var.y(f14, i31, z3, z4);
                        break;
                    } catch (xu7 unused) {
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
            float f20 = rl4Var.a;
            float f21 = rl4Var.b;
            float f22 = rl4Var3.a;
            float f23 = rl4Var3.b;
            float f24 = rl4Var2.a;
            float f25 = rl4Var2.b;
            pf8 a6 = pf8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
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
            pf8 a7 = pf8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw xu7.a();
            }
            bl0 bl0Var3 = new bl0(i29, i29);
            int i32 = i29 << 1;
            rl4 rl4Var10 = rl4Var;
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
                rl4 rl4Var11 = rl4Var2;
                int i38 = 0;
                while (i38 < i37) {
                    float f66 = fArr[i38];
                    int i39 = i38 + 1;
                    int i40 = i38;
                    float f67 = fArr[i39];
                    rl4 rl4Var12 = rl4Var3;
                    float f68 = zu2.f(f63, f67, f62 * f66, f64);
                    fArr[i40] = (((f51 * f67) + (f50 * f66)) + f52) / f68;
                    fArr[i39] = (((f67 * f57) + (f66 * f56)) + f58) / f68;
                    i38 = i40 + 2;
                    rl4Var3 = rl4Var12;
                }
                rl4 rl4Var13 = rl4Var3;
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
                        throw xu7.a();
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
                        throw xu7.a();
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
                        throw xu7.a();
                    }
                }
                i33++;
                i29 = i34;
                rl4Var2 = rl4Var11;
                f63 = f69;
                rl4Var3 = rl4Var13;
            }
            rl4 rl4Var14 = rl4Var2;
            rl4 rl4Var15 = rl4Var3;
            if (fkVar2 == null) {
                b = 3;
                cn9VarArr = new cn9[]{rl4Var14, rl4Var10, rl4Var15};
            } else {
                b = 3;
                cn9VarArr = new cn9[]{rl4Var14, rl4Var10, rl4Var15, fkVar2};
            }
            cn9[] cn9VarArr2 = cn9VarArr;
            tl4 tl4Var2 = new tl4(bl0Var3, b);
            try {
                qc3Var = ui9Var.K(tl4Var2);
            } catch (fj2 e) {
                fj2Var = e;
                e = null;
                try {
                    tl4Var2.E();
                    tl4Var2.c = null;
                    tl4Var2.d = null;
                    tl4Var2.a = true;
                    tl4Var2.D();
                    tl4Var2.B();
                    bl0Var = (bl0) tl4Var2.b;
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
                    qc3 K4 = ui9Var.K(tl4Var2);
                    K4.e = new oef((byte) 24);
                    qc3Var = K4;
                    i2 = qc3Var.f;
                    oefVar = qc3Var.e;
                    if (oefVar != null) {
                    }
                    ym9Var = new ym9(qc3Var.a, cn9VarArr2);
                    arrayList = qc3Var.b;
                    if (arrayList != null) {
                    }
                    str = qc3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        ym9Var.y(bn9.d, Integer.valueOf(i3));
                        ym9Var.y(bn9.e, Integer.valueOf(i2));
                    }
                    ym9Var.y(bn9.c, qc3Var.d);
                    ym9Var.y(bn9.f, "]Q" + ((int) qc3Var.h));
                    return ym9Var;
                } catch (fj2 | gs4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw fj2Var;
                }
            } catch (gs4 e2) {
                e = e2;
                fj2Var = null;
                tl4Var2.E();
                tl4Var2.c = null;
                tl4Var2.d = null;
                tl4Var2.a = true;
                tl4Var2.D();
                tl4Var2.B();
                bl0Var = (bl0) tl4Var2.b;
                i = 0;
                while (i < bl0Var.a) {
                }
                qc3 K42 = ui9Var.K(tl4Var2);
                K42.e = new oef((byte) 24);
                qc3Var = K42;
                i2 = qc3Var.f;
                oefVar = qc3Var.e;
                if (oefVar != null) {
                }
                ym9Var = new ym9(qc3Var.a, cn9VarArr2);
                arrayList = qc3Var.b;
                if (arrayList != null) {
                }
                str = qc3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                ym9Var.y(bn9.c, qc3Var.d);
                ym9Var.y(bn9.f, "]Q" + ((int) qc3Var.h));
                return ym9Var;
            }
            i2 = qc3Var.f;
            oefVar = qc3Var.e;
            if (oefVar != null) {
                oefVar.getClass();
                if (cn9VarArr2.length >= 3) {
                    cn9 cn9Var = cn9VarArr2[0];
                    cn9VarArr2[0] = cn9VarArr2[2];
                    cn9VarArr2[2] = cn9Var;
                }
            }
            ym9Var = new ym9(qc3Var.a, cn9VarArr2);
            arrayList = qc3Var.b;
            if (arrayList != null) {
                ym9Var.y(bn9.a, arrayList);
            }
            str = qc3Var.c;
            if (str != null) {
                ym9Var.y(bn9.b, str);
            }
            if (i2 >= 0 && (i3 = qc3Var.g) >= 0) {
                ym9Var.y(bn9.d, Integer.valueOf(i3));
                ym9Var.y(bn9.e, Integer.valueOf(i2));
            }
            ym9Var.y(bn9.c, qc3Var.d);
            ym9Var.y(bn9.f, "]Q" + ((int) qc3Var.h));
            return ym9Var;
        } catch (IllegalArgumentException unused4) {
            throw gs4.a();
        }
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // zn9, uo9
    public final void d(vo9 vo9Var) {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null) {
                    gr9 gr9Var = ar9Var.a;
                    gr9Var.p4(vo9Var);
                    gr9Var.q3.r(vo9Var, true);
                    break;
                }
                break;
            case 9:
            default:
                oq9 oq9Var = ((pu9) this.b).F;
                if (oq9Var != null) {
                    gr9 gr9Var2 = oq9Var.a;
                    gr9Var2.p4(vo9Var);
                    gr9Var2.q3.r(vo9Var, true);
                    break;
                }
                break;
            case 10:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null) {
                    gr9 gr9Var3 = zq9Var.a;
                    gr9Var3.p4(vo9Var);
                    gr9Var3.q3.r(vo9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // zn9
    public final void d1(int i, int i2) {
        tp9 tp9Var;
        tp9 tp9Var2;
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null && (tp9Var = ar9Var.a.S3) != null) {
                    tp9Var.f(i, i2);
                    break;
                }
                break;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null && (tp9Var2 = zq9Var.a.S3) != null) {
                    tp9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // e55
    public final long e() {
        return ((un7) this.b).i0;
    }

    @Override // ig8
    public final void f(ArrayList arrayList) {
        mo2 mo2Var = (mo2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            mga mgaVar = (mga) arrayList.get(0);
            if (mgaVar.c != null) {
                mo2Var.f = new File(uf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = pt5.H(mgaVar.c, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) mo2Var.f));
                ((h6d) mo2Var.e).b((File) mo2Var.f, H, true);
            }
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // c6a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((o9c) this.b).w0.finishPreviewFragment();
        }
    }

    public final orc g(Class cls) {
        String str;
        String a;
        uk2 a2 = oh9.a(cls);
        ym9 ym9Var = (ym9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = x6e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = x6e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return ym9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        ei6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // o7a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // c6a
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((o9c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // vqc
    public final int h0() {
        return ((mg9) this.b).F();
    }

    @Override // jm0
    public final int h1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vxb.p1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override // er9
    public final void i(int i) {
        ((pp9) this.b).r0(74, i);
    }

    @Override // gpc
    public final boolean j() {
        return ((d7a) this.b).W.i != null;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // o7a
    public final void k(boolean z, float f) {
        p0c p0cVar = (p0c) this.b;
        p0cVar.n1 = f;
        p0cVar.q1();
    }

    @Override // uo9
    public final boolean l() {
        pu9 pu9Var = (pu9) this.b;
        oq9 oq9Var = pu9Var.F;
        if (oq9Var == null || pu9Var.a == null) {
            return false;
        }
        return oq9Var.a.c5();
    }

    @Override // uo9
    public final void l1(Editable editable) {
        pu9 pu9Var = (pu9) this.b;
        wl0 wl0Var = pu9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = pu9Var.r.r2;
        }
        pu9Var.w();
        oq9 oq9Var = pu9Var.F;
        if (oq9Var == null || pu9Var.a == null) {
            return;
        }
        oq9Var.a();
    }

    @Override // e55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        un7 un7Var = (un7) this.b;
        if (!(un7Var.t != null)) {
            un7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = un7Var.getIntrinsicWidth();
        float intrinsicHeight = un7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((un7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // bb4
    public final wbc m0(int i, int i2) {
        wbc m0 = ((bb4) this.b).m0(i, i2);
        return i2 != 1 ? m0 : new g0a(m0);
    }

    @Override // zn9
    public final void m1() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null) {
                    gr9 gr9Var = ar9Var.a;
                    tp9 tp9Var = gr9Var.S3;
                    if (tp9Var != null) {
                        tp9Var.g();
                    }
                    gr9Var.q3.onContentChanged();
                    break;
                }
                break;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null) {
                    gr9 gr9Var2 = zq9Var.a;
                    tp9 tp9Var2 = gr9Var2.S3;
                    if (tp9Var2 != null) {
                        tp9Var2.g();
                    }
                    gr9Var2.q3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // er9
    public final void n() {
        pp9 pp9Var = (pp9) this.b;
        uq9 uq9Var = pp9Var.Q.w3;
        pp9Var.D0((uq9Var != null && uq9Var.w() && pp9Var.Q.L4()) ? 1 : 0, true);
        pp9Var.E0();
        pp9Var.C0();
    }

    @Override // zn9
    public final void n2() {
        switch (this.a) {
            case 8:
                ar9 ar9Var = ((pn9) this.b).P;
                if (ar9Var != null) {
                    ar9Var.a.d4();
                    break;
                }
                break;
            default:
                zq9 zq9Var = ((ds9) this.b).O;
                if (zq9Var != null) {
                    zq9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // er9
    public final void o() {
        pp9 pp9Var = (pp9) this.b;
        pp9Var.J0 = pp9Var.L0;
        pp9Var.A0(false, false);
        pp9Var.D0(2, true);
    }

    @Override // er9
    public final void onContentChanged() {
        pp9 pp9Var = (pp9) this.b;
        if (pp9Var.z0 != null) {
            boolean p3 = pp9Var.Q.p3();
            pp9Var.M0 = p3;
            pp9Var.z0.h(p3);
            pp9Var.z0.invalidate();
        }
        xk3 xk3Var = pp9Var.z0;
        if (xk3Var != null) {
            xk3Var.setLocked(pp9Var.k0());
        }
        Runnable runnable = pp9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override // zn9
    public final void p() {
        switch (this.a) {
            case 8:
                pn9 pn9Var = (pn9) this.b;
                ar9 ar9Var = pn9Var.P;
                if (ar9Var != null) {
                    ar9Var.a.a4(pn9Var.a);
                    break;
                }
                break;
            default:
                ds9 ds9Var = (ds9) this.b;
                zq9 zq9Var = ds9Var.O;
                if (zq9Var != null) {
                    zq9Var.a.a4(ds9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // o7a
    public final int p0() {
        return 0;
    }

    @Override // bua
    public final void q(boolean z) {
        switch (this.a) {
            case 19:
                g9b g9bVar = (g9b) this.b;
                on0 on0Var = g9bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                e75 e75Var = g9bVar.s;
                if (e75Var != null) {
                    e75Var.invalidate();
                    break;
                }
                break;
            default:
                nrb nrbVar = (nrb) this.b;
                on0 on0Var2 = nrbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                e75 e75Var2 = nrbVar.s;
                if (e75Var2 != null) {
                    e75Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // fna
    public final boolean q0() {
        ((StickersActivity) this.b).f0();
        return true;
    }

    @Override // l4a
    public final void s(int i) {
        nna nnaVar = (nna) this.b;
        qna qnaVar = nnaVar.L;
        nnaVar.s = i;
        if (nnaVar.w != i) {
            nnaVar.d.clear();
        }
        int i2 = nnaVar.K;
        if (nnaVar.b() != 0 || nnaVar.e.e() || nnaVar.J) {
            qnaVar.o2.b(i2);
        } else {
            qnaVar.H1.e(false, true);
        }
        nnaVar.f();
        int i3 = qna.P2;
        qnaVar.y0(true);
    }

    @Override // uo9
    public final boolean s0(vo9 vo9Var) {
        return false;
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    @Override // gpc
    public final void v(boolean z, float[] fArr) {
        ((d7a) this.b).W.d(z, fArr);
    }

    @Override // er9
    public final void w(wl0 wl0Var) {
        pp9 pp9Var = (pp9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(pp9Var)) {
            b32 b32Var = new b32(pp9Var.getParentActivity(), pp9Var, false, false, false, pp9Var.getResourceProvider());
            b32Var.d3 = new iuf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new bd8((Object) pp9Var, (Object) wl0Var, (Object) b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override // bb4
    public final void w0(u7a u7aVar) {
        ((bb4) this.b).w0(u7aVar);
    }

    @Override // c6a
    public final void y(ji3 ji3Var) {
        s9c s9cVar = ((o9c) this.b).w0;
        HashSet hashSet = s9c.s1;
        s9cVar.R0(ji3Var);
    }

    @Override // uo9
    public final void z(int i, int i2) {
        tp9 tp9Var;
        pu9 pu9Var = (pu9) this.b;
        oq9 oq9Var = pu9Var.F;
        if (oq9Var == null || pu9Var.a == null || (tp9Var = oq9Var.a.S3) == null) {
            return;
        }
        tp9Var.f(i, i2);
    }

    @Override // o7a
    public final void A() {
    }

    @Override // er9
    public final void u() {
    }

    @Override // uo9
    public final void v0() {
    }

    @Override // uo9
    public final void F1(vo9 vo9Var) {
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // er9
    public final void x(int i) {
    }

    @Override // er9
    public final void r(vo9 vo9Var, boolean z) {
    }

    public /* synthetic */ hx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public hx8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            oxa oxaVar = new oxa(view, (byte) 17);
            oxaVar.c = view;
            this.b = oxaVar;
            return;
        }
        this.b = new fv8(view, (byte) 17);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hx8(src srcVar, rrc rrcVar) {
        this(srcVar, rrcVar, v43.b);
        this.a = (byte) 26;
        srcVar.getClass();
    }

    public hx8(src srcVar, rrc rrcVar, x43 x43Var) {
        this.a = (byte) 26;
        srcVar.getClass();
        rrcVar.getClass();
        x43Var.getClass();
        this.b = new ym9(srcVar, rrcVar, x43Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public hx8(et4 et4Var) {
        this(et4Var.f(), et4Var.c(), et4Var.d());
        this.a = (byte) 26;
        et4Var.getClass();
    }
}
