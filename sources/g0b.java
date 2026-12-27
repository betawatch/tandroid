// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g0b extends xm9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ t0b f;

    /* JADX WARN: Multi-variable type inference failed */
    public g0b(t0b t0bVar, Context context, int i) {
        this.f = t0bVar;
        this.c = context;
        this.d = i;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return true;
    }

    @Override // xm9
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((tza) arrayList.get(i2)).b) {
                return ((tza) arrayList.get(i2)).a;
            }
        }
        return ((tza) w50.g(1, arrayList)).a;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        int measuredHeight = pn9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (pn9Var.getMeasuredHeight() - pn9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // xm9
    public final void J(pn9 pn9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < pn9Var.getChildCount() && (i = t0b.R(pn9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, pn9Var, true);
            }
        }
    }

    @Override // xm9
    public final void K() {
        this.e = true;
        pza Q = this.f.Q(this.d);
        if (Q != null) {
            t0b.s1(Q, null, false);
        }
    }

    @Override // un9
    public final int b() {
        i0b[] i0bVarArr = this.f.i1;
        byte b = this.d;
        i0b i0bVar = i0bVarArr[b];
        if (i0bVar.o) {
            return i0bVar.c();
        }
        if (i0bVar.a.size() == 0 && !i0bVarArr[b].g) {
            return 1;
        }
        if (i0bVarArr[b].a.size() == 0) {
            i0b i0bVar2 = i0bVarArr[b];
            boolean[] zArr = i0bVar2.i;
            if ((!zArr[0] || !zArr[1]) && i0bVar2.l) {
                return 0;
            }
        }
        if (i0bVarArr[b].c() != 0) {
            int c = i0bVarArr[b].c();
            i0b i0bVar3 = i0bVarArr[b];
            return Math.max(c, i0bVar3.a.size() + i0bVar3.m);
        }
        i0b i0bVar4 = i0bVarArr[b];
        int size = i0bVar4.a.size() + i0bVar4.m;
        if (size == 0) {
            return size;
        }
        i0b i0bVar5 = i0bVarArr[b];
        boolean[] zArr2 = i0bVar5.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        int i = i0bVar5.n;
        return i != 0 ? size + i : size + 1;
    }

    @Override // un9
    public final int d(int i) {
        i0b[] i0bVarArr = this.f.i1;
        byte b = this.d;
        if (i0bVarArr[b].c.size() == 0 && !i0bVarArr[b].g) {
            return 9;
        }
        i0b i0bVar = i0bVarArr[b];
        int i2 = i0bVar.m;
        if (i < i2 || i >= i0bVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // un9
    public final int e() {
        return this.f.i1[this.d].c();
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        t0b t0bVar = this.f;
        long j = t0bVar.c1;
        SparseArray[] sparseArrayArr = t0bVar.S0;
        i0b i0bVar = t0bVar.i1[this.d];
        ArrayList arrayList = i0bVar.a;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 7) {
            if (view instanceof rwa) {
                rwa rwaVar = (rwa) view;
                hh7 hh7Var = (hh7) arrayList.get(i - i0bVar.m);
                rwaVar.c(hh7Var, i != arrayList.size() - 1);
                if (t0bVar.r1) {
                    rwaVar.b(sparseArrayArr[(hh7.E0(hh7Var.k) > j ? 1 : (hh7.E0(hh7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(hh7Var.i1()) >= 0, !t0bVar.U0);
                    return;
                } else {
                    rwaVar.b(false, !t0bVar.U0);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof nwa)) {
            nwa nwaVar = (nwa) view;
            hh7 hh7Var2 = (hh7) arrayList.get(i - i0bVar.m);
            nwaVar.f(hh7Var2, i != arrayList.size() - 1);
            if (t0bVar.r1) {
                nwaVar.e(sparseArrayArr[(hh7.E0(hh7Var2.k) > j ? 1 : (hh7.E0(hh7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(hh7Var2.i1()) >= 0, !t0bVar.U0);
            } else {
                nwaVar.e(false, !t0bVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View hp4Var;
        t0b t0bVar = this.f;
        ht4 ht4Var = t0bVar.b;
        ArrayList arrayList = t0bVar.x0;
        bqd bqdVar = t0bVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                ht4 ht4Var2 = new ht4(context, bqdVar);
                if (b2 == 2) {
                    ht4Var2.setViewType(4);
                } else {
                    ht4Var2.setViewType(3);
                }
                ht4Var2.x = false;
                ht4Var2.setIsSingleCell(true);
                ht4Var2.setGlobalGradientView(ht4Var);
                view = ht4Var2;
            } else {
                if (i == 9) {
                    wj G = t0b.G(b2, t0bVar.c1, bqdVar, context);
                    G.setLayoutParams(new co9(-1, -1));
                    return new zm9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    hp4Var = new hp4(this, context, bqdVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    hp4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        hp4Var = view2;
                    }
                }
                nwa nwaVar = (nwa) hp4Var;
                nwaVar.setGlobalGradientView(ht4Var);
                view = hp4Var;
                if (b2 == 4) {
                    t0bVar.y0.add(nwaVar);
                    view = hp4Var;
                }
            }
        } else {
            rwa rwaVar = new rwa(0, bqdVar, context);
            rwaVar.setGlobalGradientView(ht4Var);
            view = rwaVar;
        }
        return cz6.h(view, view, -1, -2);
    }
}
