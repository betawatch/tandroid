// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ai5 extends bo9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ai5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bo9
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ci5) obj).h();
                break;
            case 1:
                ((ma8) obj).f();
                break;
            case 2:
                un9 un9Var = (un9) obj;
                un9Var.R0(true);
                if (un9Var.u2) {
                    un9Var.u1 = -1;
                    if (un9Var.X1 == null) {
                        un9Var.I1.setEmpty();
                    }
                }
                un9Var.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                recyclerView.y0.f = true;
                boolean z = e41.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.s0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // bo9
    public final void b(int i, int i2) {
        switch (this.a) {
            case 1:
                ((ma8) this.b).m(i + 1, i2);
                break;
        }
    }

    @Override // bo9
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 3:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = e41.a;
                    StringBuilder p = yw2.p("onItemRangeChanged(", i, ", ", i2, ", ");
                    p.append(obj);
                    p.append(")");
                    laVar.h(p.toString());
                    arrayList.add(laVar.i(obj, 4, i, i2));
                    laVar.b |= 4;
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

    @Override // bo9
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ci5) obj).h();
                break;
            case 1:
                ((ma8) obj).p(i + 1, i2);
                break;
            case 2:
                un9 un9Var = (un9) obj;
                un9Var.R0(true);
                View view = un9Var.t1;
                if (view != null && view.getAlpha() == 0.0f) {
                    un9Var.u1 = -1;
                    un9Var.n1();
                    break;
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = e41.a;
                    laVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(laVar.i(null, 1, i, i2));
                    laVar.b = laVar.b | 1;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // bo9
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ci5) obj).h();
                break;
            case 1:
                ((ma8) obj).m(i + 1, i2 + 2);
                break;
            case 3:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i != i2) {
                    boolean z = e41.a;
                    laVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(laVar.i(null, 8, i, i2));
                    laVar.b = laVar.b | 8;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // bo9
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ci5) obj).h();
                break;
            case 1:
                ((ma8) obj).q(i + 1, i2);
                break;
            case 2:
                ((un9) obj).R0(true);
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.n(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = e41.a;
                    laVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(laVar.i(null, 2, i, i2));
                    laVar.b = laVar.b | 2;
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
        yn9 yn9Var = recyclerView.n;
        WeakHashMap weakHashMap = b3d.a;
        recyclerView.postOnAnimation(yn9Var);
    }
}
