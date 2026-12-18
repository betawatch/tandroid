// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a0b extends wm9 {
    public final Context r;
    public final /* synthetic */ m0b s;

    public a0b(m0b m0bVar, Context context) {
        this.s = m0bVar;
        this.r = context;
    }

    @Override // jm9
    public final String F(int i) {
        return null;
    }

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // wm9
    public final int M(int i) {
        b0b[] b0bVarArr = this.s.g1;
        if ((b0bVarArr[3].c.size() == 0 && !b0bVarArr[3].g) || i >= b0bVarArr[3].c.size()) {
            return 1;
        }
        b0b b0bVar = b0bVarArr[3];
        return ((ArrayList) b0bVar.d.get(b0bVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // wm9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // wm9
    public final int P(int i, int i2) {
        b0b[] b0bVarArr = this.s.g1;
        if (b0bVarArr[3].c.size() == 0 && !b0bVarArr[3].g) {
            return 5;
        }
        if (i < b0bVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // wm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        b0b[] b0bVarArr = this.s.g1;
        int i = 1;
        if (b0bVarArr[3].c.size() == 0 && !b0bVarArr[3].g) {
            return 1;
        }
        int size = b0bVarArr[3].c.size();
        if (!b0bVarArr[3].c.isEmpty()) {
            boolean[] zArr = b0bVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // wm9
    public final View T(int i, View view) {
        m0b m0bVar = this.s;
        b0b[] b0bVarArr = m0bVar.g1;
        if (view == null) {
            view = new og5(28, m0bVar.s1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < b0bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((og5) view).setText(on6.e0(((ug7) ((ArrayList) b0bVarArr[3].d.get((String) b0bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // wm9
    public final boolean V(int i, int i2, co9 co9Var) {
        b0b[] b0bVarArr = this.s.g1;
        if (b0bVarArr[3].c.size() != 0 || b0bVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // wm9
    public final void W(int i, int i2, co9 co9Var) {
        m0b m0bVar = this.s;
        b0b[] b0bVarArr = m0bVar.g1;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) b0bVarArr[3].d.get((String) b0bVarArr[3].c.get(i));
        int i4 = co9Var.f;
        if (i4 == 3) {
            ug7 ug7Var = (ug7) arrayList.get(0);
            if (view instanceof og5) {
                ((og5) view).setText(on6.e0(ug7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof mwa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            mwa mwaVar = (mwa) view;
            ug7 ug7Var2 = (ug7) arrayList.get(i2);
            mwaVar.H = i2 != arrayList.size() - 1 || (i == b0bVarArr[3].c.size() - 1 && b0bVarArr[3].g);
            mwaVar.e();
            mwaVar.f0 = ug7Var2;
            mwaVar.requestLayout();
            if (m0bVar.p1) {
                mwaVar.f(m0bVar.Q0[(ug7.B0(ug7Var2.k) > m0bVar.a1 ? 1 : (ug7.B0(ug7Var2.k) == m0bVar.a1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ug7Var2.f1()) >= 0, !m0bVar.S0);
            } else {
                mwaVar.f(false, !m0bVar.S0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        og5 og5Var;
        m0b m0bVar = this.s;
        f6c f6cVar = m0bVar.s1;
        Context context = this.r;
        if (i == 3) {
            og5Var = new og5(28, f6cVar, context);
        } else if (i == 4) {
            mwa mwaVar = new mwa(0, f6cVar, context);
            mwaVar.setDelegate(m0bVar.H1);
            og5Var = mwaVar;
        } else {
            if (i == 5) {
                xi G = m0b.G(3, m0bVar.a1, f6cVar, context);
                G.setLayoutParams(new on9(-1, -1));
                return new lm9(G);
            }
            js4 js4Var = new js4(context, f6cVar);
            js4Var.setIsSingleCell(true);
            js4Var.x = false;
            js4Var.setViewType(5);
            og5Var = js4Var;
        }
        return ny6.g(og5Var, og5Var, -1, -2);
    }
}
