// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tn b;

    public /* synthetic */ rn(tn tnVar, byte b) {
        this.a = b;
        this.b = tnVar;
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
                tn tnVar = this.b;
                if (tnVar.F0 != null) {
                    wl0.d();
                    tnVar.F0 = null;
                }
                tnVar.E0 = false;
                tnVar.k();
                tnVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                tn tnVar2 = this.b;
                tnVar2.k();
                tnVar2.e = null;
                if (tnVar2.Q >= 0 && tnVar2.P == -1) {
                    tnVar2.Q = -1L;
                }
                tnVar2.x(false);
                tnVar2.t();
                return;
            case 5:
                tn tnVar3 = this.b;
                if (tnVar3.g0 || tnVar3.x || tnVar3.E0 || tnVar3.F0 != null) {
                    return;
                }
                tnVar3.k0 = System.currentTimeMillis();
                if (n39.V0 == null) {
                    n39.k();
                }
                tnVar3.E0 = true;
                tnVar3.e = null;
                wl0.A++;
                lp3 lp3Var = n39.V0;
                rn rnVar = new rn(tnVar3, (byte) 9);
                tnVar3.F0 = rnVar;
                lp3Var.postRunnable(rnVar);
                return;
            case 6:
                tn tnVar4 = this.b;
                tnVar4.k();
                if (tnVar4.w0 != null && tnVar4.R) {
                    sc4.I(tnVar4.N).c0(tnVar4.w0.c, false, false);
                }
                int i = tnVar4.S;
                if (i <= 0) {
                    tnVar4.R = true;
                } else {
                    tnVar4.S = i - 1;
                }
                if (tnVar4.J) {
                    tnVar4.J = false;
                } else {
                    tnVar4.I = true;
                }
                tnVar4.e = null;
                if (tnVar4.Q >= 0) {
                    tnVar4.r = tnVar4.w;
                    tnVar4.s = null;
                } else if (!tnVar4.b) {
                    tnVar4.r = tnVar4.w;
                } else if (tnVar4.r == null) {
                    qn qnVar = tnVar4.s;
                    if (qnVar == null) {
                        tnVar4.r = tnVar4.w;
                    } else {
                        tnVar4.r = qnVar;
                        tnVar4.s = tnVar4.w;
                    }
                } else {
                    tnVar4.s = tnVar4.w;
                }
                tnVar4.w = null;
                if (tnVar4.T) {
                    tnVar4.T = false;
                    tnVar4.A0++;
                    tnVar4.j();
                }
                if (tnVar4.d[3] < tnVar4.c) {
                    float f = tnVar4.k0;
                    tnVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (tnVar4.Q >= 0 && tnVar4.P == -1) {
                    tnVar4.Q = -1L;
                }
                tnVar4.c = tnVar4.d[3];
                Iterator it = tnVar4.u0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!tnVar4.f0 && tnVar4.H) || (tnVar4.n == null && tnVar4.r != null)) {
                    tnVar4.t();
                }
                tnVar4.x(false);
                return;
            case 7:
                tn tnVar5 = this.b;
                if (tnVar5.g0) {
                    pm.h3(tnVar5.H0);
                    return;
                }
                if (!tnVar5.y && tnVar5.h0 == null) {
                    tnVar5.h0 = AnimatedFileNative.a(tnVar5.K.getAbsolutePath(), tnVar5.d, tnVar5.N, tnVar5.L, tnVar5.w0, false);
                    tnVar5.i0 = tnVar5.h0 == null && (!tnVar5.r0 || tnVar5.I0 > 15);
                    if (tnVar5.h0 != null) {
                        int[] iArr = tnVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            tnVar5.h0.f();
                            tnVar5.h0 = null;
                        }
                    }
                    tnVar5.d();
                    tnVar5.E();
                    if (tnVar5.r0 && tnVar5.h0 == null) {
                        int i2 = tnVar5.I0;
                        tnVar5.I0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            tnVar5.y = z;
                            pm.h3(new rn(tnVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    tnVar5.y = z;
                    pm.h3(new rn(tnVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
                if (tnVar5.B0 != null) {
                    if (tnVar5.w == null) {
                        if (tnVar5.h.isEmpty()) {
                            tnVar5.w = new qn(Bitmap.createBitmap(tnVar5.n0, tnVar5.m0, Bitmap.Config.ARGB_8888));
                        } else {
                            tnVar5.w = (qn) tnVar5.h.remove(0);
                        }
                    }
                    if (tnVar5.C0 == null) {
                        tnVar5.C0 = new c50();
                    }
                    System.currentTimeMillis();
                    c50 c50Var = tnVar5.C0;
                    int i3 = c50Var.a;
                    wl0 wl0Var = tnVar5.B0;
                    int g = wl0Var.g(wl0Var.i, tnVar5.w.b);
                    c50Var.a = wl0Var.i;
                    if (wl0Var.q && !wl0Var.e.isEmpty()) {
                        int i4 = wl0Var.i + 1;
                        wl0Var.i = i4;
                        if (i4 >= wl0Var.e.size()) {
                            wl0Var.i = 0;
                        }
                    }
                    if (g != -1 && tnVar5.C0.a < i3) {
                        tnVar5.T = true;
                    }
                    int[] iArr2 = tnVar5.d;
                    qn qnVar2 = tnVar5.w;
                    int max = tnVar5.C0.a * Math.max(16, iArr2[4] / Math.max(1, tnVar5.B0.e.size()));
                    qnVar2.e = max;
                    iArr2[3] = max;
                    tnVar5.w.f = false;
                    if (tnVar5.B0.h()) {
                        pm.h3(tnVar5.G0);
                    }
                    if (g == -1) {
                        pm.h3(tnVar5.D0);
                        return;
                    } else {
                        pm.h3(tnVar5.H0);
                        return;
                    }
                }
                if (tnVar5.h0 == null) {
                    int[] iArr3 = tnVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        pm.h3(tnVar5.D0);
                        return;
                    }
                }
                if (tnVar5.w == null) {
                    int[] iArr4 = tnVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (tnVar5.h.isEmpty()) {
                                float f2 = tnVar5.d[0];
                                float f3 = tnVar5.q0;
                                tnVar5.w = new qn(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                tnVar5.w = (qn) tnVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            xc4.g(th2, true);
                        }
                    }
                }
                if (tnVar5.P >= 0) {
                    tnVar5.d[3] = (int) tnVar5.P;
                    long j = tnVar5.P;
                    synchronized (tnVar5.U) {
                        try {
                            tnVar5.P = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = tnVar5.w0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    tnVar5.h0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (tnVar5.w != null) {
                    System.currentTimeMillis();
                    if (tnVar5.h0.c(tnVar5.w.b, false, tnVar5.k0, tnVar5.l0, tnVar5.o0) == 0) {
                        pm.h3(tnVar5.D0);
                        return;
                    }
                    if (!tnVar5.f) {
                        tnVar5.f = tnVar5.h0.a[7] == 1;
                    }
                    int i5 = tnVar5.d[3];
                    if (i5 < tnVar5.c) {
                        tnVar5.T = true;
                    }
                    if (objArr != false) {
                        tnVar5.c = i5;
                    }
                    qn qnVar3 = tnVar5.w;
                    qnVar3.e = i5;
                    qnVar3.f = tnVar5.h0.a[6] == 1;
                }
                pm.h3(tnVar5.H0);
                return;
            case 8:
                tn tnVar6 = this.b;
                l99 l99Var = tnVar6.u0;
                Iterator it2 = l99Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = tnVar6.t0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((l99Var.isEmpty() || tnVar6.V) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                tn tnVar7 = this.b;
                try {
                    tnVar7.B0.c();
                } catch (Throwable th3) {
                    xc4.g(th3, true);
                }
                pm.h3(new rn(tnVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
