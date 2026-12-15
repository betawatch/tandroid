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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kx8 implements jm0, d55, drc, co9, hr9, xo9, db4, npc, o4a, g55, eua, ina, mob, r7a, f6a, lg8 {
    public final /* synthetic */ byte a;
    public Object b;

    public kx8(byte b) {
        this.a = b;
        switch (b) {
            case 4:
                break;
            case 21:
                this.b = new utf((byte) 17);
                break;
            case 24:
                this.b = new SparseArray();
                break;
            default:
                this.b = new xi9((byte) 22);
                break;
        }
    }

    @Override // jm0
    public final int A0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return hp2.f(profileActivity.n2(), 352321535, xm0Var.a(xm0Var.d));
    }

    @Override // eua
    public final float B() {
        int h;
        switch (this.a) {
            case 19:
                h = oh0.h(((j9b) this.b).c0);
                break;
            default:
                h = oh0.h(((urb) this.b).c0);
                break;
        }
        return o40.d(9.66f, h, 0);
    }

    @Override // db4
    public final void C() {
        ((db4) this.b).C();
    }

    @Override // drc
    public final View C1(int i) {
        return ((pg9) this.b).q(i);
    }

    @Override // eua
    public final int D() {
        switch (this.a) {
            case 19:
                return ((j9b) this.b).d0;
            default:
                return ((urb) this.b).d0;
        }
    }

    @Override // hr9
    public final void E(ir9 ir9Var, View view) {
        tp9 tp9Var = (tp9) this.b;
        s06 K = s06.K(tp9Var, view);
        K.h0 = true;
        tp9Var.getParentActivity();
        tp9Var.getResourceProvider();
        tp9Var.y0 = wr9.b(K, tp9Var, ir9Var, false);
    }

    @Override // co9
    public final fwb E0() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null) {
                    return dr9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null) {
                    return cr9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // hr9
    public final void F() {
        tp9 tp9Var = (tp9) this.b;
        tp9Var.A0(false, true);
        int i = tp9Var.J0;
        tp9Var.D0(i != 2 ? i : 0, true);
    }

    @Override // hr9
    public final s06 G(View view) {
        return s06.K((tp9) this.b, view);
    }

    @Override // hr9
    public final void H() {
        tp9 tp9Var = (tp9) this.b;
        tp9Var.F0();
        yk3 yk3Var = tp9Var.z0;
        if (yk3Var == null) {
            return;
        }
        yk3Var.setLocked(tp9Var.k0());
    }

    @Override // xo9
    public final void I(yo9 yo9Var, int i, int i2) {
        rq9 rq9Var;
        fwb textSelectionHelper;
        su9 su9Var = (su9) this.b;
        if (su9Var.H || i == i2 || (rq9Var = su9Var.F) == null || (textSelectionHelper = rq9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == su9Var) {
            return;
        }
        su9Var.post(new q01((Object) this, (Object) yo9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // d55
    public final void J(float f, float f2, float f3, float f4, Canvas canvas) {
        n19 n19Var = (n19) this.b;
        RectF rectF = n19Var.q;
        h55 h55Var = n19Var.h;
        if (n19Var.b == null) {
            return;
        }
        h55Var.d(n19Var.f);
        rectF.set(f, f2, f3, f4);
        h55Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // hr9
    public final void K(gr9 gr9Var, View view) {
        tp9 tp9Var = (tp9) this.b;
        s06 K = s06.K(tp9Var, view);
        K.h0 = true;
        tp9Var.y0 = wr9.c(K, tp9Var, tp9Var.getParentActivity(), tp9Var.getResourceProvider(), gr9Var, false);
    }

    @Override // jm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jm0
    public final int K1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return cyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override // drc
    public final int L(View view) {
        return pg9.y(view) - ((ViewGroup.MarginLayoutParams) ((qg9) view.getLayoutParams())).topMargin;
    }

    @Override // co9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null && charSequence != null && charSequence.length() > 0) {
                    dr9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null && charSequence != null && charSequence.length() > 0) {
                    cr9Var.a.B4(charSequence.toString());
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

    @Override // lg8
    public final void N() {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            ((Activity) ((mo2) this.b).c).startActivityForResult(intent, 11);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // drc
    public final int O0() {
        pg9 pg9Var = (pg9) this.b;
        return pg9Var.n - pg9Var.B();
    }

    @Override // xo9
    public final boolean O1(boolean z) {
        return false;
    }

    public final boolean P() {
        phd phdVar = ((chd) this.b).d;
        return phdVar != null && phdVar.f();
    }

    @Override // co9
    public final ewb P0() {
        switch (this.a) {
            case 8:
                return (sn9) this.b;
            default:
                return (gs9) this.b;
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

    @Override // ina
    public final void S() {
        ((StickersActivity) this.b).f0();
    }

    @Override // o4a
    public final to6 S0() {
        return null;
    }

    @Override // o4a
    public final boolean T1(int i) {
        return i == ((qna) this.b).r;
    }

    @Override // xo9
    public final boolean U(yo9 yo9Var) {
        return false;
    }

    @Override // xo9
    public final void U0(CharSequence charSequence) {
        rq9 rq9Var = ((su9) this.b).F;
        if (rq9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        rq9Var.a.B4(charSequence.toString());
    }

    @Override // drc
    public final int U1(View view) {
        return pg9.v(view) + ((ViewGroup.MarginLayoutParams) ((qg9) view.getLayoutParams())).bottomMargin;
    }

    @Override // co9
    public final wl0 V0() {
        switch (this.a) {
            case 8:
                return ((sn9) this.b).a;
            default:
                return ((gs9) this.b).a;
        }
    }

    @Override // co9
    public final boolean Y0() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null && dr9Var.a.c5()) {
                    break;
                }
                break;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null && cr9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // hr9
    public final boolean a(float f) {
        tp9 tp9Var = (tp9) this.b;
        FrameLayout frameLayout = tp9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        tp9Var.A0(z, true);
        return z;
    }

    @Override // hr9
    public final void b(fv9 fv9Var, String str) {
        tp9 tp9Var = (tp9) this.b;
        x7c x7cVar = tp9Var.A0;
        if (x7cVar == null) {
            x7cVar = new x7c(new tn9(this, (byte) 2), tp9Var.getResourceProvider());
            tp9Var.A0 = x7cVar;
        }
        x7cVar.e(fv9Var, str);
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
    /* JADX WARN: Removed duplicated region for block: B:291:0x05c7 A[Catch: fj2 | is4 -> 0x0658, TryCatch #4 {fj2 | is4 -> 0x0658, blocks: (B:288:0x05ad, B:289:0x05c3, B:291:0x05c7, B:292:0x05ca, B:294:0x05ce, B:296:0x05d8, B:298:0x05de, B:303:0x05e3), top: B:287:0x05ad }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bn9 c(vj2 vj2Var) {
        tl4 tl4Var;
        tl4 tl4Var2;
        tl4 tl4Var3;
        float f;
        float f2;
        fk fkVar;
        float f3;
        float f4;
        float f5;
        byte b;
        fn9[] fn9VarArr;
        fj2 fj2Var;
        bl0 bl0Var;
        int i;
        qc3 qc3Var;
        int i2;
        yef yefVar;
        bn9 bn9Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        xi9 xi9Var = (xi9) this.b;
        bl0 bl0Var2 = (bl0) vj2Var.c;
        if (bl0Var2 == null) {
            bl0Var2 = ((v37) vj2Var.b).I();
            vj2Var.c = bl0Var2;
        }
        byte b2 = 1;
        pd3 pd3Var = new pd3(bl0Var2, b2);
        int i7 = 0;
        vl4 vl4Var = new vl4(bl0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) vl4Var.c;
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
                    if (!vl4.s(iArr)) {
                        byte b3 = b2;
                        i4 = i13;
                        iArr[0] = iArr[2];
                        iArr[b3] = iArr[i14];
                        iArr[2] = iArr[i4];
                        iArr[i14] = b3;
                        iArr[i4] = 0;
                    } else if (vl4Var.w(i12, i15, iArr)) {
                        if (vl4Var.a) {
                            z2 = vl4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > b2) {
                                int size = arrayList2.size();
                                int i17 = 0;
                                tl4 tl4Var4 = null;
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
                                    tl4 tl4Var5 = (tl4) obj;
                                    int i18 = size;
                                    if (tl4Var5.d >= 2) {
                                        if (tl4Var4 != null) {
                                            vl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(tl4Var4.a - tl4Var5.a) - Math.abs(tl4Var4.b - tl4Var5.b))) / 2;
                                            break;
                                        }
                                        tl4Var4 = tl4Var5;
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
            if (vl4.s(iArr) && vl4Var.w(i12, i9, iArr)) {
                int i20 = iArr[0];
                if (vl4Var.a) {
                    i10 = i20;
                    z2 = vl4Var.x();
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
            throw av7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((tl4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, vl4.e);
        tl4[] tl4VarArr = new tl4[3];
        int i21 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i22 = 2; i21 < arrayList2.size() - i22; i22 = 2) {
            tl4 tl4Var6 = (tl4) arrayList2.get(i21);
            float f6 = tl4Var6.c;
            i21++;
            int i23 = i21;
            while (i23 < arrayList2.size() - 1) {
                tl4 tl4Var7 = (tl4) arrayList2.get(i23);
                double K = vl4.K(tl4Var6, tl4Var7);
                i23++;
                for (int i24 = i23; i24 < arrayList2.size(); i24++) {
                    tl4 tl4Var8 = (tl4) arrayList2.get(i24);
                    if (tl4Var8.c <= 1.4f * f6) {
                        double K2 = vl4.K(tl4Var7, tl4Var8);
                        double K3 = vl4.K(tl4Var6, tl4Var8);
                        if (K < K2) {
                            if (K2 <= K3) {
                                K3 = K2;
                                K2 = K3;
                            } else if (K >= K3) {
                                d = K3;
                                K3 = K;
                                abs = Math.abs(K2 - (d * 2.0d)) + Math.abs(K2 - (K3 * 2.0d));
                                if (abs >= d2) {
                                    tl4VarArr[0] = tl4Var6;
                                    tl4VarArr[1] = tl4Var7;
                                    tl4VarArr[2] = tl4Var8;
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
            throw av7.a();
        }
        float a = fn9.a(tl4VarArr[0], tl4VarArr[1]);
        float a2 = fn9.a(tl4VarArr[1], tl4VarArr[2]);
        float a3 = fn9.a(tl4VarArr[0], tl4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            tl4Var = tl4VarArr[0];
            tl4Var2 = tl4VarArr[1];
            tl4Var3 = tl4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            tl4Var = tl4VarArr[2];
            tl4Var2 = tl4VarArr[0];
            tl4Var3 = tl4VarArr[1];
        } else {
            tl4Var = tl4VarArr[1];
            tl4Var2 = tl4VarArr[0];
            tl4Var3 = tl4VarArr[2];
        }
        float f7 = tl4Var.a;
        float f8 = tl4Var.b;
        if (d37.z(tl4Var2.a, f7, tl4Var3.b - f8, (tl4Var2.b - f8) * (tl4Var3.a - f7)) < 0.0f) {
            tl4 tl4Var9 = tl4Var3;
            tl4Var3 = tl4Var2;
            tl4Var2 = tl4Var9;
        }
        tl4VarArr[0] = tl4Var2;
        tl4VarArr[1] = tl4Var;
        tl4VarArr[2] = tl4Var3;
        float x = pd3Var.x(tl4Var, tl4Var3);
        float f9 = tl4Var.a;
        float f10 = tl4Var3.b;
        float f11 = tl4Var3.a;
        float x2 = pd3Var.x(tl4Var, tl4Var2);
        float f12 = tl4Var2.b;
        float f13 = tl4Var2.a;
        float f14 = (x2 + x) / 2.0f;
        if (f14 < 1.0f) {
            throw av7.a();
        }
        float a4 = fn9.a(tl4Var, tl4Var3) / f14;
        int i25 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = fn9.a(tl4Var, tl4Var2) / f14;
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
        int[] iArr2 = foc.e;
        if (i29 % 4 != 1) {
            throw is4.a();
        }
        try {
            foc c3 = foc.c((i29 - 17) / 4);
            int i30 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i30);
                int z3 = (int) io4.z(f15, f9, f17, f9);
                int z4 = (int) io4.z(f16, f8, f17, f8);
                f = f9;
                for (int i31 = 4; i31 <= 16; i31 <<= 1) {
                    try {
                        fkVar = pd3Var.y(f14, i31, z3, z4);
                        break;
                    } catch (av7 unused) {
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
            float f20 = tl4Var.a;
            float f21 = tl4Var.b;
            float f22 = tl4Var3.a;
            float f23 = tl4Var3.b;
            float f24 = tl4Var2.a;
            float f25 = tl4Var2.b;
            sf8 a6 = sf8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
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
            sf8 a7 = sf8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw av7.a();
            }
            bl0 bl0Var3 = new bl0(i29, i29);
            int i32 = i29 << 1;
            tl4 tl4Var10 = tl4Var;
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
                tl4 tl4Var11 = tl4Var2;
                int i38 = 0;
                while (i38 < i37) {
                    float f66 = fArr[i38];
                    int i39 = i38 + 1;
                    int i40 = i38;
                    float f67 = fArr[i39];
                    tl4 tl4Var12 = tl4Var3;
                    float f68 = zu2.f(f63, f67, f62 * f66, f64);
                    fArr[i40] = (((f51 * f67) + (f50 * f66)) + f52) / f68;
                    fArr[i39] = (((f67 * f57) + (f66 * f56)) + f58) / f68;
                    i38 = i40 + 2;
                    tl4Var3 = tl4Var12;
                }
                tl4 tl4Var13 = tl4Var3;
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
                        throw av7.a();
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
                        throw av7.a();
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
                        throw av7.a();
                    }
                }
                i33++;
                i29 = i34;
                tl4Var2 = tl4Var11;
                f63 = f69;
                tl4Var3 = tl4Var13;
            }
            tl4 tl4Var14 = tl4Var2;
            tl4 tl4Var15 = tl4Var3;
            if (fkVar2 == null) {
                b = 3;
                fn9VarArr = new fn9[]{tl4Var14, tl4Var10, tl4Var15};
            } else {
                b = 3;
                fn9VarArr = new fn9[]{tl4Var14, tl4Var10, tl4Var15, fkVar2};
            }
            fn9[] fn9VarArr2 = fn9VarArr;
            vl4 vl4Var2 = new vl4(bl0Var3, b);
            try {
                qc3Var = xi9Var.K(vl4Var2);
            } catch (fj2 e) {
                fj2Var = e;
                e = null;
                try {
                    vl4Var2.E();
                    vl4Var2.c = null;
                    vl4Var2.d = null;
                    vl4Var2.a = true;
                    vl4Var2.D();
                    vl4Var2.B();
                    bl0Var = (bl0) vl4Var2.b;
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
                    qc3 K4 = xi9Var.K(vl4Var2);
                    K4.e = new yef((byte) 24);
                    qc3Var = K4;
                    i2 = qc3Var.f;
                    yefVar = qc3Var.e;
                    if (yefVar != null) {
                    }
                    bn9Var = new bn9(qc3Var.a, fn9VarArr2);
                    arrayList = qc3Var.b;
                    if (arrayList != null) {
                    }
                    str = qc3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        bn9Var.y(en9.d, Integer.valueOf(i3));
                        bn9Var.y(en9.e, Integer.valueOf(i2));
                    }
                    bn9Var.y(en9.c, qc3Var.d);
                    bn9Var.y(en9.f, "]Q" + ((int) qc3Var.h));
                    return bn9Var;
                } catch (fj2 | is4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw fj2Var;
                }
            } catch (is4 e2) {
                e = e2;
                fj2Var = null;
                vl4Var2.E();
                vl4Var2.c = null;
                vl4Var2.d = null;
                vl4Var2.a = true;
                vl4Var2.D();
                vl4Var2.B();
                bl0Var = (bl0) vl4Var2.b;
                i = 0;
                while (i < bl0Var.a) {
                }
                qc3 K42 = xi9Var.K(vl4Var2);
                K42.e = new yef((byte) 24);
                qc3Var = K42;
                i2 = qc3Var.f;
                yefVar = qc3Var.e;
                if (yefVar != null) {
                }
                bn9Var = new bn9(qc3Var.a, fn9VarArr2);
                arrayList = qc3Var.b;
                if (arrayList != null) {
                }
                str = qc3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                bn9Var.y(en9.c, qc3Var.d);
                bn9Var.y(en9.f, "]Q" + ((int) qc3Var.h));
                return bn9Var;
            }
            i2 = qc3Var.f;
            yefVar = qc3Var.e;
            if (yefVar != null) {
                yefVar.getClass();
                if (fn9VarArr2.length >= 3) {
                    fn9 fn9Var = fn9VarArr2[0];
                    fn9VarArr2[0] = fn9VarArr2[2];
                    fn9VarArr2[2] = fn9Var;
                }
            }
            bn9Var = new bn9(qc3Var.a, fn9VarArr2);
            arrayList = qc3Var.b;
            if (arrayList != null) {
                bn9Var.y(en9.a, arrayList);
            }
            str = qc3Var.c;
            if (str != null) {
                bn9Var.y(en9.b, str);
            }
            if (i2 >= 0 && (i3 = qc3Var.g) >= 0) {
                bn9Var.y(en9.d, Integer.valueOf(i3));
                bn9Var.y(en9.e, Integer.valueOf(i2));
            }
            bn9Var.y(en9.c, qc3Var.d);
            bn9Var.y(en9.f, "]Q" + ((int) qc3Var.h));
            return bn9Var;
        } catch (IllegalArgumentException unused4) {
            throw is4.a();
        }
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // co9, xo9
    public final void d(yo9 yo9Var) {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null) {
                    jr9 jr9Var = dr9Var.a;
                    jr9Var.p4(yo9Var);
                    jr9Var.q3.r(yo9Var, true);
                    break;
                }
                break;
            case 9:
            default:
                rq9 rq9Var = ((su9) this.b).F;
                if (rq9Var != null) {
                    jr9 jr9Var2 = rq9Var.a;
                    jr9Var2.p4(yo9Var);
                    jr9Var2.q3.r(yo9Var, true);
                    break;
                }
                break;
            case 10:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null) {
                    jr9 jr9Var3 = cr9Var.a;
                    jr9Var3.p4(yo9Var);
                    jr9Var3.q3.r(yo9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // co9
    public final void d1(int i, int i2) {
        xp9 xp9Var;
        xp9 xp9Var2;
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null && (xp9Var = dr9Var.a.S3) != null) {
                    xp9Var.f(i, i2);
                    break;
                }
                break;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null && (xp9Var2 = cr9Var.a.S3) != null) {
                    xp9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // g55
    public final long e() {
        return ((xn7) this.b).i0;
    }

    @Override // lg8
    public final void f(ArrayList arrayList) {
        mo2 mo2Var = (mo2) this.b;
        try {
            if (arrayList.isEmpty()) {
                return;
            }
            pga pgaVar = (pga) arrayList.get(0);
            if (pgaVar.c != null) {
                mo2Var.f = new File(wf4.A(4), Utilities.b.nextInt() + ".jpg");
                Point e1 = bm.e1();
                Bitmap H = rt5.H(pgaVar.c, null, (float) e1.x, (float) e1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream((File) mo2Var.f));
                ((r6d) mo2Var.e).b((File) mo2Var.f, H, true);
            }
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    @Override // f6a
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((v9c) this.b).w0.finishPreviewFragment();
        }
    }

    public final wrc g(Class cls) {
        String str;
        String a;
        uk2 a2 = rh9.a(cls);
        bn9 bn9Var = (bn9) this.b;
        Map map = uk2.b;
        Class cls2 = a2.a;
        cls2.getClass();
        if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
            str = null;
        } else if (cls2.isArray()) {
            Class<?> componentType = cls2.getComponentType();
            str = (!componentType.isPrimitive() || (a = h7e.a(componentType.getName())) == null) ? null : a.concat("Array");
            if (str == null) {
                str = "kotlin.Array";
            }
        } else {
            String a3 = h7e.a(cls2.getName());
            str = a3 == null ? cls2.getCanonicalName() : a3;
        }
        if (str != null) {
            return bn9Var.t(a2, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
        }
        gi6.j("Local and anonymous classes can not be ViewModels");
        return null;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // r7a
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override // f6a
    public final void h(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((v9c) this.b).w0.movePreviewFragment(f);
        }
    }

    @Override // drc
    public final int h0() {
        return ((pg9) this.b).F();
    }

    @Override // jm0
    public final int h1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return cyb.p1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override // hr9
    public final void i(int i) {
        ((tp9) this.b).r0(74, i);
    }

    @Override // npc
    public final boolean j() {
        return ((g7a) this.b).W.i != null;
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    @Override // r7a
    public final void k(boolean z, float f) {
        w0c w0cVar = (w0c) this.b;
        w0cVar.n1 = f;
        w0cVar.q1();
    }

    @Override // xo9
    public final boolean l() {
        su9 su9Var = (su9) this.b;
        rq9 rq9Var = su9Var.F;
        if (rq9Var == null || su9Var.a == null) {
            return false;
        }
        return rq9Var.a.c5();
    }

    @Override // xo9
    public final void l1(Editable editable) {
        su9 su9Var = (su9) this.b;
        wl0 wl0Var = su9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = su9Var.r.r2;
        }
        su9Var.w();
        rq9 rq9Var = su9Var.F;
        if (rq9Var == null || su9Var.a == null) {
            return;
        }
        rq9Var.a();
    }

    @Override // g55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        xn7 xn7Var = (xn7) this.b;
        if (!(xn7Var.t != null)) {
            xn7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = xn7Var.getIntrinsicWidth();
        float intrinsicHeight = xn7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((xn7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // db4
    public final dcc m0(int i, int i2) {
        dcc m0 = ((db4) this.b).m0(i, i2);
        return i2 != 1 ? m0 : new j0a(m0);
    }

    @Override // co9
    public final void m1() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null) {
                    jr9 jr9Var = dr9Var.a;
                    xp9 xp9Var = jr9Var.S3;
                    if (xp9Var != null) {
                        xp9Var.g();
                    }
                    jr9Var.q3.onContentChanged();
                    break;
                }
                break;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null) {
                    jr9 jr9Var2 = cr9Var.a;
                    xp9 xp9Var2 = jr9Var2.S3;
                    if (xp9Var2 != null) {
                        xp9Var2.g();
                    }
                    jr9Var2.q3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // hr9
    public final void n() {
        tp9 tp9Var = (tp9) this.b;
        xq9 xq9Var = tp9Var.Q.w3;
        tp9Var.D0((xq9Var != null && xq9Var.w() && tp9Var.Q.L4()) ? 1 : 0, true);
        tp9Var.E0();
        tp9Var.C0();
    }

    @Override // co9
    public final void n2() {
        switch (this.a) {
            case 8:
                dr9 dr9Var = ((sn9) this.b).P;
                if (dr9Var != null) {
                    dr9Var.a.d4();
                    break;
                }
                break;
            default:
                cr9 cr9Var = ((gs9) this.b).O;
                if (cr9Var != null) {
                    cr9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // hr9
    public final void o() {
        tp9 tp9Var = (tp9) this.b;
        tp9Var.J0 = tp9Var.L0;
        tp9Var.A0(false, false);
        tp9Var.D0(2, true);
    }

    @Override // hr9
    public final void onContentChanged() {
        tp9 tp9Var = (tp9) this.b;
        if (tp9Var.z0 != null) {
            boolean p3 = tp9Var.Q.p3();
            tp9Var.M0 = p3;
            tp9Var.z0.h(p3);
            tp9Var.z0.invalidate();
        }
        yk3 yk3Var = tp9Var.z0;
        if (yk3Var != null) {
            yk3Var.setLocked(tp9Var.k0());
        }
        Runnable runnable = tp9Var.N0;
        bm.r(runnable);
        bm.g3(runnable, 1000L);
    }

    @Override // co9
    public final void p() {
        switch (this.a) {
            case 8:
                sn9 sn9Var = (sn9) this.b;
                dr9 dr9Var = sn9Var.P;
                if (dr9Var != null) {
                    dr9Var.a.a4(sn9Var.a);
                    break;
                }
                break;
            default:
                gs9 gs9Var = (gs9) this.b;
                cr9 cr9Var = gs9Var.O;
                if (cr9Var != null) {
                    cr9Var.a.a4(gs9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // r7a
    public final int p0() {
        return 0;
    }

    @Override // eua
    public final void q(boolean z) {
        switch (this.a) {
            case 19:
                j9b j9bVar = (j9b) this.b;
                on0 on0Var = j9bVar.Z;
                if (on0Var != null) {
                    on0Var.a(z, true);
                }
                g75 g75Var = j9bVar.s;
                if (g75Var != null) {
                    g75Var.invalidate();
                    break;
                }
                break;
            default:
                urb urbVar = (urb) this.b;
                on0 on0Var2 = urbVar.Z;
                if (on0Var2 != null) {
                    on0Var2.a(z, true);
                }
                g75 g75Var2 = urbVar.s;
                if (g75Var2 != null) {
                    g75Var2.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // ina
    public final boolean q0() {
        ((StickersActivity) this.b).f0();
        return true;
    }

    @Override // o4a
    public final void s(int i) {
        qna qnaVar = (qna) this.b;
        tna tnaVar = qnaVar.L;
        qnaVar.s = i;
        if (qnaVar.w != i) {
            qnaVar.d.clear();
        }
        int i2 = qnaVar.K;
        if (qnaVar.b() != 0 || qnaVar.e.e() || qnaVar.J) {
            tnaVar.o2.b(i2);
        } else {
            tnaVar.H1.e(false, true);
        }
        qnaVar.f();
        int i3 = tna.P2;
        tnaVar.y0(true);
    }

    @Override // xo9
    public final boolean s0(yo9 yo9Var) {
        return false;
    }

    @Override // o4a
    public final to6 u1() {
        return null;
    }

    @Override // npc
    public final void v(boolean z, float[] fArr) {
        ((g7a) this.b).W.d(z, fArr);
    }

    @Override // f6a
    public final void w(ki3 ki3Var) {
        z9c z9cVar = ((v9c) this.b).w0;
        HashSet hashSet = z9c.s1;
        z9cVar.R0(ki3Var);
    }

    @Override // db4
    public final void w0(x7a x7aVar) {
        ((db4) this.b).w0(x7aVar);
    }

    @Override // hr9
    public final void x(wl0 wl0Var) {
        tp9 tp9Var = (tp9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && bm.K1(tp9Var)) {
            b32 b32Var = new b32(tp9Var.getParentActivity(), tp9Var, false, false, false, tp9Var.getResourceProvider());
            b32Var.d3 = new suf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new ed8((Object) tp9Var, (Object) wl0Var, (Object) b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override // xo9
    public final void z(int i, int i2) {
        xp9 xp9Var;
        su9 su9Var = (su9) this.b;
        rq9 rq9Var = su9Var.F;
        if (rq9Var == null || su9Var.a == null || (xp9Var = rq9Var.a.S3) == null) {
            return;
        }
        xp9Var.f(i, i2);
    }

    @Override // r7a
    public final void A() {
    }

    @Override // hr9
    public final void u() {
    }

    @Override // xo9
    public final void v0() {
    }

    @Override // xo9
    public final void F1(yo9 yo9Var) {
    }

    @Override // o4a
    public final void l2(ArrayList arrayList) {
    }

    @Override // hr9
    public final void y(int i) {
    }

    @Override // hr9
    public final void r(yo9 yo9Var, boolean z) {
    }

    public /* synthetic */ kx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public kx8(View view) {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 30) {
            rxa rxaVar = new rxa(view, (byte) 17);
            rxaVar.c = view;
            this.b = rxaVar;
            return;
        }
        this.b = new iv8(view, (byte) 17);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kx8(asc ascVar, zrc zrcVar) {
        this(ascVar, zrcVar, v43.b);
        this.a = (byte) 26;
        ascVar.getClass();
    }

    public kx8(asc ascVar, zrc zrcVar, x43 x43Var) {
        this.a = (byte) 26;
        ascVar.getClass();
        zrcVar.getClass();
        x43Var.getClass();
        this.b = new bn9(ascVar, zrcVar, x43Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public kx8(gt4 gt4Var) {
        this(gt4Var.f(), gt4Var.c(), gt4Var.d());
        this.a = (byte) 26;
        gt4Var.getClass();
    }
}
