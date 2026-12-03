// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class aq8 implements eoc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ aq8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // eoc
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                dq8 dq8Var = (dq8) callback;
                ArrayList arrayList = dq8Var.j1;
                if (((zq8) arrayList.get(i)).a == 0) {
                    dq8Var.D1.setTitle(qf6.M0(2131751306, null));
                    dq8Var.D1.requestLayout();
                } else if (((zq8) arrayList.get(i)).a == 14) {
                    dq8Var.D1.setTitle(qf6.M0(2131743443, null));
                    dq8Var.D1.requestLayout();
                } else if (((zq8) arrayList.get(i)).a == 40) {
                    dq8Var.D1.setTitle(qf6.M0(2131750794, null));
                    dq8Var.D1.requestLayout();
                } else if (((zq8) arrayList.get(i)).a == 28) {
                    dq8Var.D1.setTitle(qf6.M0(2131743888, null));
                    dq8Var.D1.requestLayout();
                }
                d();
                break;
            default:
                hib hibVar = (hib) this.b;
                xhb xhbVar = (xhb) callback;
                ob8 currentPeerView = xhbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((yhb) xhbVar.C0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    xhbVar.F();
                    dib dibVar = hibVar.u0;
                    if (dibVar != null) {
                        if (i >= 3) {
                            if (i > xhbVar.A0.b() - 4) {
                                hibVar.u0.j(true);
                                break;
                            }
                        } else {
                            dibVar.j(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // eoc
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                xx0 xx0Var = (xx0) this.b;
                xx0Var.b = f;
                xx0Var.c = i;
                xx0Var.invalidate();
                dq8 dq8Var = (dq8) callback;
                dq8Var.w1 = i;
                dq8Var.x1 = i2 > 0 ? i + 1 : i - 1;
                dq8Var.y1 = f;
                d();
                break;
            default:
                xhb xhbVar = (xhb) callback;
                xhbVar.J0 = i;
                xhbVar.K0 = i2 > 0 ? i + 1 : i - 1;
                xhbVar.L0 = f;
                long j = ygc.h(xhbVar.z0).n;
                int i3 = xhbVar.J0;
                if (i3 >= 0 && (xhbVar.y0 != null ? xhbVar.x0 == j : !(i3 >= xhbVar.B0.size() || ((Long) xhbVar.B0.get(xhbVar.J0)).longValue() != j))) {
                    ((yhb) xhbVar.C0).d(1.0f - xhbVar.L0);
                    break;
                } else {
                    int i4 = xhbVar.K0;
                    if (i4 >= 0 && (xhbVar.y0 != null ? xhbVar.x0 == j : !(i4 >= xhbVar.B0.size() || ((Long) xhbVar.B0.get(xhbVar.K0)).longValue() != j))) {
                        ((yhb) xhbVar.C0).d(xhbVar.L0);
                        break;
                    } else {
                        ((yhb) xhbVar.C0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // eoc
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                xhb xhbVar = (xhb) this.c;
                ((yhb) xhbVar.C0).d.U();
                Runnable runnable = xhbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    xhbVar.H0 = null;
                }
                xhbVar.G0 = i;
                hib hibVar = xhbVar.S0;
                if (hibVar.o0.G0 == 1) {
                    pl.r(hibVar.b1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        dq8 dq8Var = (dq8) this.c;
        zp8 zp8Var = dq8Var.n1;
        ArrayList arrayList = dq8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= zp8Var.getChildCount()) {
                break;
            }
            cq8 cq8Var = (cq8) zp8Var.getChildAt(i);
            if (!dq8Var.r1 || !(cq8Var.f instanceof rp8)) {
                int i2 = cq8Var.a;
                uz7 uz7Var = cq8Var.e;
                if (i2 == dq8Var.w1) {
                    f = (-cq8Var.getMeasuredWidth()) * dq8Var.y1;
                    uz7Var.setOffset(f);
                } else if (i2 == dq8Var.x1) {
                    f = ((-cq8Var.getMeasuredWidth()) * dq8Var.y1) + cq8Var.getMeasuredWidth();
                    uz7Var.setOffset(f);
                } else {
                    uz7Var.setOffset(cq8Var.getMeasuredWidth());
                }
            }
            if (cq8Var.f instanceof rp8) {
                cq8Var.setTranslationX(-f);
                cq8Var.b.setTranslationX(f);
                cq8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = dq8Var.w1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((zq8) arrayList.get(dq8Var.w1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = dq8Var.x1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((zq8) arrayList.get(dq8Var.x1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                dq8Var.l1 = 1.0f;
                float f2 = dq8Var.y1;
                f = f2 == 0.0f ? 1.0f : f2;
                dq8Var.k1 = f;
                dq8Var.m1 = true;
            } else {
                f = 1.0f - dq8Var.y1;
                dq8Var.k1 = f;
                dq8Var.l1 = f;
                dq8Var.m1 = true;
            }
        } else if (z2) {
            f = dq8Var.y1;
            dq8Var.k1 = f;
            dq8Var.l1 = f;
            dq8Var.m1 = false;
        } else {
            dq8Var.k1 = 0.0f;
            dq8Var.l1 = 0.0f;
            dq8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != dq8Var.A1) {
            dq8Var.A1 = i5;
            dq8Var.o1.invalidate();
            pl.e3(new rj8(this, (byte) 5));
        }
    }

    private final void e(int i) {
    }
}
