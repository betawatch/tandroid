// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class f18 extends ke9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f18(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ke9
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g18) obj).f();
                break;
            case 1:
                ce9 ce9Var = (ce9) obj;
                ce9Var.P0(true);
                if (ce9Var.r2) {
                    ce9Var.r1 = -1;
                    if (ce9Var.U1 == null) {
                        ce9Var.F1.setEmpty();
                    }
                }
                ce9Var.invalidate();
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                recyclerView.v0.f = true;
                boolean z = j21.a;
                recyclerView.d.h("notifyDataSetChanged()");
                recyclerView.q0(true);
                if (!recyclerView.d.g()) {
                    recyclerView.requestLayout();
                    break;
                }
                break;
        }
    }

    @Override // ke9
    public final void b(int i, int i2) {
        switch (this.a) {
            case 0:
                ((g18) this.b).m(i + 1, i2);
                break;
        }
    }

    @Override // ke9
    public final void c(int i, int i2, Object obj) {
        switch (this.a) {
            case 2:
                RecyclerView recyclerView = (RecyclerView) this.b;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i2 >= 1) {
                    boolean z = j21.a;
                    StringBuilder o = gu2.o("onItemRangeChanged(", i, ", ", i2, ", ");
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

    @Override // ke9
    public final void d(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g18) obj).p(i + 1, i2);
                break;
            case 1:
                ce9 ce9Var = (ce9) obj;
                ce9Var.P0(true);
                View view = ce9Var.q1;
                if (view != null && view.getAlpha() == 0.0f) {
                    ce9Var.r1 = -1;
                    ce9Var.m1();
                    break;
                }
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i2 >= 1) {
                    boolean z = j21.a;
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

    @Override // ke9
    public final void e(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g18) obj).m(i + 1, i2 + 2);
                break;
            case 2:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i != i2) {
                    boolean z = j21.a;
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

    @Override // ke9
    public final void f(int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((g18) obj).q(i + 1, i2);
                break;
            case 1:
                ((ce9) obj).P0(true);
                break;
            default:
                RecyclerView recyclerView = (RecyclerView) obj;
                recyclerView.l(null);
                ka kaVar = recyclerView.d;
                ArrayList arrayList = (ArrayList) kaVar.d;
                if (i2 >= 1) {
                    boolean z = j21.a;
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
        ge9 ge9Var = recyclerView.n;
        WeakHashMap weakHashMap = gpc.a;
        recyclerView.postOnAnimation(ge9Var);
    }
}
