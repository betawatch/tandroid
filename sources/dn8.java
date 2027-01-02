// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dn8 implements brf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ dn8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // brf
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                gn8 gn8Var = (gn8) callback;
                ArrayList arrayList = gn8Var.m1;
                if (((zn8) arrayList.get(i)).a == 0) {
                    gn8Var.G1.setTitle(md6.M0(2131751272, null));
                    gn8Var.G1.requestLayout();
                } else if (((zn8) arrayList.get(i)).a == 14) {
                    gn8Var.G1.setTitle(md6.M0(2131743156, null));
                    gn8Var.G1.requestLayout();
                } else if (((zn8) arrayList.get(i)).a == 40) {
                    gn8Var.G1.setTitle(md6.M0(2131750760, null));
                    gn8Var.G1.requestLayout();
                } else if (((zn8) arrayList.get(i)).a == 28) {
                    gn8Var.G1.setTitle(md6.M0(2131743603, null));
                    gn8Var.G1.requestLayout();
                }
                d();
                break;
            default:
                v9b v9bVar = (v9b) this.b;
                m9b m9bVar = (m9b) callback;
                f98 currentPeerView = m9bVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((n9b) m9bVar.F0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    m9bVar.F();
                    r9b r9bVar = v9bVar.x0;
                    if (r9bVar != null) {
                        if (i >= 3) {
                            if (i > m9bVar.D0.b() - 4) {
                                v9bVar.x0.j(true);
                                break;
                            }
                        } else {
                            r9bVar.j(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // brf
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                zx0 zx0Var = (zx0) this.b;
                zx0Var.b = f;
                zx0Var.c = i;
                zx0Var.invalidate();
                gn8 gn8Var = (gn8) callback;
                gn8Var.z1 = i;
                gn8Var.A1 = i2 > 0 ? i + 1 : i - 1;
                gn8Var.B1 = f;
                d();
                break;
            default:
                m9b m9bVar = (m9b) callback;
                m9bVar.M0 = i;
                m9bVar.N0 = i2 > 0 ? i + 1 : i - 1;
                m9bVar.O0 = f;
                long j = yhf.h(m9bVar.C0).n;
                int i3 = m9bVar.M0;
                if (i3 >= 0 && (m9bVar.B0 != null ? m9bVar.A0 == j : !(i3 >= m9bVar.E0.size() || ((Long) m9bVar.E0.get(m9bVar.M0)).longValue() != j))) {
                    ((n9b) m9bVar.F0).d(1.0f - m9bVar.O0);
                    break;
                } else {
                    int i4 = m9bVar.N0;
                    if (i4 >= 0 && (m9bVar.B0 != null ? m9bVar.A0 == j : !(i4 >= m9bVar.E0.size() || ((Long) m9bVar.E0.get(m9bVar.N0)).longValue() != j))) {
                        ((n9b) m9bVar.F0).d(m9bVar.O0);
                        break;
                    } else {
                        ((n9b) m9bVar.F0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // brf
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                m9b m9bVar = (m9b) this.c;
                ((n9b) m9bVar.F0).d.U();
                Runnable runnable = m9bVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    m9bVar.K0 = null;
                }
                m9bVar.J0 = i;
                v9b v9bVar = m9bVar.V0;
                if (v9bVar.r0.J0 == 1) {
                    pm.r(v9bVar.e1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        gn8 gn8Var = (gn8) this.c;
        cn8 cn8Var = gn8Var.q1;
        ArrayList arrayList = gn8Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= cn8Var.getChildCount()) {
                break;
            }
            fn8 fn8Var = (fn8) cn8Var.getChildAt(i);
            if (!gn8Var.u1 || !(fn8Var.f instanceof tm8)) {
                int i2 = fn8Var.a;
                jy7 jy7Var = fn8Var.e;
                if (i2 == gn8Var.z1) {
                    f = (-fn8Var.getMeasuredWidth()) * gn8Var.B1;
                    jy7Var.setOffset(f);
                } else if (i2 == gn8Var.A1) {
                    f = ((-fn8Var.getMeasuredWidth()) * gn8Var.B1) + fn8Var.getMeasuredWidth();
                    jy7Var.setOffset(f);
                } else {
                    jy7Var.setOffset(fn8Var.getMeasuredWidth());
                }
            }
            if (fn8Var.f instanceof tm8) {
                fn8Var.setTranslationX(-f);
                fn8Var.b.setTranslationX(f);
                fn8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = gn8Var.z1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((zn8) arrayList.get(gn8Var.z1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = gn8Var.A1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((zn8) arrayList.get(gn8Var.A1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                gn8Var.o1 = 1.0f;
                float f2 = gn8Var.B1;
                f = f2 == 0.0f ? 1.0f : f2;
                gn8Var.n1 = f;
                gn8Var.p1 = true;
            } else {
                f = 1.0f - gn8Var.B1;
                gn8Var.n1 = f;
                gn8Var.o1 = f;
                gn8Var.p1 = true;
            }
        } else if (z2) {
            f = gn8Var.B1;
            gn8Var.n1 = f;
            gn8Var.o1 = f;
            gn8Var.p1 = false;
        } else {
            gn8Var.n1 = 0.0f;
            gn8Var.o1 = 0.0f;
            gn8Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != gn8Var.D1) {
            gn8Var.D1 = i5;
            gn8Var.r1.invalidate();
            pm.h3(new rb8(this, (byte) 21));
        }
    }

    private final void e(int i) {
    }
}
