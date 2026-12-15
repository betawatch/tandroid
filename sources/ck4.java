// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ck4 extends t06 {
    public final /* synthetic */ byte e;
    public final Runnable f;
    public final /* synthetic */ Object g;

    public ck4(dk4 dk4Var) {
        this.e = (byte) 0;
        this.g = dk4Var;
        this.f = new ty3(this, (byte) 25);
    }

    @Override // t06
    public final void a(RecyclerView recyclerView, bh9 bh9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, bh9Var);
                View view = bh9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            default:
                super.a(recyclerView, bh9Var);
                View view2 = bh9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof bl4) {
                    ((bl4) view2).setDragging(false);
                    break;
                }
                break;
        }
    }

    @Override // t06
    public final int f(RecyclerView recyclerView, bh9 bh9Var) {
        switch (this.e) {
            case 0:
                dk4 dk4Var = (dk4) this.g;
                return (!ij7.s1(wkc.t0).N3() || (dk4Var.n && !(bh9Var.b() == 0 && ((zj4) dk4Var.h.get(0)).e && !wkc.h(wkc.t0).p()))) ? t06.m(12, 0) : t06.m(0, 0);
            default:
                return bh9Var.f != 2 ? t06.m(0, 0) : t06.m(3, 0);
        }
    }

    @Override // t06
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((dk4) this.g).n;
            default:
                return true;
        }
    }

    @Override // t06
    public final boolean o(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2) {
        ni7 ni7Var;
        ni7 ni7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (!ij7.s1(wkc.t0).N3() || ((bh9Var.b() != 0 && bh9Var2.b() != 0) || wkc.h(wkc.t0).p())) {
                    t82 t82Var = ((dk4) obj).J;
                    int b2 = bh9Var.b();
                    int b3 = bh9Var2.b();
                    dk4 dk4Var = (dk4) t82Var.e;
                    ArrayList arrayList = dk4Var.h;
                    SparseIntArray sparseIntArray = dk4Var.m0;
                    int size = arrayList.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList T0 = ij7.s1(wkc.t0).T0();
                        ni7 ni7Var3 = (ni7) T0.get(b2);
                        ni7 ni7Var4 = (ni7) T0.get(b3);
                        int i = ni7Var3.f;
                        ni7Var3.f = ni7Var4.f;
                        ni7Var4.f = i;
                        T0.set(b2, ni7Var4);
                        T0.set(b3, ni7Var3);
                        zj4 zj4Var = (zj4) arrayList.get(b2);
                        zj4 zj4Var2 = (zj4) arrayList.get(b3);
                        int i2 = zj4Var.a;
                        zj4Var.a = zj4Var2.a;
                        zj4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        dk4Var.K.M(zj4Var2.a, zj4Var.a);
                        int i4 = dk4Var.L;
                        if (i4 == b2) {
                            dk4Var.L = b3;
                            dk4Var.M = zj4Var.a;
                        } else if (i4 == b3) {
                            dk4Var.L = b2;
                            dk4Var.M = zj4Var2.a;
                        }
                        int i5 = dk4Var.s0;
                        if (i5 == b2) {
                            dk4Var.s0 = b3;
                            dk4Var.t0 = zj4Var.a;
                        } else if (i5 == b3) {
                            dk4Var.s0 = b2;
                            dk4Var.t0 = zj4Var2.a;
                        }
                        arrayList.set(b2, zj4Var2);
                        arrayList.set(b3, zj4Var);
                        dk4Var.o();
                        dk4Var.E = true;
                        dk4Var.G.setItemAnimator(dk4Var.u0);
                        t82Var.j(b2, b3);
                    }
                    break;
                }
                break;
            default:
                if (bh9Var.f == bh9Var2.f) {
                    fl4 fl4Var = ((FiltersSetupActivity) obj).b;
                    int b4 = bh9Var.b();
                    int b5 = bh9Var2.b();
                    FiltersSetupActivity filtersSetupActivity = fl4Var.e;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList2 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        dl4 dl4Var = (dl4) arrayList2.get(b4);
                        dl4 dl4Var2 = (dl4) arrayList2.get(b5);
                        if (dl4Var != null && dl4Var2 != null && (ni7Var = dl4Var.d) != null && (ni7Var2 = dl4Var2.d) != null) {
                            int i7 = ni7Var.f;
                            ni7Var.f = ni7Var2.f;
                            ni7Var2.f = i7;
                            ArrayList arrayList3 = filtersSetupActivity.getMessagesController().I0;
                            try {
                                arrayList3.set(b4 - filtersSetupActivity.r, dl4Var2.d);
                                arrayList3.set(b5 - filtersSetupActivity.r, dl4Var.d);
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

    @Override // t06
    public final void p(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, bh9Var, bh9Var2, i, i2, i3);
                break;
        }
    }

    @Override // t06
    public final void q(bh9 bh9Var, int i) {
        byte b = this.e;
        Object obj = this.g;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                ty3 ty3Var = (ty3) runnable;
                dk4 dk4Var = (dk4) obj;
                if (i != 0) {
                    dk4Var.G.O0(false);
                    bh9Var.a.setPressed(true);
                    xyb.h(dk4Var.d0, dk4Var.a, bh9Var.a);
                } else {
                    bm.r(ty3Var);
                    bm.g3(ty3Var, 320L);
                }
                if (bh9Var != null) {
                    bh9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            default:
                il4 il4Var = (il4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.O0(false);
                    bh9Var.a.setPressed(true);
                } else {
                    bm.r(il4Var);
                    bm.g3(il4Var, 320L);
                }
                if (bh9Var != null) {
                    View view = bh9Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof bl4) {
                        ((bl4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // t06
    public final void r(bh9 bh9Var) {
        byte b = this.e;
    }

    public ck4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new il4(this, (byte) 0);
    }

    private final void v(bh9 bh9Var) {
    }

    private final void w(bh9 bh9Var) {
    }

    private final void u(RecyclerView recyclerView, bh9 bh9Var, bh9 bh9Var2, int i, int i2, int i3) {
    }
}
