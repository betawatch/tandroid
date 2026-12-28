// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class it8 implements bff {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ it8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // bff
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                lt8 lt8Var = (lt8) callback;
                ArrayList arrayList = lt8Var.m1;
                if (((gu8) arrayList.get(i)).a == 0) {
                    lt8Var.G1.setTitle(ki6.M0(2131751272, null));
                    lt8Var.G1.requestLayout();
                } else if (((gu8) arrayList.get(i)).a == 14) {
                    lt8Var.G1.setTitle(ki6.M0(2131743254, null));
                    lt8Var.G1.requestLayout();
                } else if (((gu8) arrayList.get(i)).a == 40) {
                    lt8Var.G1.setTitle(ki6.M0(2131750760, null));
                    lt8Var.G1.requestLayout();
                } else if (((gu8) arrayList.get(i)).a == 28) {
                    lt8Var.G1.setTitle(ki6.M0(2131743701, null));
                    lt8Var.G1.requestLayout();
                }
                d();
                break;
            default:
                qkb qkbVar = (qkb) this.b;
                gkb gkbVar = (gkb) callback;
                bf8 currentPeerView = gkbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((hkb) gkbVar.F0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    gkbVar.F();
                    mkb mkbVar = qkbVar.x0;
                    if (mkbVar != null) {
                        if (i >= 3) {
                            if (i > gkbVar.D0.b() - 4) {
                                qkbVar.x0.c(true);
                                break;
                            }
                        } else {
                            mkbVar.c(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // bff
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                py0 py0Var = (py0) this.b;
                py0Var.b = f;
                py0Var.c = i;
                py0Var.invalidate();
                lt8 lt8Var = (lt8) callback;
                lt8Var.z1 = i;
                lt8Var.A1 = i2 > 0 ? i + 1 : i - 1;
                lt8Var.B1 = f;
                d();
                break;
            default:
                gkb gkbVar = (gkb) callback;
                gkbVar.M0 = i;
                gkbVar.N0 = i2 > 0 ? i + 1 : i - 1;
                gkbVar.O0 = f;
                long j = b6f.h(gkbVar.C0).n;
                int i3 = gkbVar.M0;
                if (i3 >= 0 && (gkbVar.B0 != null ? gkbVar.A0 == j : !(i3 >= gkbVar.E0.size() || ((Long) gkbVar.E0.get(gkbVar.M0)).longValue() != j))) {
                    ((hkb) gkbVar.F0).d(1.0f - gkbVar.O0);
                    break;
                } else {
                    int i4 = gkbVar.N0;
                    if (i4 >= 0 && (gkbVar.B0 != null ? gkbVar.A0 == j : !(i4 >= gkbVar.E0.size() || ((Long) gkbVar.E0.get(gkbVar.N0)).longValue() != j))) {
                        ((hkb) gkbVar.F0).d(gkbVar.O0);
                        break;
                    } else {
                        ((hkb) gkbVar.F0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // bff
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                gkb gkbVar = (gkb) this.c;
                ((hkb) gkbVar.F0).d.U();
                Runnable runnable = gkbVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    gkbVar.K0 = null;
                }
                gkbVar.J0 = i;
                qkb qkbVar = gkbVar.V0;
                if (qkbVar.r0.J0 == 1) {
                    nm.r(qkbVar.e1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        lt8 lt8Var = (lt8) this.c;
        ht8 ht8Var = lt8Var.q1;
        ArrayList arrayList = lt8Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= ht8Var.getChildCount()) {
                break;
            }
            kt8 kt8Var = (kt8) ht8Var.getChildAt(i);
            if (!lt8Var.u1 || !(kt8Var.f instanceof ys8)) {
                int i2 = kt8Var.a;
                q38 q38Var = kt8Var.e;
                if (i2 == lt8Var.z1) {
                    f = (-kt8Var.getMeasuredWidth()) * lt8Var.B1;
                    q38Var.setOffset(f);
                } else if (i2 == lt8Var.A1) {
                    f = ((-kt8Var.getMeasuredWidth()) * lt8Var.B1) + kt8Var.getMeasuredWidth();
                    q38Var.setOffset(f);
                } else {
                    q38Var.setOffset(kt8Var.getMeasuredWidth());
                }
            }
            if (kt8Var.f instanceof ys8) {
                kt8Var.setTranslationX(-f);
                kt8Var.b.setTranslationX(f);
                kt8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = lt8Var.z1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((gu8) arrayList.get(lt8Var.z1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = lt8Var.A1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((gu8) arrayList.get(lt8Var.A1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                lt8Var.o1 = 1.0f;
                float f2 = lt8Var.B1;
                f = f2 == 0.0f ? 1.0f : f2;
                lt8Var.n1 = f;
                lt8Var.p1 = true;
            } else {
                f = 1.0f - lt8Var.B1;
                lt8Var.n1 = f;
                lt8Var.o1 = f;
                lt8Var.p1 = true;
            }
        } else if (z2) {
            f = lt8Var.B1;
            lt8Var.n1 = f;
            lt8Var.o1 = f;
            lt8Var.p1 = false;
        } else {
            lt8Var.n1 = 0.0f;
            lt8Var.o1 = 0.0f;
            lt8Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != lt8Var.D1) {
            lt8Var.D1 = i5;
            lt8Var.r1.invalidate();
            nm.h3(new hh8(this, (byte) 23));
        }
    }

    private final void e(int i) {
    }
}
