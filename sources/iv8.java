// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class iv8 implements wvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ iv8(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // wvc
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                lv8 lv8Var = (lv8) callback;
                ArrayList arrayList = lv8Var.j1;
                if (((iw8) arrayList.get(i)).a == 0) {
                    lv8Var.D1.setTitle(wi6.M0(2131751305, null));
                    lv8Var.D1.requestLayout();
                } else if (((iw8) arrayList.get(i)).a == 14) {
                    lv8Var.D1.setTitle(wi6.M0(2131743282, null));
                    lv8Var.D1.requestLayout();
                } else if (((iw8) arrayList.get(i)).a == 40) {
                    lv8Var.D1.setTitle(wi6.M0(2131750793, null));
                    lv8Var.D1.requestLayout();
                } else if (((iw8) arrayList.get(i)).a == 28) {
                    lv8Var.D1.setTitle(wi6.M0(2131743729, null));
                    lv8Var.D1.requestLayout();
                }
                d();
                break;
            default:
                qob qobVar = (qob) this.b;
                gob gobVar = (gob) callback;
                vg8 currentPeerView = gobVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((hob) gobVar.C0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    gobVar.F();
                    mob mobVar = qobVar.u0;
                    if (mobVar != null) {
                        if (i >= 3) {
                            if (i > gobVar.A0.b() - 4) {
                                qobVar.u0.h(true);
                                break;
                            }
                        } else {
                            mobVar.h(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // wvc
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                dy0 dy0Var = (dy0) this.b;
                dy0Var.b = f;
                dy0Var.c = i;
                dy0Var.invalidate();
                lv8 lv8Var = (lv8) callback;
                lv8Var.w1 = i;
                lv8Var.x1 = i2 > 0 ? i + 1 : i - 1;
                lv8Var.y1 = f;
                d();
                break;
            default:
                gob gobVar = (gob) callback;
                gobVar.J0 = i;
                gobVar.K0 = i2 > 0 ? i + 1 : i - 1;
                gobVar.L0 = f;
                long j = znc.h(gobVar.z0).n;
                int i3 = gobVar.J0;
                if (i3 >= 0 && (gobVar.y0 != null ? gobVar.x0 == j : !(i3 >= gobVar.B0.size() || ((Long) gobVar.B0.get(gobVar.J0)).longValue() != j))) {
                    ((hob) gobVar.C0).d(1.0f - gobVar.L0);
                    break;
                } else {
                    int i4 = gobVar.K0;
                    if (i4 >= 0 && (gobVar.y0 != null ? gobVar.x0 == j : !(i4 >= gobVar.B0.size() || ((Long) gobVar.B0.get(gobVar.K0)).longValue() != j))) {
                        ((hob) gobVar.C0).d(gobVar.L0);
                        break;
                    } else {
                        ((hob) gobVar.C0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // wvc
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                gob gobVar = (gob) this.c;
                ((hob) gobVar.C0).d.U();
                Runnable runnable = gobVar.H0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    gobVar.H0 = null;
                }
                gobVar.G0 = i;
                qob qobVar = gobVar.S0;
                if (qobVar.o0.G0 == 1) {
                    bm.r(qobVar.b1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        lv8 lv8Var = (lv8) this.c;
        hv8 hv8Var = lv8Var.n1;
        ArrayList arrayList = lv8Var.j1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= hv8Var.getChildCount()) {
                break;
            }
            kv8 kv8Var = (kv8) hv8Var.getChildAt(i);
            if (!lv8Var.r1 || !(kv8Var.f instanceof yu8)) {
                int i2 = kv8Var.a;
                z48 z48Var = kv8Var.e;
                if (i2 == lv8Var.w1) {
                    f = (-kv8Var.getMeasuredWidth()) * lv8Var.y1;
                    z48Var.setOffset(f);
                } else if (i2 == lv8Var.x1) {
                    f = ((-kv8Var.getMeasuredWidth()) * lv8Var.y1) + kv8Var.getMeasuredWidth();
                    z48Var.setOffset(f);
                } else {
                    z48Var.setOffset(kv8Var.getMeasuredWidth());
                }
            }
            if (kv8Var.f instanceof yu8) {
                kv8Var.setTranslationX(-f);
                kv8Var.b.setTranslationX(f);
                kv8Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = lv8Var.w1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((iw8) arrayList.get(lv8Var.w1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = lv8Var.x1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((iw8) arrayList.get(lv8Var.x1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                lv8Var.l1 = 1.0f;
                float f2 = lv8Var.y1;
                f = f2 == 0.0f ? 1.0f : f2;
                lv8Var.k1 = f;
                lv8Var.m1 = true;
            } else {
                f = 1.0f - lv8Var.y1;
                lv8Var.k1 = f;
                lv8Var.l1 = f;
                lv8Var.m1 = true;
            }
        } else if (z2) {
            f = lv8Var.y1;
            lv8Var.k1 = f;
            lv8Var.l1 = f;
            lv8Var.m1 = false;
        } else {
            lv8Var.k1 = 0.0f;
            lv8Var.l1 = 0.0f;
            lv8Var.m1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != lv8Var.A1) {
            lv8Var.A1 = i5;
            lv8Var.o1.invalidate();
            bm.g3(new zm8(this, (byte) 13));
        }
    }

    private final void e(int i) {
    }
}
