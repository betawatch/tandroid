// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ot8 implements lsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ ot8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // lsc
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                rt8 rt8Var = (rt8) callback;
                ArrayList arrayList = rt8Var.j1;
                if (((nu8) arrayList.get(i)).a == 0) {
                    rt8Var.D1.setTitle(hi6.M0(2131751308, null));
                    rt8Var.D1.requestLayout();
                } else if (((nu8) arrayList.get(i)).a == 14) {
                    rt8Var.D1.setTitle(hi6.M0(2131743363, null));
                    rt8Var.D1.requestLayout();
                } else if (((nu8) arrayList.get(i)).a == 40) {
                    rt8Var.D1.setTitle(hi6.M0(2131750796, null));
                    rt8Var.D1.requestLayout();
                } else if (((nu8) arrayList.get(i)).a == 28) {
                    rt8Var.D1.setTitle(hi6.M0(2131743808, null));
                    rt8Var.D1.requestLayout();
                }
                d();
                break;
            default:
                nmb nmbVar = (nmb) this.b;
                dmb dmbVar = (dmb) callback;
                ef8 currentPeerView = dmbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((emb) dmbVar.C0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    dmbVar.F();
                    jmb jmbVar = nmbVar.u0;
                    if (jmbVar != null) {
                        if (i >= 3) {
                            if (i > dmbVar.A0.b() - 4) {
                                nmbVar.u0.i(true);
                                break;
                            }
                        } else {
                            jmbVar.i(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // lsc
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) this.b;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                rt8 rt8Var = (rt8) callback;
                rt8Var.w1 = i;
                rt8Var.x1 = i2 > 0 ? i + 1 : i - 1;
                rt8Var.y1 = f;
                d();
                break;
            default:
                dmb dmbVar = (dmb) callback;
                dmbVar.J0 = i;
                dmbVar.K0 = i2 > 0 ? i + 1 : i - 1;
                dmbVar.L0 = f;
                long j = dlc.h(dmbVar.z0).n;
                int i3 = dmbVar.J0;
                if (i3 >= 0 && (dmbVar.y0 != null ? dmbVar.x0 == j : !(i3 >= dmbVar.B0.size() || ((Long) dmbVar.B0.get(dmbVar.J0)).longValue() != j))) {
                    ((emb) dmbVar.C0).d(1.0f - dmbVar.L0);
                    break;
                } else {
                    int i4 = dmbVar.K0;
                    if (i4 >= 0 && (dmbVar.y0 != null ? dmbVar.x0 == j : !(i4 >= dmbVar.B0.size() || ((Long) dmbVar.B0.get(dmbVar.K0)).longValue() != j))) {
                        ((emb) dmbVar.C0).d(dmbVar.L0);
                        break;
                    } else {
                        ((emb) dmbVar.C0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // lsc
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                dmb dmbVar = (dmb) this.c;
                ((emb) dmbVar.C0).d.U();
                Runnable runnable = dmbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    dmbVar.H0 = null;
                }
                dmbVar.G0 = i;
                nmb nmbVar = dmbVar.S0;
                if (nmbVar.o0.G0 == 1) {
                    bm.r(nmbVar.b1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        rt8 rt8Var = (rt8) this.c;
        nt8 nt8Var = rt8Var.n1;
        ArrayList arrayList = rt8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= nt8Var.getChildCount()) {
                break;
            }
            qt8 qt8Var = (qt8) nt8Var.getChildAt(i);
            if (!rt8Var.r1 || !(qt8Var.f instanceof ft8)) {
                int i2 = qt8Var.a;
                h38 h38Var = qt8Var.e;
                if (i2 == rt8Var.w1) {
                    f = (-qt8Var.getMeasuredWidth()) * rt8Var.y1;
                    h38Var.setOffset(f);
                } else if (i2 == rt8Var.x1) {
                    f = ((-qt8Var.getMeasuredWidth()) * rt8Var.y1) + qt8Var.getMeasuredWidth();
                    h38Var.setOffset(f);
                } else {
                    h38Var.setOffset(qt8Var.getMeasuredWidth());
                }
            }
            if (qt8Var.f instanceof ft8) {
                qt8Var.setTranslationX(-f);
                qt8Var.b.setTranslationX(f);
                qt8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = rt8Var.w1;
        byte b3 = 14;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((nu8) arrayList.get(rt8Var.w1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = rt8Var.x1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((nu8) arrayList.get(rt8Var.x1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                rt8Var.l1 = 1.0f;
                float f2 = rt8Var.y1;
                f = f2 == 0.0f ? 1.0f : f2;
                rt8Var.k1 = f;
                rt8Var.m1 = true;
            } else {
                f = 1.0f - rt8Var.y1;
                rt8Var.k1 = f;
                rt8Var.l1 = f;
                rt8Var.m1 = true;
            }
        } else if (z2) {
            f = rt8Var.y1;
            rt8Var.k1 = f;
            rt8Var.l1 = f;
            rt8Var.m1 = false;
        } else {
            rt8Var.k1 = 0.0f;
            rt8Var.l1 = 0.0f;
            rt8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != rt8Var.A1) {
            rt8Var.A1 = i5;
            rt8Var.o1.invalidate();
            bm.f3(new gl8(this, b3));
        }
    }

    private final void e(int i) {
    }
}
