// default package

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class kf8 implements pc1, jva, q7, ro8, j0d, chd, zm0, t95, o1d, cv9, iy9, xv9, re4, vzc, hca, w95, b2b, rwb {
    public final /* synthetic */ byte a;
    public Object b;

    public kf8(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new HashMap();
                break;
            case 10:
                this.b = new sud((byte) 25);
                break;
            case 11:
                break;
            case 22:
                this.b = new HashSet();
                break;
            case 29:
                this.b = new jsf((byte) 18);
                break;
            default:
                this.b = new Paint();
                break;
        }
    }

    @Override // w95
    public final void A(int i, int i2, float f, float f2, Matrix matrix) {
        rt7 rt7Var = (rt7) this.b;
        if (!(rt7Var.t != null)) {
            rt7Var.e(i, i2, 0.0f, f, f2, matrix);
            return;
        }
        float intrinsicWidth = rt7Var.getIntrinsicWidth();
        float intrinsicHeight = rt7Var.getIntrinsicHeight();
        float max = Math.max(f / intrinsicWidth, f2 / intrinsicHeight);
        float f3 = intrinsicHeight * max;
        float f4 = (f2 - f3) / 2.0f;
        ((rt7) this.b).e(i, i2, f4, intrinsicWidth * max, f4 + f3, matrix);
    }

    @Override // hca
    public final cu6 A0() {
        return null;
    }

    @Override // cv9
    public final void A1() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null) {
                    ky9 ky9Var = ey9Var.a;
                    xw9 xw9Var = ky9Var.V3;
                    if (xw9Var != null) {
                        xw9Var.g();
                    }
                    ky9Var.t3.onContentChanged();
                    break;
                }
                break;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null) {
                    ky9 ky9Var2 = dy9Var.a;
                    xw9 xw9Var2 = ky9Var2.V3;
                    if (xw9Var2 != null) {
                        xw9Var2.g();
                    }
                    ky9Var2.t3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // vzc
    public final void B(boolean z, float[] fArr) {
        ((zea) this.b).a0.d(z, fArr);
    }

    @Override // hca
    public final boolean B1(int i) {
        return i == ((qva) this.b).r;
    }

    @Override // zm0
    public final int C1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return j6c.p1(profileActivity.u2(), nn0Var.a(nn0Var.b));
    }

    @Override // iy9
    public final void D(mm0 mm0Var) {
        tw9 tw9Var = (tw9) this.b;
        if (mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockMap) && cm.K1(tw9Var)) {
            d42 d42Var = new d42(tw9Var.getParentActivity(), tw9Var, false, false, false, tw9Var.getResourceProvider());
            d42Var.g3 = new e4g((byte) 25);
            d42Var.T0 = true;
            d42Var.E2.setVisibility(8);
            d42Var.y4 = new xj8((Object) tw9Var, (Object) mm0Var, (Object) d42Var, (byte) 6);
            d42Var.u0();
            d42Var.show();
        }
    }

    @Override // re4
    public final void E0() {
        ((re4) this.b).E0();
    }

    @Override // xv9
    public final void F(yv9 yv9Var, int i, int i2) {
        rx9 rx9Var;
        k4c textSelectionHelper;
        t1a t1aVar = (t1a) this.b;
        if (t1aVar.K || i == i2 || (rx9Var = t1aVar.I) == null || (textSelectionHelper = rx9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == t1aVar) {
            return;
        }
        t1aVar.post(new g11((Object) this, (Object) yv9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // cv9
    public final k4c F0() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null) {
                    return ey9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null) {
                    return dy9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // o1d
    public final int G(View view) {
        return nn9.y(view) - ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).topMargin;
    }

    @Override // zm0
    public final int G0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return lq2.f(profileActivity.u2(), 352321535, nn0Var.a(nn0Var.d));
    }

    @Override // b2b
    public final float H() {
        return y40.d(9.66f, zh0.h(((fhb) this.b).f0), 0);
    }

    @Override // b2b
    public final int I() {
        return ((fhb) this.b).g0;
    }

    @Override // re4
    public final rkc I1(int i, int i2) {
        rkc I1 = ((re4) this.b).I1(i, i2);
        return i2 != 1 ? I1 : new y7a(I1);
    }

    @Override // iy9
    public final void J(jy9 jy9Var, View view) {
        tw9 tw9Var = (tw9) this.b;
        y56 K = y56.K(tw9Var, view);
        K.h0 = true;
        tw9Var.getParentActivity();
        tw9Var.getResourceProvider();
        tw9Var.B0 = xy9.b(K, tw9Var, jy9Var, false);
    }

    @Override // zm0
    public final float J0() {
        return -1.0f;
    }

    @Override // iy9
    public final void K() {
        tw9 tw9Var = (tw9) this.b;
        tw9Var.H0(false, true);
        int i = tw9Var.M0;
        tw9Var.K0(i != 2 ? i : 0, true);
    }

    @Override // zm0
    public final float K0() {
        return -1.0f;
    }

    @Override // jva
    public final void L() {
        switch (this.a) {
            case 1:
                break;
            default:
                ((StickersActivity) this.b).l0();
                break;
        }
    }

    @Override // o1d
    public final View L1(int i) {
        return ((nn9) this.b).q(i);
    }

    @Override // pc1
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override // xv9
    public final boolean N(yv9 yv9Var) {
        return false;
    }

    @Override // cv9
    public final void N0(CharSequence charSequence) {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null && charSequence != null && charSequence.length() > 0) {
                    ey9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null && charSequence != null && charSequence.length() > 0) {
                    dy9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // xv9
    public final boolean N1(boolean z) {
        return false;
    }

    @Override // zm0
    public final int O() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return lq2.f(profileActivity.u2(), 553648127, nn0Var.a(nn0Var.c));
    }

    @Override // pc1
    public final String O0() {
        return null;
    }

    public final void P() {
        HashMap hashMap = (HashMap) this.b;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            cm.r((Runnable) ((Map.Entry) it.next()).getValue());
        }
        hashMap.clear();
    }

    @Override // iy9
    public final y56 Q(View view) {
        return y56.K((tw9) this.b, view);
    }

    @Override // iy9
    public final void R() {
        tw9 tw9Var = (tw9) this.b;
        tw9Var.M0();
        ln3 ln3Var = tw9Var.C0;
        if (ln3Var == null) {
            return;
        }
        ln3Var.setLocked(tw9Var.q0());
    }

    @Override // iy9
    public final void S(hy9 hy9Var, View view) {
        tw9 tw9Var = (tw9) this.b;
        y56 K = y56.K(tw9Var, view);
        K.h0 = true;
        tw9Var.B0 = xy9.c(K, tw9Var, tw9Var.getParentActivity(), tw9Var.getResourceProvider(), hy9Var, false);
    }

    @Override // re4
    public final void S1(sfa sfaVar) {
        ((re4) this.b).S1(sfaVar);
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
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: fw4 | ik2 -> 0x0651, TryCatch #0 {fw4 | ik2 -> 0x0651, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e29 T(yk2 yk2Var) {
        np4 np4Var;
        np4 np4Var2;
        np4 np4Var3;
        float f;
        float f2;
        gk gkVar;
        float f3;
        float f4;
        float f5;
        byte b;
        gu9[] gu9VarArr;
        ik2 ik2Var;
        fw4 e;
        ml0 ml0Var;
        int i;
        ae3 ae3Var;
        int i2;
        ewe eweVar;
        e29 e29Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        sud sudVar = (sud) this.b;
        ml0 ml0Var2 = (ml0) yk2Var.c;
        if (ml0Var2 == null) {
            ml0Var2 = ((p97) yk2Var.b).I();
            yk2Var.c = ml0Var2;
        }
        ah3 ah3Var = new ah3(ml0Var2);
        int i7 = 0;
        pp4 pp4Var = new pp4(ml0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) pp4Var.c;
        int i8 = ml0Var2.b;
        int i9 = ml0Var2.a;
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
                if (ml0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!pp4.o(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (pp4Var.u(i12, i16, iArr)) {
                        if (pp4Var.a) {
                            z2 = pp4Var.v();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                np4 np4Var4 = null;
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
                                    np4 np4Var5 = (np4) obj;
                                    int i20 = size;
                                    if (np4Var5.d >= 2) {
                                        if (np4Var4 != null) {
                                            pp4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(np4Var4.a - np4Var5.a) - Math.abs(np4Var4.b - np4Var5.b))) / 2;
                                            break;
                                        }
                                        np4Var4 = np4Var5;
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
            if (pp4.o(iArr) && pp4Var.u(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (pp4Var.a) {
                    z2 = pp4Var.v();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw d18.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((np4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, pp4.e);
        np4[] np4VarArr = new np4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            np4 np4Var6 = (np4) arrayList2.get(i22);
            float f6 = np4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                np4 np4Var7 = (np4) arrayList2.get(i24);
                double H = pp4.H(np4Var6, np4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    np4 np4Var8 = (np4) arrayList2.get(i25);
                    if (np4Var8.c <= 1.4f * f6) {
                        double H2 = pp4.H(np4Var7, np4Var8);
                        double H3 = pp4.H(np4Var6, np4Var8);
                        if (H < H2) {
                            if (H2 <= H3) {
                                H3 = H2;
                                H2 = H3;
                            } else if (H >= H3) {
                                d = H3;
                                H3 = H;
                                abs = Math.abs(H2 - (d * 2.0d)) + Math.abs(H2 - (H3 * 2.0d));
                                if (abs >= d2) {
                                    np4VarArr[0] = np4Var6;
                                    np4VarArr[1] = np4Var7;
                                    np4VarArr[2] = np4Var8;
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
            throw d18.a();
        }
        float a = gu9.a(np4VarArr[0], np4VarArr[1]);
        float a2 = gu9.a(np4VarArr[1], np4VarArr[2]);
        float a3 = gu9.a(np4VarArr[0], np4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            np4Var = np4VarArr[0];
            np4Var2 = np4VarArr[1];
            np4Var3 = np4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            np4Var = np4VarArr[2];
            np4Var2 = np4VarArr[0];
            np4Var3 = np4VarArr[1];
        } else {
            np4Var = np4VarArr[1];
            np4Var2 = np4VarArr[0];
            np4Var3 = np4VarArr[2];
        }
        float f7 = np4Var.a;
        float f8 = np4Var.b;
        if (le9.e(np4Var2.a, f7, np4Var3.b - f8, (np4Var2.b - f8) * (np4Var3.a - f7)) < 0.0f) {
            np4 np4Var9 = np4Var3;
            np4Var3 = np4Var2;
            np4Var2 = np4Var9;
        }
        np4VarArr[0] = np4Var2;
        np4VarArr[1] = np4Var;
        np4VarArr[2] = np4Var3;
        float A0 = ah3Var.A0(np4Var, np4Var3);
        float f9 = np4Var.a;
        float f10 = np4Var3.b;
        float f11 = np4Var3.a;
        float A02 = ah3Var.A0(np4Var, np4Var2);
        float f12 = np4Var2.b;
        float f13 = np4Var2.a;
        float f14 = (A02 + A0) / 2.0f;
        if (f14 < 1.0f) {
            throw d18.a();
        }
        float a4 = gu9.a(np4Var, np4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = gu9.a(np4Var, np4Var2) / f14;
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
        int[] iArr2 = jxc.e;
        if (i30 % 4 != 1) {
            throw fw4.a();
        }
        try {
            jxc c3 = jxc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int z3 = (int) nk4.z(f15, f9, f17, f9);
                int z4 = (int) nk4.z(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        gkVar = ah3Var.C0(f14, i32, z3, z4);
                        break;
                    } catch (d18 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            gkVar = null;
            float f18 = i30 - 3.5f;
            if (gkVar != null) {
                f3 = gkVar.a;
                f4 = gkVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = np4Var.a;
            float f21 = np4Var.b;
            float f22 = np4Var3.a;
            float f23 = np4Var3.b;
            float f24 = np4Var2.a;
            float f25 = np4Var2.b;
            lm8 a6 = lm8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            gk gkVar2 = gkVar;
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
            lm8 a7 = lm8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw d18.a();
            }
            ml0 ml0Var3 = new ml0(i30, i30);
            int i33 = i30 << 1;
            np4 np4Var10 = np4Var;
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
                np4 np4Var11 = np4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    np4 np4Var12 = np4Var3;
                    float i42 = xv2.i(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / i42;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / i42;
                    i39 = i41 + 2;
                    np4Var3 = np4Var12;
                }
                np4 np4Var13 = np4Var3;
                int i43 = ml0Var2.b;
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
                        throw d18.a();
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
                        throw d18.a();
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
                        if (ml0Var2.b((int) fArr[i55], (int) fArr[i55 + 1])) {
                            ml0Var3.c(i55 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw d18.a();
                    }
                }
                i34++;
                i30 = i35;
                np4Var2 = np4Var11;
                f63 = f68;
                np4Var3 = np4Var13;
            }
            np4 np4Var14 = np4Var2;
            np4 np4Var15 = np4Var3;
            if (gkVar2 == null) {
                b = 3;
                gu9VarArr = new gu9[]{np4Var14, np4Var10, np4Var15};
            } else {
                b = 3;
                gu9VarArr = new gu9[]{np4Var14, np4Var10, np4Var15, gkVar2};
            }
            gu9[] gu9VarArr2 = gu9VarArr;
            pp4 pp4Var2 = new pp4(ml0Var3, b);
            try {
                ae3Var = sudVar.w(pp4Var2);
            } catch (fw4 e2) {
                e = e2;
                ik2Var = null;
                try {
                    pp4Var2.B();
                    pp4Var2.c = null;
                    pp4Var2.d = null;
                    pp4Var2.a = true;
                    pp4Var2.A();
                    pp4Var2.z();
                    ml0Var = (ml0) pp4Var2.b;
                    i = 0;
                    while (i < ml0Var.a) {
                        int i56 = i + 1;
                        for (int i57 = i56; i57 < ml0Var.b; i57++) {
                            if (ml0Var.b(i, i57) != ml0Var.b(i57, i)) {
                                ml0Var.a(i57, i);
                                ml0Var.a(i, i57);
                            }
                        }
                        i = i56;
                    }
                    ae3 w = sudVar.w(pp4Var2);
                    w.e = new ewe();
                    ae3Var = w;
                    i2 = ae3Var.f;
                    eweVar = ae3Var.e;
                    if (eweVar != null) {
                    }
                    e29Var = new e29(ae3Var.a, gu9VarArr2);
                    arrayList = ae3Var.b;
                    if (arrayList != null) {
                    }
                    str = ae3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        e29Var.W(fu9.d, Integer.valueOf(i3));
                        e29Var.W(fu9.e, Integer.valueOf(i2));
                    }
                    e29Var.W(fu9.c, ae3Var.d);
                    e29Var.W(fu9.f, "]Q" + ((int) ae3Var.h));
                    return e29Var;
                } catch (fw4 | ik2 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ik2Var;
                }
            } catch (ik2 e3) {
                ik2Var = e3;
                e = null;
                pp4Var2.B();
                pp4Var2.c = null;
                pp4Var2.d = null;
                pp4Var2.a = true;
                pp4Var2.A();
                pp4Var2.z();
                ml0Var = (ml0) pp4Var2.b;
                i = 0;
                while (i < ml0Var.a) {
                }
                ae3 w2 = sudVar.w(pp4Var2);
                w2.e = new ewe();
                ae3Var = w2;
                i2 = ae3Var.f;
                eweVar = ae3Var.e;
                if (eweVar != null) {
                }
                e29Var = new e29(ae3Var.a, gu9VarArr2);
                arrayList = ae3Var.b;
                if (arrayList != null) {
                }
                str = ae3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                e29Var.W(fu9.c, ae3Var.d);
                e29Var.W(fu9.f, "]Q" + ((int) ae3Var.h));
                return e29Var;
            }
            i2 = ae3Var.f;
            eweVar = ae3Var.e;
            if (eweVar != null) {
                eweVar.getClass();
                if (gu9VarArr2.length >= 3) {
                    gu9 gu9Var = gu9VarArr2[0];
                    gu9VarArr2[0] = gu9VarArr2[2];
                    gu9VarArr2[2] = gu9Var;
                }
            }
            e29Var = new e29(ae3Var.a, gu9VarArr2);
            arrayList = ae3Var.b;
            if (arrayList != null) {
                e29Var.W(fu9.a, arrayList);
            }
            str = ae3Var.c;
            if (str != null) {
                e29Var.W(fu9.b, str);
            }
            if (i2 >= 0 && (i3 = ae3Var.g) >= 0) {
                e29Var.W(fu9.d, Integer.valueOf(i3));
                e29Var.W(fu9.e, Integer.valueOf(i2));
            }
            e29Var.W(fu9.c, ae3Var.d);
            e29Var.W(fu9.f, "]Q" + ((int) ae3Var.h));
            return e29Var;
        } catch (IllegalArgumentException unused4) {
            throw fw4.a();
        }
    }

    @Override // o1d
    public final int T1(View view) {
        return nn9.v(view) + ((ViewGroup.MarginLayoutParams) ((on9) view.getLayoutParams())).bottomMargin;
    }

    @Override // q7
    public final void U() {
        so8 so8Var = (so8) this.b;
        so8Var.U.setText(on6.M0(so8Var.c0 ? 2131744944 : 2131744943, null));
        so8Var.U.setIcon(so8Var.c0 ? R.drawable.msg_media : R.drawable.msg_list);
    }

    @Override // o1d
    public final int V0() {
        nn9 nn9Var = (nn9) this.b;
        return nn9Var.n - nn9Var.B();
    }

    public final void W(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.u(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // cv9
    public final j4c X0() {
        switch (this.a) {
            case 15:
                return (tu9) this.b;
            default:
                return (hz9) this.b;
        }
    }

    @Override // xv9
    public final void Z0(CharSequence charSequence) {
        rx9 rx9Var = ((t1a) this.b).I;
        if (rx9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        rx9Var.a.B4(charSequence.toString());
    }

    @Override // cv9
    public final void Z1() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null) {
                    ey9Var.a.d4();
                    break;
                }
                break;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null) {
                    dy9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // cv9
    public final void a(yv9 yv9Var) {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null) {
                    ky9 ky9Var = ey9Var.a;
                    ky9Var.p4(yv9Var);
                    ky9Var.t3.x(yv9Var, true);
                    break;
                }
                break;
            case 16:
            default:
                rx9 rx9Var = ((t1a) this.b).I;
                if (rx9Var != null) {
                    ky9 ky9Var2 = rx9Var.a;
                    ky9Var2.p4(yv9Var);
                    ky9Var2.t3.x(yv9Var, true);
                    break;
                }
                break;
            case 17:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null) {
                    ky9 ky9Var3 = dy9Var.a;
                    ky9Var3.p4(yv9Var);
                    ky9Var3.t3.x(yv9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // iy9
    public final boolean b(float f) {
        tw9 tw9Var = (tw9) this.b;
        FrameLayout frameLayout = tw9Var.z0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        tw9Var.H0(z, true);
        return z;
    }

    @Override // cv9
    public final mm0 b1() {
        switch (this.a) {
            case 15:
                return ((tu9) this.b).a;
            default:
                return ((hz9) this.b).a;
        }
    }

    @Override // ro8
    public final void c() {
        ap8 ap8Var = (ap8) this.b;
        ap8Var.a.j0();
        ap8Var.b.j0();
    }

    @Override // hca
    public final cu6 c1() {
        return null;
    }

    @Override // iy9
    public final void d(g2a g2aVar, String str) {
        tw9 tw9Var = (tw9) this.b;
        igc igcVar = tw9Var.D0;
        if (igcVar == null) {
            igcVar = new igc(new dp9((Object) this, (byte) 4), tw9Var.getResourceProvider());
            tw9Var.D0 = igcVar;
        }
        igcVar.e(g2aVar, str);
    }

    @Override // j0d
    public final void e(float f) {
        yr8 yr8Var;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        if (photoViewer.J2 != null || ((yr8Var = photoViewer.j0) != null && yr8Var.y)) {
            if (!photoViewer.L8 && photoViewer.b8.getVisibility() == 0) {
                f = ((photoViewer.c8.getRightProgress() - photoViewer.c8.getLeftProgress()) * f) + photoViewer.c8.getLeftProgress();
            }
            if (photoViewer.y0() == -9223372036854775807L) {
                photoViewer.d3 = f;
            } else {
                photoViewer.C1((int) (f * r0));
            }
            photoViewer.l2(false);
            photoViewer.x3 = false;
        }
    }

    @Override // cv9
    public final boolean e1() {
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null && ey9Var.a.c5()) {
                    break;
                }
                break;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null && dy9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // vzc
    public final boolean f() {
        return ((zea) this.b).a0.i != null;
    }

    @Override // j0d
    public final void g(float f) {
        jr8 jr8Var;
        jr8 jr8Var2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        yr8 yr8Var = photoViewer.j0;
        if (yr8Var != null && yr8Var.y && (jr8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - k0d.S;
            jr8Var2.R = yr8Var;
            if (jr8Var2.d0 != 0) {
                jr8Var2.d0 = 0L;
                jr8Var2.j0 = null;
                jr8Var2.i0 = null;
                jr8Var2.h0 = null;
                jr8Var2.b(-1);
            }
            if (i != 0) {
                jr8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (jr8Var2.n != i2) {
                    jr8Var2.n = i2;
                }
            }
            jr8Var2.H = cm.h0((int) (((long) (yr8Var.getVideoDuration() * f)) / 1000), false, false);
            jr8Var2.I = (int) Math.ceil(jr8Var2.J.measureText(r0));
            jr8Var2.invalidate();
            if (jr8Var2.f != null) {
                Utilities.e.a(jr8Var2.f);
            }
            double videoDuration = (f * yr8Var.getVideoDuration()) / 1000.0d;
            jr8Var2.S = videoDuration;
            String b = yr8Var.b((int) videoDuration);
            if (b != null) {
                jr8Var2.U.d0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (jr8Var = photoViewer.v3) != null) {
            jr8Var.e(photoViewer.V4, f, photoViewer.t3.h - k0d.S);
        }
        ((PhotoViewer) this.b).l2(true);
        ((PhotoViewer) this.b).R2();
    }

    @Override // w95
    public final long h() {
        return ((rt7) this.b).i0;
    }

    @Override // ro8
    public final void i(String str) {
        ((ap8) this.b).t0(str);
    }

    @Override // o1d
    public final int i0() {
        return ((nn9) this.b).F();
    }

    @Override // zm0
    public final int j() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        nn0 nn0Var = profileActivity.d6;
        return j6c.p1(profileActivity.u2(), nn0Var.a(nn0Var.e));
    }

    public final void k(hp9 hp9Var) {
        for (int i = 0; i < hp9Var.d; i++) {
            ((HashSet) this.b).add(new mqa(((Integer) hp9Var.get(i)).intValue()));
        }
    }

    @Override // xv9
    public final boolean l() {
        t1a t1aVar = (t1a) this.b;
        rx9 rx9Var = t1aVar.I;
        if (rx9Var == null || t1aVar.a == null) {
            return false;
        }
        return rx9Var.a.c5();
    }

    @Override // iy9
    public final void m(int i) {
        ((tw9) this.b).x0(74, i);
    }

    @Override // cv9
    public final void m1(int i, int i2) {
        xw9 xw9Var;
        xw9 xw9Var2;
        switch (this.a) {
            case 15:
                ey9 ey9Var = ((tu9) this.b).S;
                if (ey9Var != null && (xw9Var = ey9Var.a.V3) != null) {
                    xw9Var.f(i, i2);
                    break;
                }
                break;
            default:
                dy9 dy9Var = ((hz9) this.b).R;
                if (dy9Var != null && (xw9Var2 = dy9Var.a.V3) != null) {
                    xw9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // iy9
    public final void n() {
        tw9 tw9Var = (tw9) this.b;
        xx9 xx9Var = tw9Var.T.z3;
        tw9Var.K0((xx9Var != null && xx9Var.w() && tw9Var.T.L4()) ? 1 : 0, true);
        tw9Var.L0();
        tw9Var.J0();
    }

    @Override // zm0
    public final float n1() {
        return 0.0f;
    }

    @Override // hca
    public final void o(int i) {
        qva qvaVar = (qva) this.b;
        tva tvaVar = qvaVar.O;
        qvaVar.s = i;
        if (qvaVar.w != i) {
            qvaVar.d.clear();
        }
        int i2 = qvaVar.N;
        if (qvaVar.b() != 0 || qvaVar.e.e() || qvaVar.M) {
            tvaVar.r2.b(i2);
        } else {
            tvaVar.K1.e(false, true);
        }
        qvaVar.f();
        int i3 = tva.S2;
        tvaVar.x0(true);
    }

    @Override // zm0
    public final int o1() {
        return 0;
    }

    @Override // iy9
    public final void onContentChanged() {
        tw9 tw9Var = (tw9) this.b;
        if (tw9Var.C0 != null) {
            boolean p3 = tw9Var.T.p3();
            tw9Var.P0 = p3;
            tw9Var.C0.h(p3);
            tw9Var.C0.invalidate();
        }
        ln3 ln3Var = tw9Var.C0;
        if (ln3Var != null) {
            ln3Var.setLocked(tw9Var.q0());
        }
        Runnable runnable = tw9Var.Q0;
        cm.r(runnable);
        cm.g3(runnable, 1000L);
    }

    @Override // b2b
    public final void p(boolean z) {
        fhb fhbVar = (fhb) this.b;
        fo0 fo0Var = fhbVar.c0;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
        xb5 xb5Var = fhbVar.s;
        if (xb5Var != null) {
            xb5Var.invalidate();
        }
    }

    @Override // cv9
    public final void q() {
        switch (this.a) {
            case 15:
                tu9 tu9Var = (tu9) this.b;
                ey9 ey9Var = tu9Var.S;
                if (ey9Var != null) {
                    ey9Var.a.a4(tu9Var.a);
                    break;
                }
                break;
            default:
                hz9 hz9Var = (hz9) this.b;
                dy9 dy9Var = hz9Var.R;
                if (dy9Var != null) {
                    dy9Var.a.a4(hz9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // iy9
    public final void r() {
        tw9 tw9Var = (tw9) this.b;
        tw9Var.M0 = tw9Var.O0;
        tw9Var.H0(false, false);
        tw9Var.K0(2, true);
    }

    @Override // jva
    public final boolean r0() {
        switch (this.a) {
            case 1:
                ((xl8) this.b).C0();
                break;
            default:
                ((StickersActivity) this.b).l0();
                break;
        }
        return true;
    }

    @Override // t95
    public final void t(float f, float f2, float f3, float f4, Canvas canvas) {
        i89 i89Var = (i89) this.b;
        RectF rectF = i89Var.q;
        x95 x95Var = i89Var.h;
        if (i89Var.b == null) {
            return;
        }
        x95Var.d(i89Var.f);
        rectF.set(f, f2, f3, f4);
        x95Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override // xv9
    public final void u(int i, int i2) {
        xw9 xw9Var;
        t1a t1aVar = (t1a) this.b;
        rx9 rx9Var = t1aVar.I;
        if (rx9Var == null || t1aVar.a == null || (xw9Var = rx9Var.a.V3) == null) {
            return;
        }
        xw9Var.f(i, i2);
    }

    @Override // chd
    public final void v(Canvas canvas, qgd qgdVar) {
        Paint paint = (Paint) this.b;
        paint.setColor(qgdVar.j);
        paint.setAlpha(qgdVar.a);
        canvas.drawRect(qgdVar.b, paint);
    }

    @Override // xv9
    public final boolean w0(yv9 yv9Var) {
        return false;
    }

    @Override // xv9
    public final void w1(Editable editable) {
        t1a t1aVar = (t1a) this.b;
        mm0 mm0Var = t1aVar.a;
        if (mm0Var != null) {
            mm0Var.s = true;
            mm0Var.r = t1aVar.r.u2;
        }
        t1aVar.w();
        rx9 rx9Var = t1aVar.I;
        if (rx9Var == null || t1aVar.a == null) {
            return;
        }
        rx9Var.a();
    }

    @Override // pc1
    public final void x1(pu7 pu7Var) {
        lg8 lg8Var = (lg8) this.b;
        if (!TextUtils.isEmpty(pu7Var.b)) {
            lg8Var.c0[0].setText(pu7Var.b);
        }
        if (!TextUtils.isEmpty(pu7Var.d)) {
            lg8Var.c0[1].setText(pu7Var.d);
        }
        if (!TextUtils.isEmpty(pu7Var.c)) {
            lg8Var.c0[2].setText(pu7Var.c);
        }
        int i = pu7Var.n;
        if (i != 0) {
            if (i == 1) {
                lg8Var.x = "male";
                lg8Var.c0[4].setText(on6.M0(2131747114, null));
            } else if (i == 2) {
                lg8Var.x = "female";
                lg8Var.c0[4].setText(on6.M0(2131747175, null));
            }
        }
        if (!TextUtils.isEmpty(pu7Var.m)) {
            String str = pu7Var.m;
            lg8Var.s = str;
            String str2 = (String) lg8Var.c1.get(str);
            if (str2 != null) {
                lg8Var.c0[5].setText(str2);
            }
        }
        if (!TextUtils.isEmpty(pu7Var.l)) {
            String str3 = pu7Var.l;
            lg8Var.w = str3;
            String str4 = (String) lg8Var.c1.get(str3);
            if (str4 != null) {
                lg8Var.c0[6].setText(str4);
            }
        }
        int i2 = pu7Var.k;
        if (i2 <= 0 || pu7Var.j <= 0 || pu7Var.i <= 0) {
            return;
        }
        lg8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i2), Integer.valueOf(pu7Var.j), Integer.valueOf(pu7Var.i)));
    }

    public final void z(Runnable runnable) {
        Runnable runnable2 = (Runnable) ((HashMap) this.b).remove(runnable);
        if (runnable2 != null) {
            cm.r(runnable2);
        }
    }

    @Override // zm0
    public final int z0() {
        return 0;
    }

    private final void V() {
    }

    @Override // pc1
    public final void onDismiss() {
    }

    @Override // q7
    public final void w() {
    }

    @Override // xv9
    public final void x0() {
    }

    @Override // iy9
    public final void y() {
    }

    @Override // pc1
    public final void C(String str) {
    }

    @Override // iy9
    public final void E(int i) {
    }

    @Override // xv9
    public final void F1(yv9 yv9Var) {
    }

    @Override // hca
    public final void V1(ArrayList arrayList) {
    }

    @Override // iy9
    public final void x(yv9 yv9Var, boolean z) {
    }

    public /* synthetic */ kf8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public kf8(View view) {
        this.a = (byte) 26;
        if (Build.VERSION.SDK_INT >= 30) {
            q5b q5bVar = new q5b(view, (byte) 19);
            q5bVar.c = view;
            this.b = q5bVar;
            return;
        }
        this.b = new it8(view, (byte) 19);
    }
}
