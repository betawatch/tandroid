// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class h0b extends kn9 {
    public final Context r;
    public final /* synthetic */ t0b s;

    public h0b(t0b t0bVar, Context context) {
        this.s = t0bVar;
        this.r = context;
    }

    @Override // xm9
    public final String F(int i) {
        return null;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // kn9
    public final int M(int i) {
        i0b[] i0bVarArr = this.s.i1;
        if ((i0bVarArr[3].c.size() == 0 && !i0bVarArr[3].g) || i >= i0bVarArr[3].c.size()) {
            return 1;
        }
        i0b i0bVar = i0bVarArr[3];
        return ((ArrayList) i0bVar.d.get(i0bVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // kn9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // kn9
    public final int P(int i, int i2) {
        i0b[] i0bVarArr = this.s.i1;
        if (i0bVarArr[3].c.size() == 0 && !i0bVarArr[3].g) {
            return 5;
        }
        if (i < i0bVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // kn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        i0b[] i0bVarArr = this.s.i1;
        int i = 1;
        if (i0bVarArr[3].c.size() == 0 && !i0bVarArr[3].g) {
            return 1;
        }
        int size = i0bVarArr[3].c.size();
        if (!i0bVarArr[3].c.isEmpty()) {
            boolean[] zArr = i0bVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // kn9
    public final View T(int i, View view) {
        t0b t0bVar = this.s;
        i0b[] i0bVarArr = t0bVar.i1;
        if (view == null) {
            view = new kh5(28, t0bVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < i0bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((kh5) view).setText(oo6.e0(((hh7) ((ArrayList) i0bVarArr[3].d.get((String) i0bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // kn9
    public final boolean V(int i, int i2, qo9 qo9Var) {
        i0b[] i0bVarArr = this.s.i1;
        if (i0bVarArr[3].c.size() != 0 || i0bVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        t0b t0bVar = this.s;
        i0b[] i0bVarArr = t0bVar.i1;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) i0bVarArr[3].d.get((String) i0bVarArr[3].c.get(i));
        int i4 = qo9Var.f;
        if (i4 == 3) {
            hh7 hh7Var = (hh7) arrayList.get(0);
            if (view instanceof kh5) {
                ((kh5) view).setText(oo6.e0(hh7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof uwa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            uwa uwaVar = (uwa) view;
            hh7 hh7Var2 = (hh7) arrayList.get(i2);
            uwaVar.H = i2 != arrayList.size() - 1 || (i == i0bVarArr[3].c.size() - 1 && i0bVarArr[3].g);
            uwaVar.e();
            uwaVar.f0 = hh7Var2;
            uwaVar.requestLayout();
            if (t0bVar.r1) {
                uwaVar.f(t0bVar.S0[(hh7.E0(hh7Var2.k) > t0bVar.c1 ? 1 : (hh7.E0(hh7Var2.k) == t0bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(hh7Var2.i1()) >= 0, !t0bVar.U0);
            } else {
                uwaVar.f(false, !t0bVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        kh5 kh5Var;
        t0b t0bVar = this.s;
        bqd bqdVar = t0bVar.u1;
        Context context = this.r;
        if (i == 3) {
            kh5Var = new kh5(28, bqdVar, context);
        } else if (i == 4) {
            uwa uwaVar = new uwa(0, bqdVar, context);
            uwaVar.setDelegate(t0bVar.J1);
            kh5Var = uwaVar;
        } else {
            if (i == 5) {
                wj G = t0b.G(3, t0bVar.c1, bqdVar, context);
                G.setLayoutParams(new co9(-1, -1));
                return new zm9(G);
            }
            ht4 ht4Var = new ht4(context, bqdVar);
            ht4Var.setIsSingleCell(true);
            ht4Var.x = false;
            ht4Var.setViewType(5);
            kh5Var = ht4Var;
        }
        return cz6.h(kh5Var, kh5Var, -1, -2);
    }
}
