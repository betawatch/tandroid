// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jla extends mb9 {
    public final Context r;
    public final /* synthetic */ tla s;

    public jla(tla tlaVar, Context context) {
        this.s = tlaVar;
        this.r = context;
    }

    @Override // za9
    public final String F(int i) {
        return null;
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // mb9
    public final int M(int i) {
        kla[] klaVarArr = this.s.i1;
        if ((klaVarArr[3].c.size() == 0 && !klaVarArr[3].g) || i >= klaVarArr[3].c.size()) {
            return 1;
        }
        kla klaVar = klaVarArr[3];
        return ((ArrayList) klaVar.d.get(klaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // mb9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // mb9
    public final int P(int i, int i2) {
        kla[] klaVarArr = this.s.i1;
        if (klaVarArr[3].c.size() == 0 && !klaVarArr[3].g) {
            return 5;
        }
        if (i < klaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // mb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        kla[] klaVarArr = this.s.i1;
        int i = 1;
        if (klaVarArr[3].c.size() == 0 && !klaVarArr[3].g) {
            return 1;
        }
        int size = klaVarArr[3].c.size();
        if (!klaVarArr[3].c.isEmpty()) {
            boolean[] zArr = klaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // mb9
    public final View T(int i, View view) {
        tla tlaVar = this.s;
        kla[] klaVarArr = tlaVar.i1;
        if (view == null) {
            view = new qa5(28, tlaVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < klaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((qa5) view).setText(rf6.e0(((z77) ((ArrayList) klaVarArr[3].d.get((String) klaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // mb9
    public final boolean V(int i, int i2, rc9 rc9Var) {
        kla[] klaVarArr = this.s.i1;
        if (klaVarArr[3].c.size() != 0 || klaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        tla tlaVar = this.s;
        kla[] klaVarArr = tlaVar.i1;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) klaVarArr[3].d.get((String) klaVarArr[3].c.get(i));
        int i4 = rc9Var.f;
        if (i4 == 3) {
            z77 z77Var = (z77) arrayList.get(0);
            if (view instanceof qa5) {
                ((qa5) view).setText(rf6.e0(z77Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof tia) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            tia tiaVar = (tia) view;
            z77 z77Var2 = (z77) arrayList.get(i2);
            tiaVar.H = i2 != arrayList.size() - 1 || (i == klaVarArr[3].c.size() - 1 && klaVarArr[3].g);
            tiaVar.e();
            tiaVar.f0 = z77Var2;
            tiaVar.requestLayout();
            if (tlaVar.r1) {
                tiaVar.f(tlaVar.S0[(z77.E0(z77Var2.k) > tlaVar.c1 ? 1 : (z77.E0(z77Var2.k) == tlaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var2.j1()) >= 0, !tlaVar.U0);
            } else {
                tiaVar.f(false, !tlaVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        qa5 qa5Var;
        tla tlaVar = this.s;
        wue wueVar = tlaVar.u1;
        Context context = this.r;
        if (i == 3) {
            qa5Var = new qa5(28, wueVar, context);
        } else if (i == 4) {
            tia tiaVar = new tia(0, wueVar, context);
            tiaVar.setDelegate(tlaVar.J1);
            qa5Var = tiaVar;
        } else {
            if (i == 5) {
                pj G = tla.G(3, tlaVar.c1, wueVar, context);
                G.setLayoutParams(new dc9(-1, -1));
                return new bb9(G);
            }
            zm4 zm4Var = new zm4(context, wueVar);
            zm4Var.setIsSingleCell(true);
            zm4Var.x = false;
            zm4Var.setViewType(5);
            qa5Var = zm4Var;
        }
        return zo6.j(qa5Var, qa5Var, -1, -2);
    }
}
