// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tf8 implements h63, ug8, ymc, h31, jm0, q45, cpc, um9, aq9, on9, na4, nnc, f3a, k6a, at5, OnCompleteListener, qy4, g9 {
    public final /* synthetic */ byte a;
    public Object b;

    public tf8(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                break;
            case 19:
                this.b = new HashSet();
                break;
            default:
                this.b = new a55((byte) 23);
                break;
        }
    }

    @Override // f3a
    public final boolean A1(int i) {
        return i == ((dma) this.b).r;
    }

    @Override // na4
    public final void B() {
        ((na4) this.b).B();
    }

    @Override // aq9
    public final void D(bq9 bq9Var, View view) {
        ko9 ko9Var = (ko9) this.b;
        uz5 K = uz5.K(ko9Var, view);
        K.h0 = true;
        ko9Var.getParentActivity();
        ko9Var.getResourceProvider();
        ko9Var.y0 = pq9.b(K, ko9Var, bq9Var, false);
    }

    @Override // f3a
    public final vn6 D0() {
        return null;
    }

    @Override // aq9
    public final void E() {
        ko9 ko9Var = (ko9) this.b;
        ko9Var.A0(false, true);
        int i = ko9Var.J0;
        ko9Var.D0(i != 2 ? i : 0, true);
    }

    @Override // um9
    public final lub E0() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null) {
                    return wp9Var.a.getTextSelectionHelper();
                }
                return null;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null) {
                    return vp9Var.a.getTextSelectionHelper();
                }
                return null;
        }
    }

    @Override // cpc
    public final int F() {
        kf9 kf9Var = (kf9) this.b;
        return kf9Var.n - kf9Var.B();
    }

    @Override // jm0
    public final int F0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vo2.f(profileActivity.n2(), 352321535, xm0Var.a(xm0Var.d));
    }

    @Override // jm0
    public final int F1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return jwb.r1(profileActivity.n2(), xm0Var.a(xm0Var.b));
    }

    @Override // on9
    public final void G(CharSequence charSequence) {
        jp9 jp9Var = ((kt9) this.b).F;
        if (jp9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        jp9Var.a.B4(charSequence.toString());
    }

    @Override // h63
    public final void G0() {
        vf8 vf8Var = ((wf8) this.b).a;
        if (vf8Var != null) {
            PhotoViewer photoViewer = ((gi8) vf8Var).a;
            if (photoViewer.d2 == 1) {
                photoViewer.H2 = true;
                photoViewer.B2();
            }
        }
    }

    @Override // h31
    public final void H(i31 i31Var, s21 s21Var, t21 t21Var, cx cxVar) {
        ((nl8) this.b).g(false, s21Var, t21Var, cxVar);
    }

    @Override // jm0
    public final float H0() {
        return -1.0f;
    }

    @Override // on9
    public final void I(Editable editable) {
        kt9 kt9Var = (kt9) this.b;
        wl0 wl0Var = kt9Var.a;
        if (wl0Var != null) {
            wl0Var.s = true;
            wl0Var.r = kt9Var.r.r2;
        }
        kt9Var.w();
        jp9 jp9Var = kt9Var.F;
        if (jp9Var == null || kt9Var.a == null) {
            return;
        }
        jp9Var.a();
    }

    @Override // aq9
    public final uz5 J(View view) {
        return uz5.K((ko9) this.b, view);
    }

    @Override // jm0
    public final float J0() {
        return -1.0f;
    }

    @Override // aq9
    public final void L() {
        ko9 ko9Var = (ko9) this.b;
        ko9Var.F0();
        kk3 kk3Var = ko9Var.z0;
        if (kk3Var == null) {
            return;
        }
        kk3Var.setLocked(ko9Var.k0());
    }

    @Override // um9
    public final void L0(CharSequence charSequence) {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null && charSequence != null && charSequence.length() > 0) {
                    wp9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null && charSequence != null && charSequence.length() > 0) {
                    vp9Var.a.B4(charSequence.toString());
                    break;
                }
                break;
        }
    }

    @Override // um9
    public final kub M0() {
        switch (this.a) {
            case 12:
                return (lm9) this.b;
            default:
                return (zq9) this.b;
        }
    }

    @Override // cpc
    public final View N(int i) {
        return ((kf9) this.b).q(i);
    }

    @Override // on9
    public final boolean O(boolean z) {
        return false;
    }

    @Override // q45
    public final void P(float f, float f2, float f3, float f4, Canvas canvas) {
        i09 i09Var = (i09) this.b;
        RectF rectF = i09Var.q;
        r45 r45Var = i09Var.h;
        if (i09Var.b == null) {
            return;
        }
        r45Var.b.set(i09Var.f);
        rectF.set(f, f2, f3, f4);
        r45Var.a(0.0f, 0.0f, 1.0f, canvas, rectF);
    }

    @Override // cpc
    public final int Q(View view) {
        return kf9.v(view) + ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).bottomMargin;
    }

    @Override // na4
    public final void Q0(q6a q6aVar) {
        ((na4) this.b).Q0(q6aVar);
    }

    @Override // aq9
    public final void R(zp9 zp9Var, View view) {
        ko9 ko9Var = (ko9) this.b;
        uz5 K = uz5.K(ko9Var, view);
        K.h0 = true;
        ko9Var.y0 = pq9.c(K, ko9Var, ko9Var.getParentActivity(), ko9Var.getResourceProvider(), zp9Var, false);
    }

    public final void S(dh9 dh9Var) {
        for (int i = 0; i < dh9Var.d; i++) {
            ((HashSet) this.b).add(new zga(((Integer) dh9Var.get(i)).intValue()));
        }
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
    /* JADX WARN: Removed duplicated region for block: B:290:0x05c2 A[Catch: ti2 | tr4 -> 0x0653, TryCatch #1 {ti2 | tr4 -> 0x0653, blocks: (B:287:0x05a8, B:288:0x05be, B:290:0x05c2, B:291:0x05c5, B:293:0x05c9, B:295:0x05d3, B:297:0x05d9, B:302:0x05de), top: B:286:0x05a8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wo3 T(jj2 jj2Var) {
        fl4 fl4Var;
        fl4 fl4Var2;
        fl4 fl4Var3;
        float f;
        float f2;
        ek ekVar;
        float f3;
        float f4;
        float f5;
        byte b;
        yl9[] yl9VarArr;
        ti2 ti2Var;
        bl0 bl0Var;
        int i;
        cc3 cc3Var;
        int i2;
        wcf wcfVar;
        wo3 wo3Var;
        ArrayList arrayList;
        String str;
        int i3;
        boolean z;
        double d;
        double abs;
        int i4;
        int i5;
        int i6;
        a55 a55Var = (a55) this.b;
        bl0 bl0Var2 = (bl0) jj2Var.c;
        if (bl0Var2 == null) {
            bl0Var2 = ((x27) jj2Var.b).J();
            jj2Var.c = bl0Var2;
        }
        xhd xhdVar = new xhd(bl0Var2);
        int i7 = 0;
        hl4 hl4Var = new hl4(bl0Var2, (byte) 0);
        ArrayList arrayList2 = (ArrayList) hl4Var.c;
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
            int i14 = 1;
            if (i12 >= i8 || z2) {
                break;
            }
            Arrays.fill(iArr, i7);
            int i15 = i11;
            int i16 = i7;
            while (i16 < i9) {
                int i17 = i7 & 1;
                if (bl0Var2.b(i16, i12)) {
                    if (i17 == i14) {
                        i7++;
                    }
                    iArr[i7] = iArr[i7] + i14;
                    i4 = i13;
                } else if (i17 != 0) {
                    i4 = i13;
                    iArr[i7] = iArr[i7] + 1;
                } else if (i7 == i13) {
                    if (!hl4.s(iArr)) {
                        i4 = i13;
                        int i18 = i14;
                        iArr[0] = iArr[2];
                        iArr[i18] = iArr[i15];
                        iArr[2] = iArr[i4];
                        iArr[i15] = i18;
                        iArr[i4] = 0;
                    } else if (hl4Var.w(i12, i16, iArr)) {
                        if (hl4Var.a) {
                            z2 = hl4Var.x();
                            i4 = i13;
                            i5 = 2;
                        } else {
                            if (arrayList2.size() > i14) {
                                int size = arrayList2.size();
                                int i19 = 0;
                                fl4 fl4Var4 = null;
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
                                    fl4 fl4Var5 = (fl4) obj;
                                    int i20 = size;
                                    if (fl4Var5.d >= 2) {
                                        if (fl4Var4 != null) {
                                            hl4Var.a = true;
                                            i5 = 2;
                                            i6 = ((int) (Math.abs(fl4Var4.a - fl4Var5.a) - Math.abs(fl4Var4.b - fl4Var5.b))) / 2;
                                            break;
                                        }
                                        fl4Var4 = fl4Var5;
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
            if (hl4.s(iArr) && hl4Var.w(i12, i9, iArr)) {
                int i21 = iArr[0];
                if (hl4Var.a) {
                    z2 = hl4Var.x();
                }
                i10 = i21;
            }
            i12 += i10;
            c = c2;
            i11 = i15;
            i7 = 0;
        }
        if (arrayList2.size() < i11) {
            throw bu7.a();
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            if (((fl4) it.next()).d < 2) {
                it.remove();
            }
        }
        Collections.sort(arrayList2, hl4.e);
        fl4[] fl4VarArr = new fl4[3];
        int i22 = 0;
        double d2 = Double.MAX_VALUE;
        for (int i23 = 2; i22 < arrayList2.size() - i23; i23 = 2) {
            fl4 fl4Var6 = (fl4) arrayList2.get(i22);
            float f6 = fl4Var6.c;
            i22++;
            int i24 = i22;
            while (i24 < arrayList2.size() - 1) {
                fl4 fl4Var7 = (fl4) arrayList2.get(i24);
                double J = hl4.J(fl4Var6, fl4Var7);
                i24++;
                for (int i25 = i24; i25 < arrayList2.size(); i25++) {
                    fl4 fl4Var8 = (fl4) arrayList2.get(i25);
                    if (fl4Var8.c <= 1.4f * f6) {
                        double J2 = hl4.J(fl4Var7, fl4Var8);
                        double J3 = hl4.J(fl4Var6, fl4Var8);
                        if (J < J2) {
                            if (J2 <= J3) {
                                J3 = J2;
                                J2 = J3;
                            } else if (J >= J3) {
                                d = J3;
                                J3 = J;
                                abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                                if (abs >= d2) {
                                    fl4VarArr[0] = fl4Var6;
                                    fl4VarArr[1] = fl4Var7;
                                    fl4VarArr[2] = fl4Var8;
                                    d2 = abs;
                                }
                            }
                            d = J;
                            abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                            if (abs >= d2) {
                            }
                        } else {
                            if (J2 < J3) {
                                d = J2;
                                if (J < J3) {
                                    J2 = J3;
                                    J3 = J;
                                    abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                                    if (abs >= d2) {
                                    }
                                }
                            } else {
                                d = J3;
                                J3 = J2;
                            }
                            J2 = J;
                            abs = Math.abs(J2 - (d * 2.0d)) + Math.abs(J2 - (J3 * 2.0d));
                            if (abs >= d2) {
                            }
                        }
                    }
                }
            }
        }
        if (d2 == Double.MAX_VALUE) {
            throw bu7.a();
        }
        float a = yl9.a(fl4VarArr[0], fl4VarArr[1]);
        float a2 = yl9.a(fl4VarArr[1], fl4VarArr[2]);
        float a3 = yl9.a(fl4VarArr[0], fl4VarArr[2]);
        if (a2 >= a && a2 >= a3) {
            fl4Var = fl4VarArr[0];
            fl4Var2 = fl4VarArr[1];
            fl4Var3 = fl4VarArr[2];
        } else if (a3 < a2 || a3 < a) {
            fl4Var = fl4VarArr[2];
            fl4Var2 = fl4VarArr[0];
            fl4Var3 = fl4VarArr[1];
        } else {
            fl4Var = fl4VarArr[1];
            fl4Var2 = fl4VarArr[0];
            fl4Var3 = fl4VarArr[2];
        }
        float f7 = fl4Var.a;
        float f8 = fl4Var.b;
        if (xz6.B(fl4Var2.a, f7, fl4Var3.b - f8, (fl4Var2.b - f8) * (fl4Var3.a - f7)) < 0.0f) {
            fl4 fl4Var9 = fl4Var3;
            fl4Var3 = fl4Var2;
            fl4Var2 = fl4Var9;
        }
        fl4VarArr[0] = fl4Var2;
        fl4VarArr[1] = fl4Var;
        fl4VarArr[2] = fl4Var3;
        float t0 = xhdVar.t0(fl4Var, fl4Var3);
        float f9 = fl4Var.a;
        float f10 = fl4Var3.b;
        float f11 = fl4Var3.a;
        float t02 = xhdVar.t0(fl4Var, fl4Var2);
        float f12 = fl4Var2.b;
        float f13 = fl4Var2.a;
        float f14 = (t02 + t0) / 2.0f;
        if (f14 < 1.0f) {
            throw bu7.a();
        }
        float a4 = yl9.a(fl4Var, fl4Var3) / f14;
        int i26 = (int) (a4 + (a4 < 0.0f ? -0.5f : 0.5f));
        float a5 = yl9.a(fl4Var, fl4Var2) / f14;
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
        int[] iArr2 = fmc.e;
        if (i30 % 4 != 1) {
            throw tr4.a();
        }
        try {
            fmc c3 = fmc.c((i30 - 17) / 4);
            int i31 = (c3.a << 2) + 10;
            if (c3.b.length > 0) {
                float f15 = (f11 - f9) + f13;
                f2 = f11;
                float f16 = (f10 - f8) + f12;
                float f17 = 1.0f - (3.0f / i31);
                int A = (int) ah4.A(f15, f9, f17, f9);
                int A2 = (int) ah4.A(f16, f8, f17, f8);
                f = f9;
                for (int i32 = 4; i32 <= 16; i32 <<= 1) {
                    try {
                        ekVar = xhdVar.B0(f14, i32, A, A2);
                        break;
                    } catch (bu7 unused) {
                    }
                }
            } else {
                f = f9;
                f2 = f11;
            }
            ekVar = null;
            float f18 = i30 - 3.5f;
            if (ekVar != null) {
                f3 = ekVar.a;
                f4 = ekVar.b;
                f5 = f18 - 3.0f;
            } else {
                f3 = (f2 - f) + f13;
                f4 = (f10 - f8) + f12;
                f5 = f18;
            }
            float f19 = f4;
            float f20 = fl4Var.a;
            float f21 = fl4Var.b;
            float f22 = fl4Var3.a;
            float f23 = fl4Var3.b;
            float f24 = fl4Var2.a;
            float f25 = fl4Var2.b;
            ne8 a6 = ne8.a(3.5f, 3.5f, f18, 3.5f, f5, f5, 3.5f, f18);
            ek ekVar2 = ekVar;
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
            ne8 a7 = ne8.a(f20, f21, f22, f23, f3, f19, f24, f25);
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
                throw bu7.a();
            }
            bl0 bl0Var3 = new bl0(i30, i30);
            int i33 = i30 << 1;
            fl4 fl4Var10 = fl4Var;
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
                fl4 fl4Var11 = fl4Var2;
                int i39 = 0;
                while (i39 < i38) {
                    float f66 = fArr[i39];
                    int i40 = i39 + 1;
                    int i41 = i39;
                    float f67 = fArr[i40];
                    fl4 fl4Var12 = fl4Var3;
                    float g = ku2.g(f63, f67, f62 * f66, f64);
                    fArr[i41] = (((f51 * f67) + (f50 * f66)) + f52) / g;
                    fArr[i40] = (((f67 * f57) + (f66 * f56)) + f58) / g;
                    i39 = i41 + 2;
                    fl4Var3 = fl4Var12;
                }
                fl4 fl4Var13 = fl4Var3;
                int i42 = bl0Var2.b;
                float f68 = f63;
                int i43 = 0;
                boolean z3 = true;
                while (i43 < i38 && z3) {
                    int i44 = (int) fArr[i43];
                    int i45 = i43 + 1;
                    int i46 = i38;
                    int i47 = (int) fArr[i45];
                    int i48 = i43;
                    if (i44 < -1 || i44 > i9 || i47 < -1 || i47 > i42) {
                        throw bu7.a();
                    }
                    if (i44 == -1) {
                        fArr[i48] = 0.0f;
                    } else if (i44 == i9) {
                        fArr[i48] = i9 - 1;
                    } else {
                        z = false;
                        if (i47 != -1) {
                            fArr[i45] = 0.0f;
                        } else if (i47 == i42) {
                            fArr[i45] = i42 - 1;
                        } else {
                            z3 = z;
                            i43 = i48 + 2;
                            i38 = i46;
                        }
                        z3 = true;
                        i43 = i48 + 2;
                        i38 = i46;
                    }
                    z = true;
                    if (i47 != -1) {
                    }
                    z3 = true;
                    i43 = i48 + 2;
                    i38 = i46;
                }
                int i49 = i33 - 2;
                boolean z4 = true;
                while (i49 >= 0 && z4) {
                    int i50 = (int) fArr[i49];
                    int i51 = i49 + 1;
                    int i52 = i49;
                    int i53 = (int) fArr[i51];
                    if (i50 < -1 || i50 > i9 || i53 < -1 || i53 > i42) {
                        throw bu7.a();
                    }
                    if (i50 == -1) {
                        fArr[i52] = 0.0f;
                    } else if (i50 == i9) {
                        fArr[i52] = i9 - 1;
                    } else {
                        z4 = false;
                        if (i53 != -1) {
                            fArr[i51] = 0.0f;
                        } else if (i53 == i42) {
                            fArr[i51] = i42 - 1;
                        } else {
                            i49 = i52 - 2;
                        }
                        z4 = true;
                        i49 = i52 - 2;
                    }
                    z4 = true;
                    if (i53 != -1) {
                    }
                    z4 = true;
                    i49 = i52 - 2;
                }
                for (int i54 = 0; i54 < i33; i54 += 2) {
                    try {
                        if (bl0Var2.b((int) fArr[i54], (int) fArr[i54 + 1])) {
                            bl0Var3.c(i54 / 2, i34);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused2) {
                        throw bu7.a();
                    }
                }
                i34++;
                i30 = i35;
                fl4Var2 = fl4Var11;
                f63 = f68;
                fl4Var3 = fl4Var13;
            }
            fl4 fl4Var14 = fl4Var2;
            fl4 fl4Var15 = fl4Var3;
            if (ekVar2 == null) {
                b = 3;
                yl9VarArr = new yl9[]{fl4Var14, fl4Var10, fl4Var15};
            } else {
                b = 3;
                yl9VarArr = new yl9[]{fl4Var14, fl4Var10, fl4Var15, ekVar2};
            }
            yl9[] yl9VarArr2 = yl9VarArr;
            hl4 hl4Var2 = new hl4(bl0Var3, b);
            try {
                cc3Var = a55Var.D(hl4Var2);
            } catch (ti2 e) {
                ti2Var = e;
                e = null;
                try {
                    hl4Var2.E();
                    hl4Var2.c = null;
                    hl4Var2.d = null;
                    hl4Var2.a = true;
                    hl4Var2.D();
                    hl4Var2.C();
                    bl0Var = (bl0) hl4Var2.b;
                    i = 0;
                    while (i < bl0Var.a) {
                        int i55 = i + 1;
                        for (int i56 = i55; i56 < bl0Var.b; i56++) {
                            if (bl0Var.b(i, i56) != bl0Var.b(i56, i)) {
                                bl0Var.a(i56, i);
                                bl0Var.a(i, i56);
                            }
                        }
                        i = i55;
                    }
                    cc3 D = a55Var.D(hl4Var2);
                    D.e = new wcf((byte) 24);
                    cc3Var = D;
                    i2 = cc3Var.f;
                    wcfVar = cc3Var.e;
                    if (wcfVar != null) {
                    }
                    wo3Var = new wo3(cc3Var.a, yl9VarArr2);
                    arrayList = cc3Var.b;
                    if (arrayList != null) {
                    }
                    str = cc3Var.c;
                    if (str != null) {
                    }
                    if (i2 >= 0) {
                        wo3Var.D(xl9.d, Integer.valueOf(i3));
                        wo3Var.D(xl9.e, Integer.valueOf(i2));
                    }
                    wo3Var.D(xl9.c, cc3Var.d);
                    wo3Var.D(xl9.f, "]Q" + ((int) cc3Var.h));
                    return wo3Var;
                } catch (ti2 | tr4 unused3) {
                    if (e != null) {
                        throw e;
                    }
                    throw ti2Var;
                }
            } catch (tr4 e2) {
                e = e2;
                ti2Var = null;
                hl4Var2.E();
                hl4Var2.c = null;
                hl4Var2.d = null;
                hl4Var2.a = true;
                hl4Var2.D();
                hl4Var2.C();
                bl0Var = (bl0) hl4Var2.b;
                i = 0;
                while (i < bl0Var.a) {
                }
                cc3 D2 = a55Var.D(hl4Var2);
                D2.e = new wcf((byte) 24);
                cc3Var = D2;
                i2 = cc3Var.f;
                wcfVar = cc3Var.e;
                if (wcfVar != null) {
                }
                wo3Var = new wo3(cc3Var.a, yl9VarArr2);
                arrayList = cc3Var.b;
                if (arrayList != null) {
                }
                str = cc3Var.c;
                if (str != null) {
                }
                if (i2 >= 0) {
                }
                wo3Var.D(xl9.c, cc3Var.d);
                wo3Var.D(xl9.f, "]Q" + ((int) cc3Var.h));
                return wo3Var;
            }
            i2 = cc3Var.f;
            wcfVar = cc3Var.e;
            if (wcfVar != null) {
                wcfVar.getClass();
                if (yl9VarArr2.length >= 3) {
                    yl9 yl9Var = yl9VarArr2[0];
                    yl9VarArr2[0] = yl9VarArr2[2];
                    yl9VarArr2[2] = yl9Var;
                }
            }
            wo3Var = new wo3(cc3Var.a, yl9VarArr2);
            arrayList = cc3Var.b;
            if (arrayList != null) {
                wo3Var.D(xl9.a, arrayList);
            }
            str = cc3Var.c;
            if (str != null) {
                wo3Var.D(xl9.b, str);
            }
            if (i2 >= 0 && (i3 = cc3Var.g) >= 0) {
                wo3Var.D(xl9.d, Integer.valueOf(i3));
                wo3Var.D(xl9.e, Integer.valueOf(i2));
            }
            wo3Var.D(xl9.c, cc3Var.d);
            wo3Var.D(xl9.f, "]Q" + ((int) cc3Var.h));
            return wo3Var;
        } catch (IllegalArgumentException unused4) {
            throw tr4.a();
        }
    }

    @Override // jm0
    public final int U() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return vo2.f(profileActivity.n2(), 553648127, xm0Var.a(xm0Var.c));
    }

    @Override // h63
    public final void V() {
        vf8 vf8Var = ((wf8) this.b).a;
        if (vf8Var != null) {
            ((gi8) vf8Var).a.f0.invalidate();
        }
    }

    @Override // um9
    public final wl0 V0() {
        switch (this.a) {
            case 12:
                return ((lm9) this.b).a;
            default:
                return ((zq9) this.b).a;
        }
    }

    @Override // f3a
    public final vn6 W0() {
        return null;
    }

    public final void X(int i) {
        RecyclerView recyclerView = (RecyclerView) this.b;
        View childAt = recyclerView.getChildAt(i);
        if (childAt != null) {
            recyclerView.s(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i);
    }

    @Override // aq9
    public final boolean a(float f) {
        ko9 ko9Var = (ko9) this.b;
        FrameLayout frameLayout = ko9Var.w0;
        boolean z = false;
        if (frameLayout != null) {
            frameLayout.getLocationOnScreen(new int[2]);
            if (f >= r3[1]) {
                z = true;
            }
        }
        ko9Var.A0(z, true);
        return z;
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        z99 y;
        boolean[] zArr = (boolean[]) this.b;
        if (!z || (y = imageReceiver.y()) == null) {
            return;
        }
        byte b = 0;
        if (zArr[0]) {
            return;
        }
        y.J(0, false, false);
        am.f3(new im1(y, b));
        zArr[0] = true;
    }

    @Override // um9
    public final boolean a1() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null && wp9Var.a.c5()) {
                    break;
                }
                break;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null && vp9Var.a.c5()) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // aq9
    public final void b(xt9 xt9Var, String str) {
        ko9 ko9Var = (ko9) this.b;
        x5c x5cVar = ko9Var.A0;
        if (x5cVar == null) {
            x5cVar = new x5c(new hj9(this, (byte) 3), ko9Var.getResourceProvider());
            ko9Var.A0 = x5cVar;
        }
        x5cVar.e(xt9Var, str);
    }

    @Override // jm0
    public final int b2() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        xm0 xm0Var = profileActivity.a6;
        return jwb.r1(profileActivity.n2(), xm0Var.a(xm0Var.e));
    }

    @Override // aq9
    public final void c(int i) {
        ((ko9) this.b).r0(74, i);
    }

    @Override // um9
    public final void d(pn9 pn9Var) {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null) {
                    cq9 cq9Var = wp9Var.a;
                    cq9Var.p4(pn9Var);
                    cq9Var.q3.j(pn9Var, true);
                    break;
                }
                break;
            case 13:
            default:
                jp9 jp9Var = ((kt9) this.b).F;
                if (jp9Var != null) {
                    cq9 cq9Var2 = jp9Var.a;
                    cq9Var2.p4(pn9Var);
                    cq9Var2.q3.j(pn9Var, true);
                    break;
                }
                break;
            case 14:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null) {
                    cq9 cq9Var3 = vp9Var.a;
                    cq9Var3.p4(pn9Var);
                    cq9Var3.q3.j(pn9Var, true);
                    break;
                }
                break;
        }
    }

    @Override // ug8
    public final void e() {
        dh8 dh8Var = (dh8) this.b;
        dh8Var.a.d0();
        dh8Var.b.d0();
    }

    @Override // aq9
    public final void f() {
        ko9 ko9Var = (ko9) this.b;
        qp9 qp9Var = ko9Var.Q.w3;
        ko9Var.D0((qp9Var != null && qp9Var.w() && ko9Var.Q.L4()) ? 1 : 0, true);
        ko9Var.E0();
        ko9Var.C0();
    }

    @Override // um9
    public final void f2() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null) {
                    wp9Var.a.d4();
                    break;
                }
                break;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null) {
                    vp9Var.a.d4();
                    break;
                }
                break;
        }
    }

    @Override // aq9
    public final void g() {
        ko9 ko9Var = (ko9) this.b;
        ko9Var.J0 = ko9Var.L0;
        ko9Var.A0(false, false);
        ko9Var.D0(2, true);
    }

    @Override // k6a
    public final CharSequence getContentDescription() {
        rkc rkcVar;
        gva gvaVar = (gva) this.b;
        try {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(gvaVar.s)) {
                sb.append(gvaVar.s);
            }
            fva fvaVar = gvaVar.r;
            if (fvaVar != null && (rkcVar = fvaVar.e) != null) {
                CharSequence charSequence = (CharSequence) rkcVar.g(0, Integer.valueOf(gvaVar.f));
                if (!TextUtils.isEmpty(charSequence)) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append(charSequence);
                }
                CharSequence charSequence2 = (CharSequence) gvaVar.r.e.g(-1, Integer.valueOf(gvaVar.r.b()));
                CharSequence charSequence3 = (CharSequence) gvaVar.r.e.g(1, Integer.valueOf(gvaVar.r.a()));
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
            lf4.g(th, true);
            return gvaVar.s;
        }
    }

    @Override // on9
    public final boolean h() {
        kt9 kt9Var = (kt9) this.b;
        jp9 jp9Var = kt9Var.F;
        if (jp9Var == null || kt9Var.a == null) {
            return false;
        }
        return jp9Var.a.c5();
    }

    @Override // k6a
    public final int h0() {
        fva fvaVar = ((gva) this.b).r;
        if (fvaVar == null) {
            return 0;
        }
        return fvaVar.c != null ? (r0.length - 1) * fvaVar.d : fvaVar.a() - fvaVar.b();
    }

    @Override // um9
    public final void h1(int i, int i2) {
        oo9 oo9Var;
        oo9 oo9Var2;
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null && (oo9Var = wp9Var.a.S3) != null) {
                    oo9Var.f(i, i2);
                    break;
                }
                break;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null && (oo9Var2 = vp9Var.a.S3) != null) {
                    oo9Var2.f(i, i2);
                    break;
                }
                break;
        }
    }

    @Override // h31
    public final void i(i31 i31Var, s21 s21Var, ct0 ct0Var, p62 p62Var) {
        ((nl8) this.b).g(true, s21Var, ct0Var, p62Var);
    }

    @Override // h63
    public final void i0(boolean z) {
        ((wf8) this.b).c.setAspectLock(z);
    }

    @Override // ymc
    public final void invalidate() {
        ((PhotoViewer) this.b).f0.invalidate();
    }

    @Override // on9
    public final void k(int i, int i2) {
        oo9 oo9Var;
        kt9 kt9Var = (kt9) this.b;
        jp9 jp9Var = kt9Var.F;
        if (jp9Var == null || kt9Var.a == null || (oo9Var = jp9Var.a.S3) == null) {
            return;
        }
        oo9Var.f(i, i2);
    }

    @Override // nnc
    public final boolean l() {
        return ((z5a) this.b).W.i != null;
    }

    @Override // k6a
    public final void m(boolean z, float f) {
        int round;
        gva gvaVar = (gva) this.b;
        fva fvaVar = gvaVar.r;
        if (fvaVar == null || gvaVar.n == null) {
            return;
        }
        if (fvaVar.c != null) {
            double length = f * (r0.length - 1);
            int j = Utilities.j((int) Math.floor(length), gvaVar.r.c.length - 1, 0);
            int j2 = Utilities.j((int) Math.ceil(length), gvaVar.r.c.length - 1, 0);
            int[] iArr = gvaVar.r.c;
            round = Math.round(am.X1(Math.round(((float) (length - Math.floor(length))) * gvaVar.r.d) / gvaVar.r.d, iArr[j], iArr[j2]));
        } else {
            round = Math.round(((gvaVar.r.a() - gvaVar.r.b()) * f) + fvaVar.b());
        }
        int i = gvaVar.h;
        if (i != Integer.MIN_VALUE) {
            round = Math.max(round, i);
        }
        int i2 = gvaVar.f;
        if (i2 != round) {
            if (gvaVar.c(i2) != gvaVar.c(round)) {
                am.Z3(gvaVar.e);
            }
            gvaVar.f = round;
            gvaVar.e(round, true);
            xkc xkcVar = gvaVar.n;
            if (xkcVar != null) {
                xkcVar.a(Integer.valueOf(gvaVar.f));
            }
        }
    }

    @Override // on9
    public final void n(pn9 pn9Var, int i, int i2) {
        jp9 jp9Var;
        lub textSelectionHelper;
        kt9 kt9Var = (kt9) this.b;
        if (kt9Var.H || i == i2 || (jp9Var = kt9Var.F) == null || (textSelectionHelper = jp9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == kt9Var) {
            return;
        }
        kt9Var.post(new q01((Object) this, (Object) pn9Var, i2, (Object) textSelectionHelper, i, (byte) 5));
    }

    @Override // f3a
    public final void o(int i) {
        dma dmaVar = (dma) this.b;
        gma gmaVar = dmaVar.L;
        dmaVar.s = i;
        if (dmaVar.w != i) {
            dmaVar.d.clear();
        }
        int i2 = dmaVar.K;
        if (dmaVar.b() != 0 || dmaVar.e.e() || dmaVar.J) {
            gmaVar.o2.b(i2);
        } else {
            gmaVar.H1.e(false, true);
        }
        dmaVar.f();
        int i3 = gma.P2;
        gmaVar.y0(true);
    }

    @Override // na4
    public final dac o0(int i, int i2) {
        dac o0 = ((na4) this.b).o0(i, i2);
        return i2 != 1 ? o0 : new bz9(o0);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        gc1 gc1Var = (gc1) this.b;
        Exception exception = task.getException();
        if (exception != null) {
            gc1Var.resumeWith(new ul9(exception));
        } else if (task.isCanceled()) {
            gc1Var.m(null);
        } else {
            gc1Var.resumeWith(task.getResult());
        }
    }

    @Override // aq9
    public final void onContentChanged() {
        ko9 ko9Var = (ko9) this.b;
        if (ko9Var.z0 != null) {
            boolean p3 = ko9Var.Q.p3();
            ko9Var.M0 = p3;
            ko9Var.z0.h(p3);
            ko9Var.z0.invalidate();
        }
        kk3 kk3Var = ko9Var.z0;
        if (kk3Var != null) {
            kk3Var.setLocked(ko9Var.k0());
        }
        Runnable runnable = ko9Var.N0;
        am.r(runnable);
        am.g3(runnable, 1000L);
    }

    @Override // qy4
    public final boolean onDown(MotionEvent motionEvent) {
        Scroller scroller = ((zyb) this.b).c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        return true;
    }

    @Override // qy4
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zyb zybVar = (zyb) this.b;
        Scroller scroller = zybVar.c;
        if (scroller == null) {
            return true;
        }
        scroller.abortAnimation();
        zybVar.c.fling((int) zybVar.Z1, 0, Math.round(-f), Math.round(f2), 0, (int) zybVar.Y1, 0, ConnectionsManager.DEFAULT_DATACENTER_ID);
        zybVar.z0.postInvalidate();
        return true;
    }

    @Override // qy4
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zyb zybVar = (zyb) this.b;
        Scroller scroller = zybVar.c;
        if (scroller != null) {
            scroller.abortAnimation();
        }
        zybVar.Z1 = Utilities.i(zybVar.Z1 + f, zybVar.Y1, 0.0f);
        zybVar.Y0();
        zybVar.z0.invalidate();
        return true;
    }

    @Override // qy4
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // um9
    public final void p() {
        switch (this.a) {
            case 12:
                lm9 lm9Var = (lm9) this.b;
                wp9 wp9Var = lm9Var.P;
                if (wp9Var != null) {
                    wp9Var.a.a4(lm9Var.a);
                    break;
                }
                break;
            default:
                zq9 zq9Var = (zq9) this.b;
                vp9 vp9Var = zq9Var.O;
                if (vp9Var != null) {
                    vp9Var.a.a4(zq9Var.a);
                    break;
                }
                break;
        }
    }

    @Override // cpc
    public final int q(View view) {
        return kf9.y(view) - ((ViewGroup.MarginLayoutParams) ((lf9) view.getLayoutParams())).topMargin;
    }

    @Override // nnc
    public final void r(boolean z, float[] fArr) {
        ((z5a) this.b).W.d(z, fArr);
    }

    @Override // jm0
    public final float r1() {
        return 0.0f;
    }

    @Override // ug8
    public final void s(String str) {
        ((dh8) this.b).n0(str);
    }

    @Override // jm0
    public final int s1() {
        return 0;
    }

    @Override // jm0
    public final int t0() {
        return 0;
    }

    @Override // um9
    public final void t1() {
        switch (this.a) {
            case 12:
                wp9 wp9Var = ((lm9) this.b).P;
                if (wp9Var != null) {
                    cq9 cq9Var = wp9Var.a;
                    oo9 oo9Var = cq9Var.S3;
                    if (oo9Var != null) {
                        oo9Var.g();
                    }
                    cq9Var.q3.onContentChanged();
                    break;
                }
                break;
            default:
                vp9 vp9Var = ((zq9) this.b).O;
                if (vp9Var != null) {
                    cq9 cq9Var2 = vp9Var.a;
                    oo9 oo9Var2 = cq9Var2.S3;
                    if (oo9Var2 != null) {
                        oo9Var2.g();
                    }
                    cq9Var2.q3.onContentChanged();
                    break;
                }
                break;
        }
    }

    @Override // cpc
    public final int u() {
        return ((kf9) this.b).F();
    }

    @Override // aq9
    public final void v(wl0 wl0Var) {
        ko9 ko9Var = (ko9) this.b;
        if (wl0Var != null && (wl0Var.b instanceof TL_iv.pageBlockMap) && am.K1(ko9Var)) {
            b32 b32Var = new b32(ko9Var.getParentActivity(), ko9Var, false, false, false, ko9Var.getResourceProvider());
            b32Var.d3 = new psf((byte) 24);
            b32Var.Q0 = true;
            b32Var.B2.setVisibility(8);
            b32Var.v4 = new zb8((Object) ko9Var, (Object) wl0Var, (Object) b32Var, (byte) 6);
            b32Var.v0();
            b32Var.show();
        }
    }

    @Override // on9
    public final boolean x(pn9 pn9Var) {
        return false;
    }

    @Override // on9
    public final boolean z(pn9 pn9Var) {
        return false;
    }

    @Override // h63
    public final void z0(boolean z) {
        vf8 vf8Var = ((wf8) this.b).a;
        if (vf8Var != null) {
            ((gi8) vf8Var).b(z);
        }
    }

    @Override // on9
    public final void A() {
    }

    @Override // qy4
    public final void C() {
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // on9
    public final void M(pn9 pn9Var) {
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
    }

    @Override // qy4
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // aq9
    public final void t() {
    }

    @Override // k6a
    public final void w() {
    }

    @Override // aq9
    public final void y(int i) {
    }

    public /* synthetic */ tf8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public tf8(ArrayList arrayList) {
        this.a = (byte) 23;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    @Override // aq9
    public final void j(pn9 pn9Var, boolean z) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }
}
