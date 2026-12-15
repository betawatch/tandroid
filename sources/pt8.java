// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pt8 implements nsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ pt8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // nsc
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                st8 st8Var = (st8) callback;
                ArrayList arrayList = st8Var.j1;
                if (((ou8) arrayList.get(i)).a == 0) {
                    st8Var.D1.setTitle(ii6.M0(2131751308, null));
                    st8Var.D1.requestLayout();
                } else if (((ou8) arrayList.get(i)).a == 14) {
                    st8Var.D1.setTitle(ii6.M0(2131743363, null));
                    st8Var.D1.requestLayout();
                } else if (((ou8) arrayList.get(i)).a == 40) {
                    st8Var.D1.setTitle(ii6.M0(2131750796, null));
                    st8Var.D1.requestLayout();
                } else if (((ou8) arrayList.get(i)).a == 28) {
                    st8Var.D1.setTitle(ii6.M0(2131743808, null));
                    st8Var.D1.requestLayout();
                }
                d();
                break;
            default:
                qmb qmbVar = (qmb) this.b;
                gmb gmbVar = (gmb) callback;
                ff8 currentPeerView = gmbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((hmb) gmbVar.C0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    gmbVar.F();
                    mmb mmbVar = qmbVar.u0;
                    if (mmbVar != null) {
                        if (i >= 3) {
                            if (i > gmbVar.A0.b() - 4) {
                                qmbVar.u0.i(true);
                                break;
                            }
                        } else {
                            mmbVar.i(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // nsc
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                hy0 hy0Var = (hy0) this.b;
                hy0Var.b = f;
                hy0Var.c = i;
                hy0Var.invalidate();
                st8 st8Var = (st8) callback;
                st8Var.w1 = i;
                st8Var.x1 = i2 > 0 ? i + 1 : i - 1;
                st8Var.y1 = f;
                d();
                break;
            default:
                gmb gmbVar = (gmb) callback;
                gmbVar.J0 = i;
                gmbVar.K0 = i2 > 0 ? i + 1 : i - 1;
                gmbVar.L0 = f;
                long j = glc.h(gmbVar.z0).n;
                int i3 = gmbVar.J0;
                if (i3 >= 0 && (gmbVar.y0 != null ? gmbVar.x0 == j : !(i3 >= gmbVar.B0.size() || ((Long) gmbVar.B0.get(gmbVar.J0)).longValue() != j))) {
                    ((hmb) gmbVar.C0).d(1.0f - gmbVar.L0);
                    break;
                } else {
                    int i4 = gmbVar.K0;
                    if (i4 >= 0 && (gmbVar.y0 != null ? gmbVar.x0 == j : !(i4 >= gmbVar.B0.size() || ((Long) gmbVar.B0.get(gmbVar.K0)).longValue() != j))) {
                        ((hmb) gmbVar.C0).d(gmbVar.L0);
                        break;
                    } else {
                        ((hmb) gmbVar.C0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // nsc
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                gmb gmbVar = (gmb) this.c;
                ((hmb) gmbVar.C0).d.U();
                Runnable runnable = gmbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    gmbVar.H0 = null;
                }
                gmbVar.G0 = i;
                qmb qmbVar = gmbVar.S0;
                if (qmbVar.o0.G0 == 1) {
                    bm.r(qmbVar.b1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        st8 st8Var = (st8) this.c;
        ot8 ot8Var = st8Var.n1;
        ArrayList arrayList = st8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= ot8Var.getChildCount()) {
                break;
            }
            rt8 rt8Var = (rt8) ot8Var.getChildAt(i);
            if (!st8Var.r1 || !(rt8Var.f instanceof gt8)) {
                int i2 = rt8Var.a;
                i38 i38Var = rt8Var.e;
                if (i2 == st8Var.w1) {
                    f = (-rt8Var.getMeasuredWidth()) * st8Var.y1;
                    i38Var.setOffset(f);
                } else if (i2 == st8Var.x1) {
                    f = ((-rt8Var.getMeasuredWidth()) * st8Var.y1) + rt8Var.getMeasuredWidth();
                    i38Var.setOffset(f);
                } else {
                    i38Var.setOffset(rt8Var.getMeasuredWidth());
                }
            }
            if (rt8Var.f instanceof gt8) {
                rt8Var.setTranslationX(-f);
                rt8Var.b.setTranslationX(f);
                rt8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = st8Var.w1;
        byte b3 = 14;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((ou8) arrayList.get(st8Var.w1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = st8Var.x1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((ou8) arrayList.get(st8Var.x1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                st8Var.l1 = 1.0f;
                float f2 = st8Var.y1;
                f = f2 == 0.0f ? 1.0f : f2;
                st8Var.k1 = f;
                st8Var.m1 = true;
            } else {
                f = 1.0f - st8Var.y1;
                st8Var.k1 = f;
                st8Var.l1 = f;
                st8Var.m1 = true;
            }
        } else if (z2) {
            f = st8Var.y1;
            st8Var.k1 = f;
            st8Var.l1 = f;
            st8Var.m1 = false;
        } else {
            st8Var.k1 = 0.0f;
            st8Var.l1 = 0.0f;
            st8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != st8Var.A1) {
            st8Var.A1 = i5;
            st8Var.o1.invalidate();
            bm.f3(new hl8(this, b3));
        }
    }

    private final void e(int i) {
    }
}
