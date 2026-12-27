// default package

import android.view.KeyEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class t19 implements noe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ KeyEvent.Callback c;

    public /* synthetic */ t19(KeyEvent.Callback callback, Object obj, byte b) {
        this.a = b;
        this.c = callback;
        this.b = obj;
    }

    @Override // noe
    public final void a(int i) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                w19 w19Var = (w19) callback;
                ArrayList arrayList = w19Var.m1;
                if (((s29) arrayList.get(i)).a == 0) {
                    w19Var.G1.setTitle(qo6.M0(2131751272, null));
                    w19Var.G1.requestLayout();
                } else if (((s29) arrayList.get(i)).a == 14) {
                    w19Var.G1.setTitle(qo6.M0(2131743254, null));
                    w19Var.G1.requestLayout();
                } else if (((s29) arrayList.get(i)).a == 40) {
                    w19Var.G1.setTitle(qo6.M0(2131750760, null));
                    w19Var.G1.requestLayout();
                } else if (((s29) arrayList.get(i)).a == 28) {
                    w19Var.G1.setTitle(qo6.M0(2131743701, null));
                    w19Var.G1.requestLayout();
                }
                d();
                break;
            default:
                ewb ewbVar = (ewb) this.b;
                uvb uvbVar = (uvb) callback;
                fn8 currentPeerView = uvbVar.getCurrentPeerView();
                if (currentPeerView != null) {
                    ((vvb) uvbVar.F0).a(currentPeerView.getSelectedPosition(), currentPeerView.getCurrentPeer());
                    uvbVar.F();
                    awb awbVar = ewbVar.x0;
                    if (awbVar != null) {
                        if (i >= 3) {
                            if (i > uvbVar.D0.b() - 4) {
                                ewbVar.x0.g(true);
                                break;
                            }
                        } else {
                            awbVar.g(false);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // noe
    public final void b(float f, int i, int i2) {
        byte b = this.a;
        KeyEvent.Callback callback = this.c;
        switch (b) {
            case 0:
                pz0 pz0Var = (pz0) this.b;
                pz0Var.b = f;
                pz0Var.c = i;
                pz0Var.invalidate();
                w19 w19Var = (w19) callback;
                w19Var.z1 = i;
                w19Var.A1 = i2 > 0 ? i + 1 : i - 1;
                w19Var.B1 = f;
                d();
                break;
            default:
                uvb uvbVar = (uvb) callback;
                uvbVar.M0 = i;
                uvbVar.N0 = i2 > 0 ? i + 1 : i - 1;
                uvbVar.O0 = f;
                long j = mfe.h(uvbVar.C0).n;
                int i3 = uvbVar.M0;
                if (i3 >= 0 && (uvbVar.B0 != null ? uvbVar.A0 == j : !(i3 >= uvbVar.E0.size() || ((Long) uvbVar.E0.get(uvbVar.M0)).longValue() != j))) {
                    ((vvb) uvbVar.F0).d(1.0f - uvbVar.O0);
                    break;
                } else {
                    int i4 = uvbVar.N0;
                    if (i4 >= 0 && (uvbVar.B0 != null ? uvbVar.A0 == j : !(i4 >= uvbVar.E0.size() || ((Long) uvbVar.E0.get(uvbVar.N0)).longValue() != j))) {
                        ((vvb) uvbVar.F0).d(uvbVar.O0);
                        break;
                    } else {
                        ((vvb) uvbVar.F0).d(0.0f);
                        break;
                    }
                }
                break;
        }
    }

    @Override // noe
    public final void c(int i) {
        switch (this.a) {
            case 0:
                break;
            default:
                uvb uvbVar = (uvb) this.c;
                ((vvb) uvbVar.F0).d.U();
                Runnable runnable = uvbVar.K0;
                if (runnable != null && i == 0) {
                    runnable.run();
                    uvbVar.K0 = null;
                }
                uvbVar.J0 = i;
                ewb ewbVar = uvbVar.V0;
                if (ewbVar.r0.J0 == 1) {
                    an.r(ewbVar.e1);
                    break;
                }
                break;
        }
    }

    public final void d() {
        float f;
        byte b;
        byte b2;
        w19 w19Var = (w19) this.c;
        s19 s19Var = w19Var.q1;
        ArrayList arrayList = w19Var.m1;
        int i = 0;
        while (true) {
            f = 0.0f;
            if (i >= s19Var.getChildCount()) {
                break;
            }
            v19 v19Var = (v19) s19Var.getChildAt(i);
            if (!w19Var.u1 || !(v19Var.f instanceof j19)) {
                int i2 = v19Var.a;
                jb8 jb8Var = v19Var.e;
                if (i2 == w19Var.z1) {
                    f = (-v19Var.getMeasuredWidth()) * w19Var.B1;
                    jb8Var.setOffset(f);
                } else if (i2 == w19Var.A1) {
                    f = ((-v19Var.getMeasuredWidth()) * w19Var.B1) + v19Var.getMeasuredWidth();
                    jb8Var.setOffset(f);
                } else {
                    jb8Var.setOffset(v19Var.getMeasuredWidth());
                }
            }
            if (v19Var.f instanceof j19) {
                v19Var.setTranslationX(-f);
                v19Var.b.setTranslationX(f);
                v19Var.c.setTranslationX(f);
            }
            i++;
        }
        int i3 = w19Var.z1;
        boolean z = i3 >= 0 && i3 < arrayList.size() && ((b2 = ((s29) arrayList.get(w19Var.z1)).a) == 0 || b2 == 14 || b2 == 28);
        int i4 = w19Var.A1;
        boolean z2 = i4 >= 0 && i4 < arrayList.size() && ((b = ((s29) arrayList.get(w19Var.A1)).a) == 0 || b == 14 || b == 28);
        if (z) {
            if (z2) {
                w19Var.o1 = 1.0f;
                float f2 = w19Var.B1;
                f = f2 == 0.0f ? 1.0f : f2;
                w19Var.n1 = f;
                w19Var.p1 = true;
            } else {
                f = 1.0f - w19Var.B1;
                w19Var.n1 = f;
                w19Var.o1 = f;
                w19Var.p1 = true;
            }
        } else if (z2) {
            f = w19Var.B1;
            w19Var.n1 = f;
            w19Var.o1 = f;
            w19Var.p1 = false;
        } else {
            w19Var.n1 = 0.0f;
            w19Var.o1 = 0.0f;
            w19Var.p1 = true;
        }
        int i5 = (int) ((1.0f - f) * 255.0f);
        if (i5 != w19Var.D1) {
            w19Var.D1 = i5;
            w19Var.r1.invalidate();
            an.h3(new vp8(this, (byte) 21));
        }
    }

    private final void e(int i) {
    }
}
