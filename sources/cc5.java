// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cc5 extends hg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hg9
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dc5) obj).f();
                break;
            case 1:
                ((b38) obj).f();
                break;
            case 2:
                ag9 ag9Var = (ag9) obj;
                ag9Var.Q0(true);
                if (ag9Var.r2) {
                    ag9Var.r1 = -1;
                    if (ag9Var.U1 == null) {
                        ag9Var.F1.setEmpty();
                    }
                }
                ag9Var.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                recyclerView.v0.f = true;
                boolean z = o21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.r0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // hg9
    public final void b(int i, int i2) {
        switch (this.a) {
            case 1:
                ((b38) this.b).m(i + 1, i2);
                break;
        }
    }

    @Override // hg9
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 3:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
                    StringBuilder n = zu2.n("onItemRangeChanged(", i, ", ", i2, ", ");
                    n.append(obj);
                    n.append(")");
                    laVar.h(n.toString());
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

    @Override // hg9
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dc5) obj).f();
                break;
            case 1:
                ((b38) obj).p(i + 1, i2);
                break;
            case 2:
                ag9 ag9Var = (ag9) obj;
                ag9Var.Q0(true);
                View view = ag9Var.q1;
                if (view != null && view.getAlpha() == 0.0f) {
                    ag9Var.r1 = -1;
                    ag9Var.m1();
                    break;
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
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

    @Override // hg9
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dc5) obj).f();
                break;
            case 1:
                ((b38) obj).m(i + 1, i2 + 2);
                break;
            case 3:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i != i2) {
                    boolean z = o21.a;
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

    @Override // hg9
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dc5) obj).f();
                break;
            case 1:
                ((b38) obj).q(i + 1, i2);
                break;
            case 2:
                ((ag9) obj).Q0(true);
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.m(null);
                la laVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) laVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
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
        int[] iArr = RecyclerView.R0;
        RecyclerView recyclerView = (RecyclerView) this.b;
        if (!recyclerView.I || !recyclerView.H) {
            recyclerView.requestLayout();
            return;
        }
        eg9 eg9Var = recyclerView.n;
        WeakHashMap weakHashMap = jrc.a;
        recyclerView.postOnAnimation(eg9Var);
    }
}
