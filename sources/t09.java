// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t09 implements yme {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ t09(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // yme
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                w09 w09Var = (w09) callback;
                ArrayList arrayList = w09Var.m1;
                if (((s19) arrayList.get(i)).a == 0) {
                    w09Var.G1.setTitle(oo6.M0(2131751272, null));
                    w09Var.G1.requestLayout();
                } else if (((s19) arrayList.get(i)).a == 14) {
                    w09Var.G1.setTitle(oo6.M0(2131743254, null));
                    w09Var.G1.requestLayout();
                } else if (((s19) arrayList.get(i)).a == 40) {
                    w09Var.G1.setTitle(oo6.M0(2131750760, null));
                    w09Var.G1.requestLayout();
                } else if (((s19) arrayList.get(i)).a == 28) {
                    w09Var.G1.setTitle(oo6.M0(2131743701, null));
                    w09Var.G1.requestLayout();
                }
                d();
                break;
            default:
                gvb gvbVar = (gvb) this.b;
                wub wubVar = (wub) callback;
                fm8 currentPeerView = wubVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((xub) wubVar.F0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    wubVar.F();
                    cvb cvbVar = gvbVar.x0;
                    if (cvbVar != null) {
                        if (i >= 3) {
                            if (i > wubVar.D0.b() - 4) {
                                gvbVar.x0.g(true);
                                break;
                            }
                        } else {
                            cvbVar.g(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // yme
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                pz0 pz0Var = (pz0) this.b;
                pz0Var.b = f;
                pz0Var.c = i;
                pz0Var.invalidate();
                w09 w09Var = (w09) callback;
                w09Var.z1 = i;
                w09Var.A1 = i2 > 0 ? i + 1 : i - 1;
                w09Var.B1 = f;
                d();
                break;
            default:
                wub wubVar = (wub) callback;
                wubVar.M0 = i;
                wubVar.N0 = i2 > 0 ? i + 1 : i - 1;
                wubVar.O0 = f;
                long j = aee.h(wubVar.C0).n;
                int i3 = wubVar.M0;
                if (i3 >= 0 && (wubVar.B0 != null ? wubVar.A0 == j : !(i3 >= wubVar.E0.size() || ((Long) wubVar.E0.get(wubVar.M0)).longValue() != j))) {
                    ((xub) wubVar.F0).d(1.0f - wubVar.O0);
                    break;
                } else {
                    int i4 = wubVar.N0;
                    if (i4 >= 0 && (wubVar.B0 != null ? wubVar.A0 == j : !(i4 >= wubVar.E0.size() || ((Long) wubVar.E0.get(wubVar.N0)).longValue() != j))) {
                        ((xub) wubVar.F0).d(wubVar.O0);
                        break;
                    } else {
                        ((xub) wubVar.F0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // yme
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                wub wubVar = (wub) this.c;
                ((xub) wubVar.F0).d.U();
                Runnable runnable = wubVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    wubVar.K0 = null;
                }
                wubVar.J0 = i;
                gvb gvbVar = wubVar.V0;
                if (gvbVar.r0.J0 == 1) {
                    an.r(gvbVar.e1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        w09 w09Var = (w09) this.c;
        s09 s09Var = w09Var.q1;
        ArrayList arrayList = w09Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= s09Var.getChildCount()) {
                break;
            }
            v09 v09Var = (v09) s09Var.getChildAt(i);
            if (!w09Var.u1 || !(v09Var.f instanceof j09)) {
                int i2 = v09Var.a;
                ja8 ja8Var = v09Var.e;
                if (i2 == w09Var.z1) {
                    f = (-v09Var.getMeasuredWidth()) * w09Var.B1;
                    ja8Var.setOffset(f);
                } else if (i2 == w09Var.A1) {
                    f = ((-v09Var.getMeasuredWidth()) * w09Var.B1) + v09Var.getMeasuredWidth();
                    ja8Var.setOffset(f);
                } else {
                    ja8Var.setOffset(v09Var.getMeasuredWidth());
                }
            }
            if (v09Var.f instanceof j09) {
                v09Var.setTranslationX(-f);
                v09Var.b.setTranslationX(f);
                v09Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = w09Var.z1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((s19) arrayList.get(w09Var.z1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = w09Var.A1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((s19) arrayList.get(w09Var.A1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                w09Var.o1 = 1.0f;
                float f2 = w09Var.B1;
                f = f2 == 0.0f ? 1.0f : f2;
                w09Var.n1 = f;
                w09Var.p1 = true;
            } else {
                f = 1.0f - w09Var.B1;
                w09Var.n1 = f;
                w09Var.o1 = f;
                w09Var.p1 = true;
            }
        } else if (z2) {
            f = w09Var.B1;
            w09Var.n1 = f;
            w09Var.o1 = f;
            w09Var.p1 = false;
        } else {
            w09Var.n1 = 0.0f;
            w09Var.o1 = 0.0f;
            w09Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != w09Var.D1) {
            w09Var.D1 = i5;
            w09Var.r1.invalidate();
            an.h3(new vo8(this, (byte) 21));
        }
    }

    private final void e(int i) {
    }
}
