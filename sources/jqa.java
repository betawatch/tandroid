// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jqa extends ff9 {
    public final Context r;
    public final /* synthetic */ uqa s;

    public jqa(uqa uqaVar, Context context) {
        this.s = uqaVar;
        this.r = context;
    }

    @Override // se9
    public final String F(int i) {
        return null;
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ff9
    public final int M(int i) {
        kqa[] kqaVarArr = this.s.i1;
        if ((kqaVarArr[3].c.size() == 0 && !kqaVarArr[3].g) || i >= kqaVarArr[3].c.size()) {
            return 1;
        }
        kqa kqaVar = kqaVarArr[3];
        return ((ArrayList) kqaVar.d.get(kqaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // ff9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // ff9
    public final int P(int i, int i2) {
        kqa[] kqaVarArr = this.s.i1;
        if (kqaVarArr[3].c.size() == 0 && !kqaVarArr[3].g) {
            return 5;
        }
        if (i < kqaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // ff9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        kqa[] kqaVarArr = this.s.i1;
        int i = 1;
        if (kqaVarArr[3].c.size() == 0 && !kqaVarArr[3].g) {
            return 1;
        }
        int size = kqaVarArr[3].c.size();
        if (!kqaVarArr[3].c.isEmpty()) {
            boolean[] zArr = kqaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // ff9
    public final View T(int i, View view) {
        uqa uqaVar = this.s;
        kqa[] kqaVarArr = uqaVar.i1;
        if (view == null) {
            view = new id5(28, uqaVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < kqaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((id5) view).setText(ki6.e0(((xa7) ((ArrayList) kqaVarArr[3].d.get((String) kqaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // ff9
    public final boolean V(int i, int i2, kg9 kg9Var) {
        kqa[] kqaVarArr = this.s.i1;
        if (kqaVarArr[3].c.size() != 0 || kqaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // ff9
    public final void W(int i, int i2, kg9 kg9Var) {
        uqa uqaVar = this.s;
        kqa[] kqaVarArr = uqaVar.i1;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) kqaVarArr[3].d.get((String) kqaVarArr[3].c.get(i));
        int i4 = kg9Var.f;
        if (i4 == 3) {
            xa7 xa7Var = (xa7) arrayList.get(0);
            if (view instanceof id5) {
                ((id5) view).setText(ki6.e0(xa7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof kna) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            kna knaVar = (kna) view;
            xa7 xa7Var2 = (xa7) arrayList.get(i2);
            knaVar.H = i2 != arrayList.size() - 1 || (i == kqaVarArr[3].c.size() - 1 && kqaVarArr[3].g);
            knaVar.e();
            knaVar.f0 = xa7Var2;
            knaVar.requestLayout();
            if (uqaVar.r1) {
                knaVar.f(uqaVar.S0[(xa7.E0(xa7Var2.k) > uqaVar.c1 ? 1 : (xa7.E0(xa7Var2.k) == uqaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var2.j1()) >= 0, !uqaVar.U0);
            } else {
                knaVar.f(false, !uqaVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        id5 id5Var;
        uqa uqaVar = this.s;
        wie wieVar = uqaVar.u1;
        Context context = this.r;
        if (i == 3) {
            id5Var = new id5(28, wieVar, context);
        } else if (i == 4) {
            kna knaVar = new kna(0, wieVar, context);
            knaVar.setDelegate(uqaVar.J1);
            id5Var = knaVar;
        } else {
            if (i == 5) {
                nj G = uqa.G(3, uqaVar.c1, wieVar, context);
                G.setLayoutParams(new wf9(-1, -1));
                return new ue9(G);
            }
            kp4 kp4Var = new kp4(context, wieVar);
            kp4Var.setIsSingleCell(true);
            kp4Var.x = false;
            kp4Var.setViewType(5);
            id5Var = kp4Var;
        }
        return ss6.i(id5Var, id5Var, -1, -2);
    }
}
