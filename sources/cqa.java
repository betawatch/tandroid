// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class cqa extends xd9 {
    public final Context r;
    public final /* synthetic */ oqa s;

    public cqa(oqa oqaVar, Context context) {
        this.s = oqaVar;
        this.r = context;
    }

    @Override // kd9
    public final String F(int i) {
        return null;
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xd9
    public final int M(int i) {
        dqa[] dqaVarArr = this.s.w1;
        if ((dqaVarArr[3].c.size() == 0 && !dqaVarArr[3].g) || i >= dqaVarArr[3].c.size()) {
            return 1;
        }
        dqa dqaVar = dqaVarArr[3];
        return ((ArrayList) dqaVar.d.get(dqaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // xd9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // xd9
    public final int P(int i, int i2) {
        dqa[] dqaVarArr = this.s.w1;
        if (dqaVarArr[3].c.size() == 0 && !dqaVarArr[3].g) {
            return 5;
        }
        if (i < dqaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // xd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        dqa[] dqaVarArr = this.s.w1;
        int i = 1;
        if (dqaVarArr[3].c.size() == 0 && !dqaVarArr[3].g) {
            return 1;
        }
        int size = dqaVarArr[3].c.size();
        if (!dqaVarArr[3].c.isEmpty()) {
            boolean[] zArr = dqaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // xd9
    public final View T(int i, View view) {
        oqa oqaVar = this.s;
        dqa[] dqaVarArr = oqaVar.w1;
        if (view == null) {
            view = new w95(28, oqaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < dqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((w95) view).setText(fg6.e0(((k97) ((ArrayList) dqaVarArr[3].d.get((String) dqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // xd9
    public final boolean V(int i, int i2, ef9 ef9Var) {
        dqa[] dqaVarArr = this.s.w1;
        if (dqaVarArr[3].c.size() != 0 || dqaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // xd9
    public final void W(int i, int i2, ef9 ef9Var) {
        oqa oqaVar = this.s;
        dqa[] dqaVarArr = oqaVar.w1;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) dqaVarArr[3].d.get((String) dqaVarArr[3].c.get(i));
        int i4 = ef9Var.f;
        if (i4 == 3) {
            k97 k97Var = (k97) arrayList.get(0);
            if (view instanceof w95) {
                ((w95) view).setText(fg6.e0(k97Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof kma) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            kma kmaVar = (kma) view;
            k97 k97Var2 = (k97) arrayList.get(i2);
            kmaVar.E = i2 != arrayList.size() - 1 || (i == dqaVarArr[3].c.size() - 1 && dqaVarArr[3].g);
            kmaVar.e();
            kmaVar.c0 = k97Var2;
            kmaVar.requestLayout();
            if (oqaVar.F1) {
                kmaVar.f(oqaVar.c1[(k97.B0(k97Var2.k) > oqaVar.m1 ? 1 : (k97.B0(k97Var2.k) == oqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(k97Var2.f1()) >= 0, !oqaVar.e1);
            } else {
                kmaVar.f(false, !oqaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        w95 w95Var;
        oqa oqaVar = this.s;
        nvb nvbVar = oqaVar.I1;
        Context context = this.r;
        if (i == 3) {
            w95Var = new w95(28, nvbVar, context);
        } else if (i == 4) {
            kma kmaVar = new kma(0, nvbVar, context);
            kmaVar.setDelegate(oqaVar.Y1);
            w95Var = kmaVar;
        } else {
            if (i == 5) {
                qi H = oqa.H(3, oqaVar.m1, nvbVar, context);
                H.setLayoutParams(new qe9(-1, -1));
                return new md9(H);
            }
            wn4 wn4Var = new wn4(context, nvbVar);
            wn4Var.setIsSingleCell(true);
            wn4Var.x = false;
            wn4Var.setViewType(5);
            w95Var = wn4Var;
        }
        return ez6.h(w95Var, w95Var, -1, -2);
    }
}
