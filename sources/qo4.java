// default package

import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.FiltersSetupActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qo4 extends z66 {
    public final /* synthetic */ byte e;
    public final Runnable f;
    public final /* synthetic */ Object g;

    public qo4(ro4 ro4Var) {
        this.e = (byte) 0;
        this.g = ro4Var;
        this.f = new f24((Object) this, (byte) 28);
    }

    @Override // z66
    public final void a(RecyclerView recyclerView, qo9 qo9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, qo9Var);
                View view = qo9Var.a;
                view.setPressed(false);
                view.setBackground(null);
                view.setTag(R.id.dragging, null);
                break;
            default:
                super.a(recyclerView, qo9Var);
                View view2 = qo9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                if (view2 instanceof sp4) {
                    ((sp4) view2).setDragging(false);
                    break;
                }
                break;
        }
    }

    @Override // z66
    public final int f(RecyclerView recyclerView, qo9 qo9Var) {
        switch (this.e) {
            case 0:
                ro4 ro4Var = (ro4) this.g;
                return (!wp7.w1(aee.w0).T3() || (ro4Var.n && !(qo9Var.b() == 0 && ((no4) ro4Var.h.get(0)).e && !aee.h(aee.w0).p()))) ? z66.m(12, 0) : z66.m(0, 0);
            default:
                return qo9Var.f != 2 ? z66.m(0, 0) : z66.m(3, 0);
        }
    }

    @Override // z66
    public final boolean l() {
        switch (this.e) {
            case 0:
                return ((ro4) this.g).n;
            default:
                return true;
        }
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        cp7 cp7Var;
        cp7 cp7Var2;
        byte b = this.e;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (!wp7.w1(aee.w0).T3() || ((qo9Var.b() != 0 && qo9Var2.b() != 0) || aee.h(aee.w0).p())) {
                    la2 la2Var = ((ro4) obj).M;
                    int b2 = qo9Var.b();
                    int b3 = qo9Var2.b();
                    ro4 ro4Var = (ro4) la2Var.e;
                    ArrayList arrayList = ro4Var.h;
                    SparseIntArray sparseIntArray = ro4Var.p0;
                    int size = arrayList.size();
                    if (b2 >= 0 && b3 >= 0 && b2 < size && b3 < size) {
                        ArrayList V0 = wp7.w1(aee.w0).V0();
                        cp7 cp7Var3 = (cp7) V0.get(b2);
                        cp7 cp7Var4 = (cp7) V0.get(b3);
                        int i = cp7Var3.f;
                        cp7Var3.f = cp7Var4.f;
                        cp7Var4.f = i;
                        V0.set(b2, cp7Var4);
                        V0.set(b3, cp7Var3);
                        no4 no4Var = (no4) arrayList.get(b2);
                        no4 no4Var2 = (no4) arrayList.get(b3);
                        int i2 = no4Var.a;
                        no4Var.a = no4Var2.a;
                        no4Var2.a = i2;
                        int i3 = sparseIntArray.get(b2);
                        sparseIntArray.put(b2, sparseIntArray.get(b3));
                        sparseIntArray.put(b3, i3);
                        ro4Var.N.q(no4Var2.a, no4Var.a);
                        int i4 = ro4Var.O;
                        if (i4 == b2) {
                            ro4Var.O = b3;
                            ro4Var.P = no4Var.a;
                        } else if (i4 == b3) {
                            ro4Var.O = b2;
                            ro4Var.P = no4Var2.a;
                        }
                        int i5 = ro4Var.v0;
                        if (i5 == b2) {
                            ro4Var.v0 = b3;
                            ro4Var.w0 = no4Var.a;
                        } else if (i5 == b3) {
                            ro4Var.v0 = b2;
                            ro4Var.w0 = no4Var2.a;
                        }
                        arrayList.set(b2, no4Var2);
                        arrayList.set(b3, no4Var);
                        ro4Var.o();
                        ro4Var.H = true;
                        ro4Var.J.setItemAnimator(ro4Var.x0);
                        la2Var.j(b2, b3);
                    }
                    break;
                }
                break;
            default:
                if (qo9Var.f == qo9Var2.f) {
                    wp4 wp4Var = ((FiltersSetupActivity) obj).b;
                    int b4 = qo9Var.b();
                    int b5 = qo9Var2.b();
                    FiltersSetupActivity filtersSetupActivity = wp4Var.e;
                    int i6 = filtersSetupActivity.r;
                    ArrayList arrayList2 = filtersSetupActivity.n;
                    if (b4 >= i6 && b5 >= i6) {
                        up4 up4Var = (up4) arrayList2.get(b4);
                        up4 up4Var2 = (up4) arrayList2.get(b5);
                        if (up4Var != null && up4Var2 != null && (cp7Var = up4Var.d) != null && (cp7Var2 = up4Var2.d) != null) {
                            int i7 = cp7Var.f;
                            cp7Var.f = cp7Var2.f;
                            cp7Var2.f = i7;
                            ArrayList arrayList3 = filtersSetupActivity.getMessagesController().L0;
                            try {
                                arrayList3.set(b4 - filtersSetupActivity.r, up4Var2.d);
                                arrayList3.set(b5 - filtersSetupActivity.r, up4Var.d);
                            } catch (Exception unused) {
                            }
                            filtersSetupActivity.e = true;
                            filtersSetupActivity.o0(true);
                        }
                    }
                    break;
                }
                break;
        }
        return true;
    }

    @Override // z66
    public final void p(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 1:
                break;
            default:
                super.p(recyclerView, qo9Var, qo9Var2, i, i2, i3);
                break;
        }
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        byte b = this.e;
        Object obj = this.g;
        Runnable runnable = this.f;
        switch (b) {
            case 0:
                f24 f24Var = (f24) runnable;
                ro4 ro4Var = (ro4) obj;
                if (i != 0) {
                    ro4Var.J.P0(false);
                    qo9Var.a.setPressed(true);
                    hrd.h(ro4Var.g0, ro4Var.a, qo9Var.a);
                } else {
                    an.r(f24Var);
                    an.i3(f24Var, 320L);
                }
                if (qo9Var != null) {
                    qo9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            default:
                ap4 ap4Var = (ap4) runnable;
                if (i != 0) {
                    ((FiltersSetupActivity) obj).a.P0(false);
                    qo9Var.a.setPressed(true);
                } else {
                    an.r(ap4Var);
                    an.i3(ap4Var, 320L);
                }
                if (qo9Var != null) {
                    View view = qo9Var.a;
                    view.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    if (view instanceof sp4) {
                        ((sp4) view).setDragging(i == 2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // z66
    public final void r(qo9 qo9Var) {
        byte b = this.e;
    }

    public qo4(FiltersSetupActivity filtersSetupActivity) {
        this.e = (byte) 1;
        this.g = filtersSetupActivity;
        this.f = new ap4(this, (byte) 3);
    }

    private final void v(qo9 qo9Var) {
    }

    private final void w(qo9 qo9Var) {
    }

    private final void u(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2, int i, int i2, int i3) {
    }
}
