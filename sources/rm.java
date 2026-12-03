// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm b;

    public /* synthetic */ rm(tm tmVar, byte b) {
        this.a = b;
        this.b = tmVar;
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
                tm tmVar = this.b;
                if (tmVar.E0 != null) {
                    cl0.d();
                    tmVar.E0 = null;
                }
                tmVar.D0 = false;
                tmVar.k();
                tmVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                tm tmVar2 = this.b;
                tmVar2.k();
                tmVar2.e = null;
                if (tmVar2.N >= 0 && tmVar2.M == -1) {
                    tmVar2.N = -1L;
                }
                tmVar2.x(false);
                tmVar2.t();
                return;
            case 5:
                tm tmVar3 = this.b;
                if (tmVar3.d0 || tmVar3.x || tmVar3.D0 || tmVar3.E0 != null) {
                    return;
                }
                tmVar3.h0 = System.currentTimeMillis();
                if (l79.U0 == null) {
                    l79.k();
                }
                tmVar3.D0 = true;
                tmVar3.e = null;
                cl0.A++;
                wq3 wq3Var = l79.U0;
                rm rmVar = new rm(tmVar3, (byte) 9);
                tmVar3.E0 = rmVar;
                wq3Var.postRunnable(rmVar);
                return;
            case 6:
                tm tmVar4 = this.b;
                tmVar4.k();
                if (tmVar4.v0 != null && tmVar4.O) {
                    qe4.H(tmVar4.K).b0(tmVar4.v0.c, false, false);
                }
                int i = tmVar4.P;
                if (i <= 0) {
                    tmVar4.O = true;
                } else {
                    tmVar4.P = i - 1;
                }
                if (tmVar4.G) {
                    tmVar4.G = false;
                } else {
                    tmVar4.F = true;
                }
                tmVar4.e = null;
                if (tmVar4.N >= 0) {
                    tmVar4.r = tmVar4.w;
                    tmVar4.s = null;
                } else if (!tmVar4.b) {
                    tmVar4.r = tmVar4.w;
                } else if (tmVar4.r == null) {
                    qm qmVar = tmVar4.s;
                    if (qmVar == null) {
                        tmVar4.r = tmVar4.w;
                    } else {
                        tmVar4.r = qmVar;
                        tmVar4.s = tmVar4.w;
                    }
                } else {
                    tmVar4.s = tmVar4.w;
                }
                tmVar4.w = null;
                if (tmVar4.Q) {
                    tmVar4.Q = false;
                    tmVar4.z0++;
                    tmVar4.j();
                }
                if (tmVar4.d[3] < tmVar4.c) {
                    float f = tmVar4.h0;
                    tmVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (tmVar4.N >= 0 && tmVar4.M == -1) {
                    tmVar4.N = -1L;
                }
                tmVar4.c = tmVar4.d[3];
                Iterator it = tmVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!tmVar4.c0 && tmVar4.E) || (tmVar4.n == null && tmVar4.r != null)) {
                    tmVar4.t();
                }
                tmVar4.x(false);
                return;
            case 7:
                tm tmVar5 = this.b;
                if (tmVar5.d0) {
                    pl.e3(tmVar5.G0);
                    return;
                }
                if (!tmVar5.y && tmVar5.e0 == null) {
                    tmVar5.e0 = AnimatedFileNative.a(tmVar5.H.getAbsolutePath(), tmVar5.d, tmVar5.K, tmVar5.I, tmVar5.v0, false);
                    tmVar5.f0 = tmVar5.e0 == null && (!tmVar5.o0 || tmVar5.H0 > 15);
                    if (tmVar5.e0 != null) {
                        int[] iArr = tmVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            tmVar5.e0.f();
                            tmVar5.e0 = null;
                        }
                    }
                    tmVar5.d();
                    tmVar5.E();
                    if (tmVar5.o0 && tmVar5.e0 == null) {
                        int i2 = tmVar5.H0;
                        tmVar5.H0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            tmVar5.y = z;
                            pl.e3(new rm(tmVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    tmVar5.y = z;
                    pl.e3(new rm(tmVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    ve4.g(th, true);
                }
                if (tmVar5.A0 != null) {
                    if (tmVar5.w == null) {
                        if (tmVar5.h.isEmpty()) {
                            tmVar5.w = new qm(Bitmap.createBitmap(tmVar5.k0, tmVar5.j0, Bitmap.Config.ARGB_8888));
                        } else {
                            tmVar5.w = (qm) tmVar5.h.remove(0);
                        }
                    }
                    if (tmVar5.B0 == null) {
                        tmVar5.B0 = new e40();
                    }
                    System.currentTimeMillis();
                    e40 e40Var = tmVar5.B0;
                    int i3 = e40Var.a;
                    cl0 cl0Var = tmVar5.A0;
                    int g = cl0Var.g(cl0Var.i, tmVar5.w.b);
                    e40Var.a = cl0Var.i;
                    if (cl0Var.q && !cl0Var.e.isEmpty()) {
                        int i4 = cl0Var.i + 1;
                        cl0Var.i = i4;
                        if (i4 >= cl0Var.e.size()) {
                            cl0Var.i = 0;
                        }
                    }
                    if (g != -1 && tmVar5.B0.a < i3) {
                        tmVar5.Q = true;
                    }
                    int[] iArr2 = tmVar5.d;
                    qm qmVar2 = tmVar5.w;
                    int max = tmVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, tmVar5.A0.e.size()));
                    qmVar2.e = max;
                    iArr2[3] = max;
                    tmVar5.w.f = false;
                    if (tmVar5.A0.h()) {
                        pl.e3(tmVar5.F0);
                    }
                    if (g == -1) {
                        pl.e3(tmVar5.C0);
                        return;
                    } else {
                        pl.e3(tmVar5.G0);
                        return;
                    }
                }
                if (tmVar5.e0 == null) {
                    int[] iArr3 = tmVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        pl.e3(tmVar5.C0);
                        return;
                    }
                }
                if (tmVar5.w == null) {
                    int[] iArr4 = tmVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (tmVar5.h.isEmpty()) {
                                float f2 = tmVar5.d[0];
                                float f3 = tmVar5.n0;
                                tmVar5.w = new qm(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                tmVar5.w = (qm) tmVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            ve4.g(th2, true);
                        }
                    }
                }
                if (tmVar5.M >= 0) {
                    tmVar5.d[3] = (int) tmVar5.M;
                    long j = tmVar5.M;
                    synchronized (tmVar5.R) {
                        try {
                            tmVar5.M = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = tmVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    tmVar5.e0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (tmVar5.w != null) {
                    System.currentTimeMillis();
                    if (tmVar5.e0.c(tmVar5.w.b, false, tmVar5.h0, tmVar5.i0, tmVar5.l0) == 0) {
                        pl.e3(tmVar5.C0);
                        return;
                    }
                    if (!tmVar5.f) {
                        tmVar5.f = tmVar5.e0.a[7] == 1;
                    }
                    int i5 = tmVar5.d[3];
                    if (i5 < tmVar5.c) {
                        tmVar5.Q = true;
                    }
                    if (objArr != false) {
                        tmVar5.c = i5;
                    }
                    qm qmVar3 = tmVar5.w;
                    qmVar3.e = i5;
                    qmVar3.f = tmVar5.e0.a[6] == 1;
                }
                pl.e3(tmVar5.G0);
                return;
            case 8:
                tm tmVar6 = this.b;
                be9 be9Var = tmVar6.t0;
                Iterator it2 = be9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = tmVar6.s0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((be9Var.isEmpty() || tmVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                tm tmVar7 = this.b;
                try {
                    tmVar7.A0.c();
                } catch (Throwable th3) {
                    ve4.g(th3, true);
                }
                pl.e3(new rm(tmVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
