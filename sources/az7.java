// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class az7 extends dc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ az7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dc9
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bz7) obj).f();
                break;
            case 1:
                tb9 tb9Var = (tb9) obj;
                tb9Var.O0(true);
                if (tb9Var.r2) {
                    tb9Var.r1 = -1;
                    if (tb9Var.U1 == null) {
                        tb9Var.F1.setEmpty();
                    }
                }
                tb9Var.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                recyclerView.v0.f = true;
                boolean z = r11.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.q0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // dc9
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                ((bz7) this.b).l(i + 1, i2);
                break;
        }
    }

    @Override // dc9
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 2:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.l(null);
                ha haVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) haVar.d;
                if (i2 >= 1) {
                    boolean z = r11.a;
                    StringBuilder o = et2.o("onItemRangeChanged(", i, ", ", i2, ", ");
                    o.append(obj);
                    o.append(")");
                    haVar.h(o.toString());
                    arrayList.add(haVar.i(obj, 4, i, i2));
                    haVar.b |= 4;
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

    @Override // dc9
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bz7) obj).p(i + 1, i2);
                break;
            case 1:
                tb9 tb9Var = (tb9) obj;
                tb9Var.O0(true);
                View view = tb9Var.q1;
                if (view != null && view.getAlpha() == 0.0f) {
                    tb9Var.r1 = -1;
                    tb9Var.l1();
                    break;
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ha haVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) haVar.d;
                if (i2 >= 1) {
                    boolean z = r11.a;
                    haVar.h("onItemRangeInserted(" + i + ", " + i2 + ")");
                    arrayList.add(haVar.i(null, 1, i, i2));
                    haVar.b = haVar.b | 1;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // dc9
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bz7) obj).l(i + 1, i2 + 2);
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ha haVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) haVar.d;
                if (i != i2) {
                    boolean z = r11.a;
                    haVar.h("onItemRangeMoved(" + i + ", " + i2 + ", 1)");
                    arrayList.add(haVar.i(null, 8, i, i2));
                    haVar.b = haVar.b | 8;
                    if (arrayList.size() == 1) {
                        g();
                        break;
                    }
                }
                break;
        }
    }

    @Override // dc9
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bz7) obj).q(i + 1, i2);
                break;
            case 1:
                ((tb9) obj).O0(true);
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ha haVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) haVar.d;
                if (i2 >= 1) {
                    boolean z = r11.a;
                    haVar.h("onItemRangeRemoved(" + i + ", " + i2 + ")");
                    arrayList.add(haVar.i(null, 2, i, i2));
                    haVar.b = haVar.b | 2;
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
        zb9 zb9Var = recyclerView.n;
        WeakHashMap weakHashMap = lmc.a;
        recyclerView.postOnAnimation(zb9Var);
    }
}
