// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class esa extends yf9 {
    public final Context r;
    public final /* synthetic */ qsa s;

    public esa(qsa qsaVar, Context context) {
        this.s = qsaVar;
        this.r = context;
    }

    @Override // lf9
    public final String F(int i) {
        return null;
    }

    @Override // lf9
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // yf9
    public final int M(int i) {
        fsa[] fsaVarArr = this.s.w1;
        if ((fsaVarArr[3].c.size() == 0 && !fsaVarArr[3].g) || i >= fsaVarArr[3].c.size()) {
            return 1;
        }
        fsa fsaVar = fsaVarArr[3];
        return ((ArrayList) fsaVar.d.get(fsaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // yf9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // yf9
    public final int P(int i, int i2) {
        fsa[] fsaVarArr = this.s.w1;
        if (fsaVarArr[3].c.size() == 0 && !fsaVarArr[3].g) {
            return 5;
        }
        if (i < fsaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // yf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        fsa[] fsaVarArr = this.s.w1;
        int i = 1;
        if (fsaVarArr[3].c.size() == 0 && !fsaVarArr[3].g) {
            return 1;
        }
        int size = fsaVarArr[3].c.size();
        if (!fsaVarArr[3].c.isEmpty()) {
            boolean[] zArr = fsaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // yf9
    public final View T(int i, View view) {
        qsa qsaVar = this.s;
        fsa[] fsaVarArr = qsaVar.w1;
        if (view == null) {
            view = new ub5(28, qsaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < fsaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((ub5) view).setText(hi6.e0(((ab7) ((ArrayList) fsaVarArr[3].d.get((String) fsaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // yf9
    public final boolean V(int i, int i2, eh9 eh9Var) {
        fsa[] fsaVarArr = this.s.w1;
        if (fsaVarArr[3].c.size() != 0 || fsaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // yf9
    public final void W(int i, int i2, eh9 eh9Var) {
        qsa qsaVar = this.s;
        fsa[] fsaVarArr = qsaVar.w1;
        int i3 = eh9Var.f;
        View view = eh9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) fsaVarArr[3].d.get((String) fsaVarArr[3].c.get(i));
        int i4 = eh9Var.f;
        if (i4 == 3) {
            ab7 ab7Var = (ab7) arrayList.get(0);
            if (view instanceof ub5) {
                ((ub5) view).setText(hi6.e0(ab7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof loa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            loa loaVar = (loa) view;
            ab7 ab7Var2 = (ab7) arrayList.get(i2);
            loaVar.E = i2 != arrayList.size() - 1 || (i == fsaVarArr[3].c.size() - 1 && fsaVarArr[3].g);
            loaVar.e();
            loaVar.c0 = ab7Var2;
            loaVar.requestLayout();
            if (qsaVar.F1) {
                loaVar.f(qsaVar.c1[(ab7.B0(ab7Var2.k) > qsaVar.m1 ? 1 : (ab7.B0(ab7Var2.k) == qsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ab7Var2.f1()) >= 0, !qsaVar.e1);
            } else {
                loaVar.f(false, !qsaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        ub5 ub5Var;
        qsa qsaVar = this.s;
        yxb yxbVar = qsaVar.I1;
        Context context = this.r;
        if (i == 3) {
            ub5Var = new ub5(28, yxbVar, context);
        } else if (i == 4) {
            loa loaVar = new loa(0, yxbVar, context);
            loaVar.setDelegate(qsaVar.Y1);
            ub5Var = loaVar;
        } else {
            if (i == 5) {
                wi H = qsa.H(3, qsaVar.m1, yxbVar, context);
                H.setLayoutParams(new qg9(-1, -1));
                return new nf9(H);
            }
            qo4 qo4Var = new qo4(context, yxbVar);
            qo4Var.setIsSingleCell(true);
            qo4Var.x = false;
            qo4Var.setViewType(5);
            ub5Var = qo4Var;
        }
        return d37.h(ub5Var, ub5Var, -1, -2);
    }
}
