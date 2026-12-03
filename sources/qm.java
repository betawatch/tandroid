// default package

import android.graphics.Bitmap;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.ui.Components.AnimatedFileNative;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qm implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm b;

    public /* synthetic */ qm(sm smVar, byte b) {
        this.a = b;
        this.b = smVar;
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
                sm smVar = this.b;
                if (smVar.E0 != null) {
                    bl0.d();
                    smVar.E0 = null;
                }
                smVar.D0 = false;
                smVar.k();
                smVar.x(false);
                return;
            case 2:
                this.b.t();
                return;
            case 3:
                return;
            case 4:
                sm smVar2 = this.b;
                smVar2.k();
                smVar2.e = null;
                if (smVar2.N >= 0 && smVar2.M == -1) {
                    smVar2.N = -1L;
                }
                smVar2.x(false);
                smVar2.t();
                return;
            case 5:
                sm smVar3 = this.b;
                if (smVar3.d0 || smVar3.x || smVar3.D0 || smVar3.E0 != null) {
                    return;
                }
                smVar3.h0 = System.currentTimeMillis();
                if (k79.U0 == null) {
                    k79.k();
                }
                smVar3.D0 = true;
                smVar3.e = null;
                bl0.A++;
                vq3 vq3Var = k79.U0;
                qm qmVar = new qm(smVar3, (byte) 9);
                smVar3.E0 = qmVar;
                vq3Var.postRunnable(qmVar);
                return;
            case 6:
                sm smVar4 = this.b;
                smVar4.k();
                if (smVar4.v0 != null && smVar4.O) {
                    pe4.H(smVar4.K).b0(smVar4.v0.c, false, false);
                }
                int i = smVar4.P;
                if (i <= 0) {
                    smVar4.O = true;
                } else {
                    smVar4.P = i - 1;
                }
                if (smVar4.G) {
                    smVar4.G = false;
                } else {
                    smVar4.F = true;
                }
                smVar4.e = null;
                if (smVar4.N >= 0) {
                    smVar4.r = smVar4.w;
                    smVar4.s = null;
                } else if (!smVar4.b) {
                    smVar4.r = smVar4.w;
                } else if (smVar4.r == null) {
                    pm pmVar = smVar4.s;
                    if (pmVar == null) {
                        smVar4.r = smVar4.w;
                    } else {
                        smVar4.r = pmVar;
                        smVar4.s = smVar4.w;
                    }
                } else {
                    smVar4.s = smVar4.w;
                }
                smVar4.w = null;
                if (smVar4.Q) {
                    smVar4.Q = false;
                    smVar4.z0++;
                    smVar4.j();
                }
                if (smVar4.d[3] < smVar4.c) {
                    float f = smVar4.h0;
                    smVar4.c = f > 0.0f ? (int) (f * 1000.0f) : 0;
                }
                if (smVar4.N >= 0 && smVar4.M == -1) {
                    smVar4.N = -1L;
                }
                smVar4.c = smVar4.d[3];
                Iterator it = smVar4.t0.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).invalidate();
                }
                if ((!smVar4.c0 && smVar4.E) || (smVar4.n == null && smVar4.r != null)) {
                    smVar4.t();
                }
                smVar4.x(false);
                return;
            case 7:
                sm smVar5 = this.b;
                if (smVar5.d0) {
                    ol.d3(smVar5.G0);
                    return;
                }
                if (!smVar5.y && smVar5.e0 == null) {
                    smVar5.e0 = AnimatedFileNative.a(smVar5.H.getAbsolutePath(), smVar5.d, smVar5.K, smVar5.I, smVar5.v0, false);
                    smVar5.f0 = smVar5.e0 == null && (!smVar5.o0 || smVar5.H0 > 15);
                    if (smVar5.e0 != null) {
                        int[] iArr = smVar5.d;
                        if (iArr[0] > 3840 || iArr[1] > 3840) {
                            smVar5.e0.f();
                            smVar5.e0 = null;
                        }
                    }
                    smVar5.d();
                    smVar5.E();
                    if (smVar5.o0 && smVar5.e0 == null) {
                        int i2 = smVar5.H0;
                        smVar5.H0 = i2 + 1;
                        if (i2 <= 15) {
                            z = false;
                            smVar5.y = z;
                            ol.d3(new qm(smVar5, objArr2 == true ? 1 : 0));
                        }
                    }
                    z = true;
                    smVar5.y = z;
                    ol.d3(new qm(smVar5, objArr2 == true ? 1 : 0));
                }
                try {
                } catch (Throwable th) {
                    ue4.g(th, true);
                }
                if (smVar5.A0 != null) {
                    if (smVar5.w == null) {
                        if (smVar5.h.isEmpty()) {
                            smVar5.w = new pm(Bitmap.createBitmap(smVar5.k0, smVar5.j0, Bitmap.Config.ARGB_8888));
                        } else {
                            smVar5.w = (pm) smVar5.h.remove(0);
                        }
                    }
                    if (smVar5.B0 == null) {
                        smVar5.B0 = new d40();
                    }
                    System.currentTimeMillis();
                    d40 d40Var = smVar5.B0;
                    int i3 = d40Var.a;
                    bl0 bl0Var = smVar5.A0;
                    int g = bl0Var.g(bl0Var.i, smVar5.w.b);
                    d40Var.a = bl0Var.i;
                    if (bl0Var.q && !bl0Var.e.isEmpty()) {
                        int i4 = bl0Var.i + 1;
                        bl0Var.i = i4;
                        if (i4 >= bl0Var.e.size()) {
                            bl0Var.i = 0;
                        }
                    }
                    if (g != -1 && smVar5.B0.a < i3) {
                        smVar5.Q = true;
                    }
                    int[] iArr2 = smVar5.d;
                    pm pmVar2 = smVar5.w;
                    int max = smVar5.B0.a * Math.max(16, iArr2[4] / Math.max(1, smVar5.A0.e.size()));
                    pmVar2.e = max;
                    iArr2[3] = max;
                    smVar5.w.f = false;
                    if (smVar5.A0.h()) {
                        ol.d3(smVar5.F0);
                    }
                    if (g == -1) {
                        ol.d3(smVar5.C0);
                        return;
                    } else {
                        ol.d3(smVar5.G0);
                        return;
                    }
                }
                if (smVar5.e0 == null) {
                    int[] iArr3 = smVar5.d;
                    if (iArr3[0] != 0 && iArr3[1] != 0) {
                        ol.d3(smVar5.C0);
                        return;
                    }
                }
                if (smVar5.w == null) {
                    int[] iArr4 = smVar5.d;
                    if (iArr4[0] > 0 && iArr4[1] > 0) {
                        try {
                            if (smVar5.h.isEmpty()) {
                                float f2 = smVar5.d[0];
                                float f3 = smVar5.n0;
                                smVar5.w = new pm(Bitmap.createBitmap((int) (f2 * f3), (int) (r0[1] * f3), Bitmap.Config.ARGB_8888));
                            } else {
                                smVar5.w = (pm) smVar5.h.remove(0);
                            }
                        } catch (Throwable th2) {
                            ue4.g(th2, true);
                        }
                    }
                }
                if (smVar5.M >= 0) {
                    smVar5.d[3] = (int) smVar5.M;
                    long j = smVar5.M;
                    synchronized (smVar5.R) {
                        try {
                            smVar5.M = -1L;
                        } finally {
                        }
                    }
                    AnimatedFileDrawableStream animatedFileDrawableStream = smVar5.v0;
                    if (animatedFileDrawableStream != null) {
                        animatedFileDrawableStream.d();
                    }
                    smVar5.e0.g(j, true);
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (smVar5.w != null) {
                    System.currentTimeMillis();
                    if (smVar5.e0.c(smVar5.w.b, false, smVar5.h0, smVar5.i0, smVar5.l0) == 0) {
                        ol.d3(smVar5.C0);
                        return;
                    }
                    if (!smVar5.f) {
                        smVar5.f = smVar5.e0.a[7] == 1;
                    }
                    int i5 = smVar5.d[3];
                    if (i5 < smVar5.c) {
                        smVar5.Q = true;
                    }
                    if (objArr != false) {
                        smVar5.c = i5;
                    }
                    pm pmVar3 = smVar5.w;
                    pmVar3.e = i5;
                    pmVar3.f = smVar5.e0.a[6] == 1;
                }
                ol.d3(smVar5.G0);
                return;
            case 8:
                sm smVar6 = this.b;
                ae9 ae9Var = smVar6.t0;
                Iterator it2 = ae9Var.iterator();
                while (it2.hasNext()) {
                    ((View) it2.next()).invalidate();
                }
                WeakReference weakReference = smVar6.s0;
                View view = weakReference != null ? (View) weakReference.get() : null;
                if ((ae9Var.isEmpty() || smVar6.S) && view != null) {
                    view.invalidate();
                    return;
                }
                return;
            default:
                sm smVar7 = this.b;
                try {
                    smVar7.A0.c();
                } catch (Throwable th3) {
                    ue4.g(th3, true);
                }
                ol.d3(new qm(smVar7, b));
                return;
        }
    }

    private final void a() {
    }
}
