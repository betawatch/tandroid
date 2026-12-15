// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fk4 extends y06 {
    public final /* synthetic */ byte e;
    public final Runnable f;
    public final /* synthetic */ Object g;

    public fk4(gk4 gk4Var) {
        this.e = (byte) 0;
        this.g = gk4Var;
        this.f = new wy3(this, (byte) 25);
    }

    @Override // y06
    public final void a(RecyclerView recyclerView, hh9 hh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, hh9Var);
                View view = hh9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            default:
                super.a(recyclerView, hh9Var);
                View view2 = hh9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof el4) {
                    ((el4) view2).setDragging(false);
                    break;
                }
                break;
        }
    }

    @Override // y06
    public final int f(RecyclerView recyclerView, hh9 hh9Var) {
        switch (this.e) {
            case 0:
                gk4 gk4Var = (gk4) this.g;
                return (!oj7.s1(ilc.t0).N3() || (gk4Var.n && !(hh9Var.b() == 0 && ((ck4) gk4Var.h.get(0)).e && !ilc.h(ilc.t0).p()))) ? y06.m(12, 0) : y06.m(0, 0);
            default:
                return hh9Var.f != 2 ? y06.m(0, 0) : y06.m(3, 0);
        }
    }

    @Override // y06
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((gk4) this.g).n;
            default:
                return true;
        }
    }

    @Override // y06
    public final boolean o(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2) {
        ti7 ti7Var;
        ti7 ti7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (!oj7.s1(ilc.t0).N3() || ((hh9Var.b() != 0 && hh9Var2.b() != 0) || ilc.h(ilc.t0).p())) {
                    t82 t82Var = ((gk4) obj).J;
                    int b2 = hh9Var.b();
                    int b3 = hh9Var2.b();
                    gk4 gk4Var = (gk4) t82Var.e;
                    ArrayList arrayList = gk4Var.h;
                    SparseIntArray sparseIntArray = gk4Var.m0;
                    int size = arrayList.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList T0 = oj7.s1(ilc.t0).T0();
                        ti7 ti7Var3 = (ti7) T0.get(b2);
                        ti7 ti7Var4 = (ti7) T0.get(b3);
                        int i = ti7Var3.f;
                        ti7Var3.f = ti7Var4.f;
                        ti7Var4.f = i;
                        T0.set(b2, ti7Var4);
                        T0.set(b3, ti7Var3);
                        ck4 ck4Var = (ck4) arrayList.get(b2);
                        ck4 ck4Var2 = (ck4) arrayList.get(b3);
                        int i2 = ck4Var.a;
                        ck4Var.a = ck4Var2.a;
                        ck4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        gk4Var.K.M(ck4Var2.a, ck4Var.a);
                        int i4 = gk4Var.L;
                        if (i4 == b2) {
                            gk4Var.L = b3;
                            gk4Var.M = ck4Var.a;
                        } else if (i4 == b3) {
                            gk4Var.L = b2;
                            gk4Var.M = ck4Var2.a;
                        }
                        int i5 = gk4Var.s0;
                        if (i5 == b2) {
                            gk4Var.s0 = b3;
                            gk4Var.t0 = ck4Var.a;
                        } else if (i5 == b3) {
                            gk4Var.s0 = b2;
                            gk4Var.t0 = ck4Var2.a;
                        }
                        arrayList.set(b2, ck4Var2);
                        arrayList.set(b3, ck4Var);
                        gk4Var.o();
                        gk4Var.E = true;
                        gk4Var.G.setItemAnimator(gk4Var.u0);
                        t82Var.j(b2, b3);
                    }
                    break;
                }
                break;
            default:
                if (hh9Var.f == hh9Var2.f) {
                    il4 il4Var = ((FiltersSetupActivity) obj).b;
                    int b4 = hh9Var.b();
                    int b5 = hh9Var2.b();
                    FiltersSetupActivity filtersSetupActivity = il4Var.e;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList2 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        gl4 gl4Var = (gl4) arrayList2.get(b4);
                        gl4 gl4Var2 = (gl4) arrayList2.get(b5);
                        if (gl4Var != null && gl4Var2 != null && (ti7Var = gl4Var.d) != null && (ti7Var2 = gl4Var2.d) != null) {
                            int i7 = ti7Var.f;
                            ti7Var.f = ti7Var2.f;
                            ti7Var2.f = i7;
                            ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                            try {
                                arrayList3.set(b4 - filtersSetupActivity.r, gl4Var2.d);
                                arrayList3.set(b5 - filtersSetupActivity.r, gl4Var.d);
                            } catch (Exception unused) {
                            }
                            filtersSetupActivity.e = true;
                            filtersSetupActivity.h0(true);
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // y06
    public final void p(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, hh9Var, hh9Var2, i, i2, i3);
                break;
        }
    }

    @Override // y06
    public final void q(hh9 hh9Var, int i) {
        byte b = this.e;
        Object obj = this.g;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                wy3 wy3Var = (wy3) runnable;
                gk4 gk4Var = (gk4) obj;
                if (i != 0) {
                    gk4Var.G.O0(false);
                    hh9Var.a.setPressed(true);
                    izb.h(gk4Var.d0, gk4Var.a, hh9Var.a);
                } else {
                    bm.r(wy3Var);
                    bm.g3(wy3Var, 320L);
                }
                if (hh9Var != null) {
                    hh9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            default:
                ll4 ll4Var = (ll4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.O0(false);
                    hh9Var.a.setPressed(true);
                } else {
                    bm.r(ll4Var);
                    bm.g3(ll4Var, 320L);
                }
                if (hh9Var != null) {
                    View view = hh9Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof el4) {
                        ((el4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // y06
    public final void r(hh9 hh9Var) {
        byte b = this.e;
    }

    public fk4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new ll4(this, (byte) 0);
    }

    private final void v(hh9 hh9Var) {
    }

    private final void w(hh9 hh9Var) {
    }

    private final void u(RecyclerView recyclerView, hh9 hh9Var, hh9 hh9Var2, int i, int i2, int i3) {
    }
}
