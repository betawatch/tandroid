// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class k28 extends of9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k28(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // of9
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l28) obj).f();
                break;
            case 1:
                hf9 hf9Var = (hf9) obj;
                hf9Var.P0(true);
                if (hf9Var.r2) {
                    hf9Var.r1 = -1;
                    if (hf9Var.U1 == null) {
                        hf9Var.F1.setEmpty();
                    }
                }
                hf9Var.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                recyclerView.v0.f = true;
                boolean z = o21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.q0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // of9
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                ((l28) this.b).m(i + 1, i2);
                break;
        }
    }

    @Override // of9
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 2:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
                    StringBuilder o = lu2.o("onItemRangeChanged(", i, ", ", i2, ", ");
                    o.append(obj);
                    o.append(")");
                    kaVar.h(o.toString());
                    arrayList.add(kaVar.i(obj, 4, i, i2));
                    kaVar.b |= 4;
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

    @Override // of9
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l28) obj).p(i + 1, i2);
                break;
            case 1:
                hf9 hf9Var = (hf9) obj;
                hf9Var.P0(true);
                View view = hf9Var.q1;
                if (view != null && view.getAlpha() == 0.0f) {
                    hf9Var.r1 = -1;
                    hf9Var.m1();
                    break;
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
                    kaVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(kaVar.i(null, 1, i, i2));
                    kaVar.b = kaVar.b | 1;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // of9
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l28) obj).m(i + 1, i2 + 2);
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i != i2) {
                    boolean z = o21.a;
                    kaVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(kaVar.i(null, 8, i, i2));
                    kaVar.b = kaVar.b | 8;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // of9
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l28) obj).q(i + 1, i2);
                break;
            case 1:
                ((hf9) obj).P0(true);
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i2 >= 1) {
                    boolean z = o21.a;
                    kaVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(kaVar.i(null, 2, i, i2));
                    kaVar.b = kaVar.b | 2;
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
        lf9 lf9Var = recyclerView.n;
        WeakHashMap weakHashMap = aqc.a;
        recyclerView.postOnAnimation(lf9Var);
    }
}
