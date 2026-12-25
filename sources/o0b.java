// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class o0b extends pn9 {
    public final Context r;
    public final /* synthetic */ a1b s;

    public o0b(a1b a1bVar, Context context) {
        this.s = a1bVar;
        this.r = context;
    }

    @Override // cn9
    public final String F(int i) {
        return null;
    }

    @Override // cn9
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // pn9
    public final int M(int i) {
        p0b[] p0bVarArr = this.s.i1;
        if ((p0bVarArr[3].c.size() == 0 && !p0bVarArr[3].g) || i >= p0bVarArr[3].c.size()) {
            return 1;
        }
        p0b p0bVar = p0bVarArr[3];
        return ((ArrayList) p0bVar.d.get(p0bVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // pn9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // pn9
    public final int P(int i, int i2) {
        p0b[] p0bVarArr = this.s.i1;
        if (p0bVarArr[3].c.size() == 0 && !p0bVarArr[3].g) {
            return 5;
        }
        if (i < p0bVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // pn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        p0b[] p0bVarArr = this.s.i1;
        int i = 1;
        if (p0bVarArr[3].c.size() == 0 && !p0bVarArr[3].g) {
            return 1;
        }
        int size = p0bVarArr[3].c.size();
        if (!p0bVarArr[3].c.isEmpty()) {
            boolean[] zArr = p0bVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // pn9
    public final View T(int i, View view) {
        a1b a1bVar = this.s;
        p0b[] p0bVarArr = a1bVar.i1;
        if (view == null) {
            view = new rh5(28, a1bVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < p0bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((rh5) view).setText(uo6.e0(((qh7) ((ArrayList) p0bVarArr[3].d.get((String) p0bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // pn9
    public final boolean V(int i, int i2, vo9 vo9Var) {
        p0b[] p0bVarArr = this.s.i1;
        if (p0bVarArr[3].c.size() != 0 || p0bVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // pn9
    public final void W(int i, int i2, vo9 vo9Var) {
        a1b a1bVar = this.s;
        p0b[] p0bVarArr = a1bVar.i1;
        int i3 = vo9Var.f;
        View view = vo9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) p0bVarArr[3].d.get((String) p0bVarArr[3].c.get(i));
        int i4 = vo9Var.f;
        if (i4 == 3) {
            qh7 qh7Var = (qh7) arrayList.get(0);
            if (view instanceof rh5) {
                ((rh5) view).setText(uo6.e0(qh7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof cxa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            cxa cxaVar = (cxa) view;
            qh7 qh7Var2 = (qh7) arrayList.get(i2);
            cxaVar.H = i2 != arrayList.size() - 1 || (i == p0bVarArr[3].c.size() - 1 && p0bVarArr[3].g);
            cxaVar.e();
            cxaVar.f0 = qh7Var2;
            cxaVar.requestLayout();
            if (a1bVar.r1) {
                cxaVar.f(a1bVar.S0[(qh7.E0(qh7Var2.k) > a1bVar.c1 ? 1 : (qh7.E0(qh7Var2.k) == a1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(qh7Var2.i1()) >= 0, !a1bVar.U0);
            } else {
                cxaVar.f(false, !a1bVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        rh5 rh5Var;
        a1b a1bVar = this.s;
        z6c z6cVar = a1bVar.u1;
        Context context = this.r;
        if (i == 3) {
            rh5Var = new rh5(28, z6cVar, context);
        } else if (i == 4) {
            cxa cxaVar = new cxa(0, z6cVar, context);
            cxaVar.setDelegate(a1bVar.J1);
            rh5Var = cxaVar;
        } else {
            if (i == 5) {
                xj G = a1b.G(3, a1bVar.c1, z6cVar, context);
                G.setLayoutParams(new ho9(-1, -1));
                return new en9(G);
            }
            nt4 nt4Var = new nt4(context, z6cVar);
            nt4Var.setIsSingleCell(true);
            nt4Var.x = false;
            nt4Var.setViewType(5);
            rh5Var = nt4Var;
        }
        return jz6.h(rh5Var, rh5Var, -1, -2);
    }
}
