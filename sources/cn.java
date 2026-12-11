// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ en b;

    public /* synthetic */ cn(en enVar, byte b) {
        this.a = b;
        this.b = enVar;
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
                en enVar = this.b;
                if (enVar.E0 != null) {
                    ol0.d();
                    enVar.E0 = null;
                }
                enVar.D0 = false;
                enVar.k();
                enVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                en enVar2 = this.b;
                enVar2.k();
                enVar2.e = null;
                if (enVar2.N >= 0 && enVar2.M == -1) {
                    enVar2.N = -1L;
                }
                enVar2.x(false);
                enVar2.t();
                return;
            case 5:
                en enVar3 = this.b;
                if (enVar3.d0 || enVar3.x || enVar3.D0 || enVar3.E0 != null) {
                    return;
                }
                enVar3.h0 = System.currentTimeMillis();
                if (z99.U0 == null) {
                    z99.k();
                }
                enVar3.D0 = true;
                enVar3.e = null;
                ol0.A++;
                dr3 dr3Var = z99.U0;
                cn cnVar = new cn(enVar3, (byte) 9);
                enVar3.E0 = cnVar;
                dr3Var.postRunnable(cnVar);
                return;
            case 6:
                en enVar4 = this.b;
                enVar4.k();
                if (enVar4.v0 != null && enVar4.O) {
                    gf4.H(enVar4.K).b0(enVar4.v0.c, false, false);
                }
                int i = enVar4.P;
                if (i <= 0) {
                    enVar4.O = true;
                } else {
                    enVar4.P = i - 1;
                }
                if (enVar4.G) {
                    enVar4.G = false;
                } else {
                    enVar4.F = true;
                }
                enVar4.e = null;
                if (enVar4.N >= 0) {
                    enVar4.r = enVar4.w;
                    enVar4.s = null;
                } else if (!enVar4.b) {
                    enVar4.r = enVar4.w;
                } else if (enVar4.r == null) {
                    bn bnVar = enVar4.s;
                    if (bnVar == null) {
                        enVar4.r = enVar4.w;
                    } else {
                        enVar4.r = bnVar;
                        enVar4.s = enVar4.w;
                    }
                } else {
                    enVar4.s = enVar4.w;
                }
                enVar4.w = null;
                if (enVar4.Q) {
                    enVar4.Q = false;
                    enVar4.z0++;
                    enVar4.j();
                }
                if (enVar4.d[3] < enVar4.c) {
                    float f = enVar4.h0;
                    enVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (enVar4.N >= 0 && enVar4.M == -1) {
                    enVar4.N = -1L;
                }
                enVar4.c = enVar4.d[3];
                Iterator it = enVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!enVar4.c0 && enVar4.E) || (enVar4.n == null && enVar4.r != null)) {
                    enVar4.t();
                }
                enVar4.x(false);
                return;
            case 7:
                en enVar5 = this.b;
                if (enVar5.d0) {
                    am.f3(enVar5.G0);
                    return;
                }
                if (!enVar5.y && enVar5.e0 == null) {
                    enVar5.e0 = AnimatedFileNative.a(enVar5.H.getAbsolutePath(), enVar5.d, enVar5.K, enVar5.I, enVar5.v0, false);
                    enVar5.f0 = enVar5.e0 == null && (!enVar5.o0 || enVar5.H0 > 15);
                    if (enVar5.e0 != null) {
                        int[] iArr = enVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            enVar5.e0.f();
                            enVar5.e0 = null;
                        }
                    }
                    enVar5.d();
                    enVar5.E();
                    if (enVar5.o0 && enVar5.e0 == null) {
                        int i2 = enVar5.H0;
                        enVar5.H0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            enVar5.y = z;
                            am.f3(new cn(enVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    enVar5.y = z;
                    am.f3(new cn(enVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    lf4.g(th, true);
                }
                if (enVar5.A0 != null) {
                    if (enVar5.w == null) {
                        if (enVar5.h.isEmpty()) {
                            enVar5.w = new bn(Bitmap.createBitmap(enVar5.k0, enVar5.j0, Bitmap.Config.ARGB_8888));
                        } else {
                            enVar5.w = (bn) enVar5.h.remove(0);
                        }
                    }
                    if (enVar5.B0 == null) {
                        enVar5.B0 = new o40();
                    }
                    System.currentTimeMillis();
                    o40 o40Var = enVar5.B0;
                    int i3 = o40Var.a;
                    ol0 ol0Var = enVar5.A0;
                    int g = ol0Var.g(ol0Var.i, enVar5.w.b);
                    o40Var.a = ol0Var.i;
                    if (ol0Var.q && !ol0Var.e.isEmpty()) {
                        int i4 = ol0Var.i + 1;
                        ol0Var.i = i4;
                        if (i4 >= ol0Var.e.size()) {
                            ol0Var.i = 0;
                        }
                    }
                    if (g != -1 && enVar5.B0.a < i3) {
                        enVar5.Q = true;
                    }
                    int[] iArr2 = enVar5.d;
                    bn bnVar2 = enVar5.w;
                    int max = enVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, enVar5.A0.e.size()));
                    bnVar2.e = max;
                    iArr2[3] = max;
                    enVar5.w.f = false;
                    if (enVar5.A0.h()) {
                        am.f3(enVar5.F0);
                    }
                    if (g == -1) {
                        am.f3(enVar5.C0);
                        return;
                    } else {
                        am.f3(enVar5.G0);
                        return;
                    }
                }
                if (enVar5.e0 == null) {
                    int[] iArr3 = enVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        am.f3(enVar5.C0);
                        return;
                    }
                }
                if (enVar5.w == null) {
                    int[] iArr4 = enVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (enVar5.h.isEmpty()) {
                                float f2 = enVar5.d[0];
                                float f3 = enVar5.n0;
                                enVar5.w = new bn(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                enVar5.w = (bn) enVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            lf4.g(th2, true);
                        }
                    }
                }
                if (enVar5.M >= 0) {
                    enVar5.d[3] = (int) enVar5.M;
                    long j = enVar5.M;
                    synchronized (enVar5.R) {
                        try {
                            enVar5.M = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = enVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    enVar5.e0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (enVar5.w != null) {
                    System.currentTimeMillis();
                    if (enVar5.e0.c(enVar5.w.b, false, enVar5.h0, enVar5.i0, enVar5.l0) == 0) {
                        am.f3(enVar5.C0);
                        return;
                    }
                    if (!enVar5.f) {
                        enVar5.f = enVar5.e0.a[7] == 1;
                    }
                    int i5 = enVar5.d[3];
                    if (i5 < enVar5.c) {
                        enVar5.Q = true;
                    }
                    if (objArr != false) {
                        enVar5.c = i5;
                    }
                    bn bnVar3 = enVar5.w;
                    bnVar3.e = i5;
                    bnVar3.f = enVar5.e0.a[6] == 1;
                }
                am.f3(enVar5.G0);
                return;
            case 8:
                en enVar6 = this.b;
                lg9 lg9Var = enVar6.t0;
                Iterator it2 = lg9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = enVar6.s0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((lg9Var.isEmpty() || enVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                en enVar7 = this.b;
                try {
                    enVar7.A0.c();
                } catch (Throwable th3) {
                    lf4.g(th3, true);
                }
                am.f3(new cn(enVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
