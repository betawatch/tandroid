// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class rd5 extends qf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rd5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qf9
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((td5) obj).h();
                break;
            case 1:
                ((o38) obj).f();
                break;
            case 2:
                kf9 kf9Var = (kf9) obj;
                kf9Var.R0(true);
                if (kf9Var.u2) {
                    kf9Var.u1 = -1;
                    if (kf9Var.X1 == null) {
                        kf9Var.I1.setEmpty();
                    }
                }
                kf9Var.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                recyclerView.y0.f = true;
                boolean z = y21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.s0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // qf9
    public final void b(int i, int i2) {
        switch (this.a) {
            case 1:
                ((o38) this.b).m(i + 1, i2);
                break;
        }
    }

    @Override // qf9
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 3:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i2 >= 1) {
                    boolean z = y21.a;
                    StringBuilder p = du2.p("onItemRangeChanged(", i, ", ", i2, ", ");
                    p.append(obj);
                    p.append(")");
                    jaVar.h(p.toString());
                    arrayList.add(jaVar.i(obj, 4, i, i2));
                    jaVar.b |= 4;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
            default:
                super.c(i, i2, obj);
                break;
        }
    }

    @Override // qf9
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((td5) obj).h();
                break;
            case 1:
                ((o38) obj).p(i + 1, i2);
                break;
            case 2:
                kf9 kf9Var = (kf9) obj;
                kf9Var.R0(true);
                View view = kf9Var.t1;
                if (view != null && view.getAlpha() == 0.0f) {
                    kf9Var.u1 = -1;
                    kf9Var.n1();
                    break;
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i2 >= 1) {
                    boolean z = y21.a;
                    jaVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(jaVar.i(null, 1, i, i2));
                    jaVar.b = jaVar.b | 1;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // qf9
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((td5) obj).h();
                break;
            case 1:
                ((o38) obj).m(i + 1, i2 + 2);
                break;
            case 3:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i != i2) {
                    boolean z = y21.a;
                    jaVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(jaVar.i(null, 8, i, i2));
                    jaVar.b = jaVar.b | 8;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // qf9
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((td5) obj).h();
                break;
            case 1:
                ((o38) obj).q(i + 1, i2);
                break;
            case 2:
                ((kf9) obj).R0(true);
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                ja jaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) jaVar.d;
                if (i2 >= 1) {
                    boolean z = y21.a;
                    jaVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(jaVar.i(null, 2, i, i2));
                    jaVar.b = jaVar.b | 2;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    public final void g() {
        int[] iArr = RecyclerView.U0;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (!recyclerView.L || !recyclerView.K) {
            recyclerView.requestLayout();
            return;
        }
        nf9 nf9Var = recyclerView.n;
        WeakHashMap weakHashMap = fef.a;
        recyclerView.postOnAnimation(nf9Var);
    }
}
