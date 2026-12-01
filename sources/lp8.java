// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class lp8 implements jnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ lp8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // jnc
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                op8 op8Var = (op8) callback;
                ArrayList arrayList = op8Var.j1;
                if (((kq8) arrayList.get(i)).a == 0) {
                    op8Var.D1.setTitle(ue6.M0(2131751306, null));
                    op8Var.D1.requestLayout();
                } else if (((kq8) arrayList.get(i)).a == 14) {
                    op8Var.D1.setTitle(ue6.M0(2131743450, null));
                    op8Var.D1.requestLayout();
                } else if (((kq8) arrayList.get(i)).a == 40) {
                    op8Var.D1.setTitle(ue6.M0(2131750794, null));
                    op8Var.D1.requestLayout();
                } else if (((kq8) arrayList.get(i)).a == 28) {
                    op8Var.D1.setTitle(ue6.M0(2131743895, null));
                    op8Var.D1.requestLayout();
                }
                d();
                break;
            default:
                ohb ohbVar = (ohb) this.b;
                ehb ehbVar = (ehb) callback;
                ya8 currentPeerView = ehbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((fhb) ehbVar.C0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    ehbVar.F();
                    khb khbVar = ohbVar.u0;
                    if (khbVar != null) {
                        if (i >= 3) {
                            if (i > ehbVar.A0.b() - 4) {
                                ohbVar.u0.j(true);
                                break;
                            }
                        } else {
                            khbVar.j(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // jnc
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                kx0 kx0Var = (kx0) this.b;
                kx0Var.b = f;
                kx0Var.c = i;
                kx0Var.invalidate();
                op8 op8Var = (op8) callback;
                op8Var.w1 = i;
                op8Var.x1 = i2 > 0 ? i + 1 : i - 1;
                op8Var.y1 = f;
                d();
                break;
            default:
                ehb ehbVar = (ehb) callback;
                ehbVar.J0 = i;
                ehbVar.K0 = i2 > 0 ? i + 1 : i - 1;
                ehbVar.L0 = f;
                long j = dgc.h(ehbVar.z0).n;
                int i3 = ehbVar.J0;
                if (i3 >= 0 && (ehbVar.y0 != null ? ehbVar.x0 == j : !(i3 >= ehbVar.B0.size() || ((Long) ehbVar.B0.get(ehbVar.J0)).longValue() != j))) {
                    ((fhb) ehbVar.C0).d(1.0f - ehbVar.L0);
                    break;
                } else {
                    int i4 = ehbVar.K0;
                    if (i4 >= 0 && (ehbVar.y0 != null ? ehbVar.x0 == j : !(i4 >= ehbVar.B0.size() || ((Long) ehbVar.B0.get(ehbVar.K0)).longValue() != j))) {
                        ((fhb) ehbVar.C0).d(ehbVar.L0);
                        break;
                    } else {
                        ((fhb) ehbVar.C0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // jnc
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                ehb ehbVar = (ehb) this.c;
                ((fhb) ehbVar.C0).d.U();
                Runnable runnable = ehbVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    ehbVar.H0 = null;
                }
                ehbVar.G0 = i;
                ohb ohbVar = ehbVar.S0;
                if (ohbVar.o0.G0 == 1) {
                    gl.r(ohbVar.b1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        op8 op8Var = (op8) this.c;
        kp8 kp8Var = op8Var.n1;
        ArrayList arrayList = op8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= kp8Var.getChildCount()) {
                break;
            }
            np8 np8Var = (np8) kp8Var.getChildAt(i);
            if (!op8Var.r1 || !(np8Var.f instanceof cp8)) {
                int i2 = np8Var.a;
                ez7 ez7Var = np8Var.e;
                if (i2 == op8Var.w1) {
                    f = (-np8Var.getMeasuredWidth()) * op8Var.y1;
                    ez7Var.setOffset(f);
                } else if (i2 == op8Var.x1) {
                    f = ((-np8Var.getMeasuredWidth()) * op8Var.y1) + np8Var.getMeasuredWidth();
                    ez7Var.setOffset(f);
                } else {
                    ez7Var.setOffset(np8Var.getMeasuredWidth());
                }
            }
            if (np8Var.f instanceof cp8) {
                np8Var.setTranslationX(-f);
                np8Var.b.setTranslationX(f);
                np8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = op8Var.w1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((kq8) arrayList.get(op8Var.w1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = op8Var.x1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((kq8) arrayList.get(op8Var.x1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                op8Var.l1 = 1.0f;
                float f2 = op8Var.y1;
                f = f2 == 0.0f ? 1.0f : f2;
                op8Var.k1 = f;
                op8Var.m1 = true;
            } else {
                f = 1.0f - op8Var.y1;
                op8Var.k1 = f;
                op8Var.l1 = f;
                op8Var.m1 = true;
            }
        } else if (z2) {
            f = op8Var.y1;
            op8Var.k1 = f;
            op8Var.l1 = f;
            op8Var.m1 = false;
        } else {
            op8Var.k1 = 0.0f;
            op8Var.l1 = 0.0f;
            op8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != op8Var.A1) {
            op8Var.A1 = i5;
            op8Var.o1.invalidate();
            gl.d3(new bj8(this, (byte) 6));
        }
    }

    private final void e(int i) {
    }
}
