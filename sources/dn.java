// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn b;

    public /* synthetic */ dn(fn fnVar, byte b) {
        this.a = b;
        this.b = fnVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object[] objArr;
        boolean z;
        Object[] objArr2 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                this.b.i();
                return;
            case 1:
                fn fnVar = this.b;
                if (fnVar.E0 != null) {
                    ol0.d();
                    fnVar.E0 = null;
                }
                fnVar.D0 = false;
                fnVar.k();
                fnVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                fn fnVar2 = this.b;
                fnVar2.k();
                fnVar2.e = null;
                if (fnVar2.N >= 0 && fnVar2.M == -1) {
                    fnVar2.N = -1L;
                }
                fnVar2.x(false);
                fnVar2.t();
                return;
            case 5:
                fn fnVar3 = this.b;
                if (fnVar3.d0 || fnVar3.x || fnVar3.D0 || fnVar3.E0 != null) {
                    return;
                }
                fnVar3.h0 = System.currentTimeMillis();
                if (eb9.U0 == null) {
                    eb9.k();
                }
                fnVar3.D0 = true;
                fnVar3.e = null;
                ol0.A++;
                ur3 ur3Var = eb9.U0;
                dn dnVar = new dn(fnVar3, (byte) 9);
                fnVar3.E0 = dnVar;
                ur3Var.postRunnable(dnVar);
                return;
            case 6:
                fn fnVar4 = this.b;
                fnVar4.k();
                if (fnVar4.v0 != null && fnVar4.O) {
                    xf4.H(fnVar4.K).b0(fnVar4.v0.c, false, false);
                }
                int i = fnVar4.P;
                if (i <= 0) {
                    fnVar4.O = true;
                } else {
                    fnVar4.P = i - 1;
                }
                if (fnVar4.G) {
                    fnVar4.G = false;
                } else {
                    fnVar4.F = true;
                }
                fnVar4.e = null;
                if (fnVar4.N >= 0) {
                    fnVar4.r = fnVar4.w;
                    fnVar4.s = null;
                } else if (!fnVar4.b) {
                    fnVar4.r = fnVar4.w;
                } else if (fnVar4.r == null) {
                    cn cnVar = fnVar4.s;
                    if (cnVar == null) {
                        fnVar4.r = fnVar4.w;
                    } else {
                        fnVar4.r = cnVar;
                        fnVar4.s = fnVar4.w;
                    }
                } else {
                    fnVar4.s = fnVar4.w;
                }
                fnVar4.w = null;
                if (fnVar4.Q) {
                    fnVar4.Q = false;
                    fnVar4.z0++;
                    fnVar4.j();
                }
                if (fnVar4.d[3] < fnVar4.c) {
                    float f = fnVar4.h0;
                    fnVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (fnVar4.N >= 0 && fnVar4.M == -1) {
                    fnVar4.N = -1L;
                }
                fnVar4.c = fnVar4.d[3];
                Iterator it = fnVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!fnVar4.c0 && fnVar4.E) || (fnVar4.n == null && fnVar4.r != null)) {
                    fnVar4.t();
                }
                fnVar4.x(false);
                return;
            case 7:
                fn fnVar5 = this.b;
                if (fnVar5.d0) {
                    bm.f3(fnVar5.G0);
                    return;
                }
                if (!fnVar5.y && fnVar5.e0 == null) {
                    fnVar5.e0 = AnimatedFileNative.a(fnVar5.H.getAbsolutePath(), fnVar5.d, fnVar5.K, fnVar5.I, fnVar5.v0, false);
                    fnVar5.f0 = fnVar5.e0 == null && (!fnVar5.o0 || fnVar5.H0 > 15);
                    if (fnVar5.e0 != null) {
                        int[] iArr = fnVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            fnVar5.e0.f();
                            fnVar5.e0 = null;
                        }
                    }
                    fnVar5.d();
                    fnVar5.E();
                    if (fnVar5.o0 && fnVar5.e0 == null) {
                        int i2 = fnVar5.H0;
                        fnVar5.H0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            fnVar5.y = z;
                            bm.f3(new dn(fnVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    fnVar5.y = z;
                    bm.f3(new dn(fnVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    cg4.g(th, true);
                }
                if (fnVar5.A0 != null) {
                    if (fnVar5.w == null) {
                        if (fnVar5.h.isEmpty()) {
                            fnVar5.w = new cn(Bitmap.createBitmap(fnVar5.k0, fnVar5.j0, Bitmap.Config.ARGB_8888));
                        } else {
                            fnVar5.w = (cn) fnVar5.h.remove(0);
                        }
                    }
                    if (fnVar5.B0 == null) {
                        fnVar5.B0 = new p40();
                    }
                    System.currentTimeMillis();
                    p40 p40Var = fnVar5.B0;
                    int i3 = p40Var.a;
                    ol0 ol0Var = fnVar5.A0;
                    int g = ol0Var.g(ol0Var.i, fnVar5.w.b);
                    p40Var.a = ol0Var.i;
                    if (ol0Var.q && !ol0Var.e.isEmpty()) {
                        int i4 = ol0Var.i + 1;
                        ol0Var.i = i4;
                        if (i4 >= ol0Var.e.size()) {
                            ol0Var.i = 0;
                        }
                    }
                    if (g != -1 && fnVar5.B0.a < i3) {
                        fnVar5.Q = true;
                    }
                    int[] iArr2 = fnVar5.d;
                    cn cnVar2 = fnVar5.w;
                    int max = fnVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, fnVar5.A0.e.size()));
                    cnVar2.e = max;
                    iArr2[3] = max;
                    fnVar5.w.f = false;
                    if (fnVar5.A0.h()) {
                        bm.f3(fnVar5.F0);
                    }
                    if (g == -1) {
                        bm.f3(fnVar5.C0);
                        return;
                    } else {
                        bm.f3(fnVar5.G0);
                        return;
                    }
                }
                if (fnVar5.e0 == null) {
                    int[] iArr3 = fnVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        bm.f3(fnVar5.C0);
                        return;
                    }
                }
                if (fnVar5.w == null) {
                    int[] iArr4 = fnVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (fnVar5.h.isEmpty()) {
                                float f2 = fnVar5.d[0];
                                float f3 = fnVar5.n0;
                                fnVar5.w = new cn(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                fnVar5.w = (cn) fnVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            cg4.g(th2, true);
                        }
                    }
                }
                if (fnVar5.M >= 0) {
                    fnVar5.d[3] = (int) fnVar5.M;
                    long j = fnVar5.M;
                    synchronized (fnVar5.R) {
                        try {
                            fnVar5.M = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = fnVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    fnVar5.e0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (fnVar5.w != null) {
                    System.currentTimeMillis();
                    if (fnVar5.e0.c(fnVar5.w.b, false, fnVar5.h0, fnVar5.i0, fnVar5.l0) == 0) {
                        bm.f3(fnVar5.C0);
                        return;
                    }
                    if (!fnVar5.f) {
                        fnVar5.f = fnVar5.e0.a[7] == 1;
                    }
                    int i5 = fnVar5.d[3];
                    if (i5 < fnVar5.c) {
                        fnVar5.Q = true;
                    }
                    if (objArr != false) {
                        fnVar5.c = i5;
                    }
                    cn cnVar3 = fnVar5.w;
                    cnVar3.e = i5;
                    cnVar3.f = fnVar5.e0.a[6] == 1;
                }
                bm.f3(fnVar5.G0);
                return;
            case 8:
                fn fnVar6 = this.b;
                rh9 rh9Var = fnVar6.t0;
                Iterator it2 = rh9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = fnVar6.s0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((rh9Var.isEmpty() || fnVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                fn fnVar7 = this.b;
                try {
                    fnVar7.A0.c();
                } catch (Throwable th3) {
                    cg4.g(th3, true);
                }
                bm.f3(new dn(fnVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
