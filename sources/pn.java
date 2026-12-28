// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pn implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn b;

    public /* synthetic */ pn(rn rnVar, byte b) {
        this.a = b;
        this.b = rnVar;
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
                rn rnVar = this.b;
                if (rnVar.F0 != null) {
                    fm0.d();
                    rnVar.F0 = null;
                }
                rnVar.E0 = false;
                rnVar.k();
                rnVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                rn rnVar2 = this.b;
                rnVar2.k();
                rnVar2.e = null;
                if (rnVar2.Q >= 0 && rnVar2.P == -1) {
                    rnVar2.Q = -1L;
                }
                rnVar2.x(false);
                rnVar2.t();
                return;
            case 5:
                rn rnVar3 = this.b;
                if (rnVar3.g0 || rnVar3.x || rnVar3.E0 || rnVar3.F0 != null) {
                    return;
                }
                rnVar3.k0 = System.currentTimeMillis();
                if (pa9.V0 == null) {
                    pa9.k();
                }
                rnVar3.E0 = true;
                rnVar3.e = null;
                fm0.A++;
                js3 js3Var = pa9.V0;
                pn pnVar = new pn(rnVar3, (byte) 9);
                rnVar3.F0 = pnVar;
                js3Var.postRunnable(pnVar);
                return;
            case 6:
                rn rnVar4 = this.b;
                rnVar4.k();
                if (rnVar4.w0 != null && rnVar4.R) {
                    og4.I(rnVar4.N).c0(rnVar4.w0.c, false, false);
                }
                int i = rnVar4.S;
                if (i <= 0) {
                    rnVar4.R = true;
                } else {
                    rnVar4.S = i - 1;
                }
                if (rnVar4.J) {
                    rnVar4.J = false;
                } else {
                    rnVar4.I = true;
                }
                rnVar4.e = null;
                if (rnVar4.Q >= 0) {
                    rnVar4.r = rnVar4.w;
                    rnVar4.s = null;
                } else if (!rnVar4.b) {
                    rnVar4.r = rnVar4.w;
                } else if (rnVar4.r == null) {
                    on onVar = rnVar4.s;
                    if (onVar == null) {
                        rnVar4.r = rnVar4.w;
                    } else {
                        rnVar4.r = onVar;
                        rnVar4.s = rnVar4.w;
                    }
                } else {
                    rnVar4.s = rnVar4.w;
                }
                rnVar4.w = null;
                if (rnVar4.T) {
                    rnVar4.T = false;
                    rnVar4.A0++;
                    rnVar4.j();
                }
                if (rnVar4.d[3] < rnVar4.c) {
                    float f = rnVar4.k0;
                    rnVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (rnVar4.Q >= 0 && rnVar4.P == -1) {
                    rnVar4.Q = -1L;
                }
                rnVar4.c = rnVar4.d[3];
                Iterator it = rnVar4.u0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!rnVar4.f0 && rnVar4.H) || (rnVar4.n == null && rnVar4.r != null)) {
                    rnVar4.t();
                }
                rnVar4.x(false);
                return;
            case 7:
                rn rnVar5 = this.b;
                if (rnVar5.g0) {
                    nm.h3(rnVar5.H0);
                    return;
                }
                if (!rnVar5.y && rnVar5.h0 == null) {
                    rnVar5.h0 = AnimatedFileNative.a(rnVar5.K.getAbsolutePath(), rnVar5.d, rnVar5.N, rnVar5.L, rnVar5.w0, false);
                    rnVar5.i0 = rnVar5.h0 == null && (!rnVar5.r0 || rnVar5.I0 > 15);
                    if (rnVar5.h0 != null) {
                        int[] iArr = rnVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            rnVar5.h0.f();
                            rnVar5.h0 = null;
                        }
                    }
                    rnVar5.d();
                    rnVar5.E();
                    if (rnVar5.r0 && rnVar5.h0 == null) {
                        int i2 = rnVar5.I0;
                        rnVar5.I0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            rnVar5.y = z;
                            nm.h3(new pn(rnVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    rnVar5.y = z;
                    nm.h3(new pn(rnVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
                if (rnVar5.B0 != null) {
                    if (rnVar5.w == null) {
                        if (rnVar5.h.isEmpty()) {
                            rnVar5.w = new on(Bitmap.createBitmap(rnVar5.n0, rnVar5.m0, Bitmap.Config.ARGB_8888));
                        } else {
                            rnVar5.w = (on) rnVar5.h.remove(0);
                        }
                    }
                    if (rnVar5.C0 == null) {
                        rnVar5.C0 = new i50();
                    }
                    System.currentTimeMillis();
                    i50 i50Var = rnVar5.C0;
                    int i3 = i50Var.a;
                    fm0 fm0Var = rnVar5.B0;
                    int g = fm0Var.g(fm0Var.i, rnVar5.w.b);
                    i50Var.a = fm0Var.i;
                    if (fm0Var.q && !fm0Var.e.isEmpty()) {
                        int i4 = fm0Var.i + 1;
                        fm0Var.i = i4;
                        if (i4 >= fm0Var.e.size()) {
                            fm0Var.i = 0;
                        }
                    }
                    if (g != -1 && rnVar5.C0.a < i3) {
                        rnVar5.T = true;
                    }
                    int[] iArr2 = rnVar5.d;
                    on onVar2 = rnVar5.w;
                    int max = rnVar5.C0.a * Math.max(16, iArr2[4] / Math.max(1, rnVar5.B0.e.size()));
                    onVar2.e = max;
                    iArr2[3] = max;
                    rnVar5.w.f = false;
                    if (rnVar5.B0.h()) {
                        nm.h3(rnVar5.G0);
                    }
                    if (g == -1) {
                        nm.h3(rnVar5.D0);
                        return;
                    } else {
                        nm.h3(rnVar5.H0);
                        return;
                    }
                }
                if (rnVar5.h0 == null) {
                    int[] iArr3 = rnVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        nm.h3(rnVar5.D0);
                        return;
                    }
                }
                if (rnVar5.w == null) {
                    int[] iArr4 = rnVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (rnVar5.h.isEmpty()) {
                                float f2 = rnVar5.d[0];
                                float f3 = rnVar5.q0;
                                rnVar5.w = new on(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                rnVar5.w = (on) rnVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            tg4.g(th2, true);
                        }
                    }
                }
                if (rnVar5.P >= 0) {
                    rnVar5.d[3] = (int) rnVar5.P;
                    long j = rnVar5.P;
                    synchronized (rnVar5.U) {
                        try {
                            rnVar5.P = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = rnVar5.w0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    rnVar5.h0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (rnVar5.w != null) {
                    System.currentTimeMillis();
                    if (rnVar5.h0.c(rnVar5.w.b, false, rnVar5.k0, rnVar5.l0, rnVar5.o0) == 0) {
                        nm.h3(rnVar5.D0);
                        return;
                    }
                    if (!rnVar5.f) {
                        rnVar5.f = rnVar5.h0.a[7] == 1;
                    }
                    int i5 = rnVar5.d[3];
                    if (i5 < rnVar5.c) {
                        rnVar5.T = true;
                    }
                    if (objArr != false) {
                        rnVar5.c = i5;
                    }
                    on onVar3 = rnVar5.w;
                    onVar3.e = i5;
                    onVar3.f = rnVar5.h0.a[6] == 1;
                }
                nm.h3(rnVar5.H0);
                return;
            case 8:
                rn rnVar6 = this.b;
                wg9 wg9Var = rnVar6.u0;
                Iterator it2 = wg9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = rnVar6.t0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((wg9Var.isEmpty() || rnVar6.V) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                rn rnVar7 = this.b;
                try {
                    rnVar7.B0.c();
                } catch (Throwable th3) {
                    tg4.g(th3, true);
                }
                nm.h3(new pn(rnVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
