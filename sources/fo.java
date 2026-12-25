// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho b;

    public /* synthetic */ fo(ho hoVar, byte b) {
        this.a = b;
        this.b = hoVar;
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
                ho hoVar = this.b;
                if (hoVar.F0 != null) {
                    en0.d();
                    hoVar.F0 = null;
                }
                hoVar.E0 = false;
                hoVar.k();
                hoVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                ho hoVar2 = this.b;
                hoVar2.k();
                hoVar2.e = null;
                if (hoVar2.Q >= 0 && hoVar2.P == -1) {
                    hoVar2.Q = -1L;
                }
                hoVar2.x(false);
                hoVar2.t();
                return;
            case 5:
                ho hoVar3 = this.b;
                if (hoVar3.g0 || hoVar3.x || hoVar3.E0 || hoVar3.F0 != null) {
                    return;
                }
                hoVar3.k0 = System.currentTimeMillis();
                if (vi9.V0 == null) {
                    vi9.k();
                }
                hoVar3.E0 = true;
                hoVar3.e = null;
                en0.A++;
                ov3 ov3Var = vi9.V0;
                fo foVar = new fo(hoVar3, (byte) 9);
                hoVar3.F0 = foVar;
                ov3Var.postRunnable(foVar);
                return;
            case 6:
                ho hoVar4 = this.b;
                hoVar4.k();
                if (hoVar4.w0 != null && hoVar4.R) {
                    mk4.I(hoVar4.N).c0(hoVar4.w0.c, false, false);
                }
                int i = hoVar4.S;
                if (i <= 0) {
                    hoVar4.R = true;
                } else {
                    hoVar4.S = i - 1;
                }
                if (hoVar4.J) {
                    hoVar4.J = false;
                } else {
                    hoVar4.I = true;
                }
                hoVar4.e = null;
                if (hoVar4.Q >= 0) {
                    hoVar4.r = hoVar4.w;
                    hoVar4.s = null;
                } else if (!hoVar4.b) {
                    hoVar4.r = hoVar4.w;
                } else if (hoVar4.r == null) {
                    eo eoVar = hoVar4.s;
                    if (eoVar == null) {
                        hoVar4.r = hoVar4.w;
                    } else {
                        hoVar4.r = eoVar;
                        hoVar4.s = hoVar4.w;
                    }
                } else {
                    hoVar4.s = hoVar4.w;
                }
                hoVar4.w = null;
                if (hoVar4.T) {
                    hoVar4.T = false;
                    hoVar4.A0++;
                    hoVar4.j();
                }
                if (hoVar4.d[3] < hoVar4.c) {
                    float f = hoVar4.k0;
                    hoVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (hoVar4.Q >= 0 && hoVar4.P == -1) {
                    hoVar4.Q = -1L;
                }
                hoVar4.c = hoVar4.d[3];
                Iterator it = hoVar4.u0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!hoVar4.f0 && hoVar4.H) || (hoVar4.n == null && hoVar4.r != null)) {
                    hoVar4.t();
                }
                hoVar4.x(false);
                return;
            case 7:
                ho hoVar5 = this.b;
                if (hoVar5.g0) {
                    cn.g3(hoVar5.H0);
                    return;
                }
                if (!hoVar5.y && hoVar5.h0 == null) {
                    hoVar5.h0 = AnimatedFileNative.a(hoVar5.K.getAbsolutePath(), hoVar5.d, hoVar5.N, hoVar5.L, hoVar5.w0, false);
                    hoVar5.i0 = hoVar5.h0 == null && (!hoVar5.r0 || hoVar5.I0 > 15);
                    if (hoVar5.h0 != null) {
                        int[] iArr = hoVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            hoVar5.h0.f();
                            hoVar5.h0 = null;
                        }
                    }
                    hoVar5.d();
                    hoVar5.E();
                    if (hoVar5.r0 && hoVar5.h0 == null) {
                        int i2 = hoVar5.I0;
                        hoVar5.I0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            hoVar5.y = z;
                            cn.g3(new fo(hoVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    hoVar5.y = z;
                    cn.g3(new fo(hoVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    rk4.g(th, true);
                }
                if (hoVar5.B0 != null) {
                    if (hoVar5.w == null) {
                        if (hoVar5.h.isEmpty()) {
                            hoVar5.w = new eo(Bitmap.createBitmap(hoVar5.n0, hoVar5.m0, Bitmap.Config.ARGB_8888));
                        } else {
                            hoVar5.w = (eo) hoVar5.h.remove(0);
                        }
                    }
                    if (hoVar5.C0 == null) {
                        hoVar5.C0 = new z50();
                    }
                    System.currentTimeMillis();
                    z50 z50Var = hoVar5.C0;
                    int i3 = z50Var.a;
                    en0 en0Var = hoVar5.B0;
                    int g = en0Var.g(en0Var.i, hoVar5.w.b);
                    z50Var.a = en0Var.i;
                    if (en0Var.q && !en0Var.e.isEmpty()) {
                        int i4 = en0Var.i + 1;
                        en0Var.i = i4;
                        if (i4 >= en0Var.e.size()) {
                            en0Var.i = 0;
                        }
                    }
                    if (g != -1 && hoVar5.C0.a < i3) {
                        hoVar5.T = true;
                    }
                    int[] iArr2 = hoVar5.d;
                    eo eoVar2 = hoVar5.w;
                    int max = hoVar5.C0.a * Math.max(16, iArr2[4] / Math.max(1, hoVar5.B0.e.size()));
                    eoVar2.e = max;
                    iArr2[3] = max;
                    hoVar5.w.f = false;
                    if (hoVar5.B0.h()) {
                        cn.g3(hoVar5.G0);
                    }
                    if (g == -1) {
                        cn.g3(hoVar5.D0);
                        return;
                    } else {
                        cn.g3(hoVar5.H0);
                        return;
                    }
                }
                if (hoVar5.h0 == null) {
                    int[] iArr3 = hoVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        cn.g3(hoVar5.D0);
                        return;
                    }
                }
                if (hoVar5.w == null) {
                    int[] iArr4 = hoVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (hoVar5.h.isEmpty()) {
                                float f2 = hoVar5.d[0];
                                float f3 = hoVar5.q0;
                                hoVar5.w = new eo(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                hoVar5.w = (eo) hoVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            rk4.g(th2, true);
                        }
                    }
                }
                if (hoVar5.P >= 0) {
                    hoVar5.d[3] = (int) hoVar5.P;
                    long j = hoVar5.P;
                    synchronized (hoVar5.U) {
                        try {
                            hoVar5.P = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = hoVar5.w0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    hoVar5.h0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (hoVar5.w != null) {
                    System.currentTimeMillis();
                    if (hoVar5.h0.c(hoVar5.w.b, false, hoVar5.k0, hoVar5.l0, hoVar5.o0) == 0) {
                        cn.g3(hoVar5.D0);
                        return;
                    }
                    if (!hoVar5.f) {
                        hoVar5.f = hoVar5.h0.a[7] == 1;
                    }
                    int i5 = hoVar5.d[3];
                    if (i5 < hoVar5.c) {
                        hoVar5.T = true;
                    }
                    if (objArr != false) {
                        hoVar5.c = i5;
                    }
                    eo eoVar3 = hoVar5.w;
                    eoVar3.e = i5;
                    eoVar3.f = hoVar5.h0.a[6] == 1;
                }
                cn.g3(hoVar5.H0);
                return;
            case 8:
                ho hoVar6 = this.b;
                hp9 hp9Var = hoVar6.u0;
                Iterator it2 = hp9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = hoVar6.t0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((hp9Var.isEmpty() || hoVar6.V) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                ho hoVar7 = this.b;
                try {
                    hoVar7.B0.c();
                } catch (Throwable th3) {
                    rk4.g(th3, true);
                }
                cn.g3(new fo(hoVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
