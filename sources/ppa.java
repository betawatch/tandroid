// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ppa extends od9 {
    public final Context r;
    public final /* synthetic */ bqa s;

    public ppa(bqa bqaVar, Context context) {
        this.s = bqaVar;
        this.r = context;
    }

    @Override // bd9
    public final String F(int i) {
        return null;
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // od9
    public final int M(int i) {
        qpa[] qpaVarArr = this.s.w1;
        if ((qpaVarArr[3].c.size() == 0 && !qpaVarArr[3].g) || i >= qpaVarArr[3].c.size()) {
            return 1;
        }
        qpa qpaVar = qpaVarArr[3];
        return ((ArrayList) qpaVar.d.get(qpaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // od9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // od9
    public final int P(int i, int i2) {
        qpa[] qpaVarArr = this.s.w1;
        if (qpaVarArr[3].c.size() == 0 && !qpaVarArr[3].g) {
            return 5;
        }
        if (i < qpaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // od9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        qpa[] qpaVarArr = this.s.w1;
        int i = 1;
        if (qpaVarArr[3].c.size() == 0 && !qpaVarArr[3].g) {
            return 1;
        }
        int size = qpaVarArr[3].c.size();
        if (!qpaVarArr[3].c.isEmpty()) {
            boolean[] zArr = qpaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // od9
    public final View T(int i, View view) {
        bqa bqaVar = this.s;
        qpa[] qpaVarArr = bqaVar.w1;
        if (view == null) {
            view = new q95(28, bqaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < qpaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((q95) view).setText(ag6.e0(((e97) ((ArrayList) qpaVarArr[3].d.get((String) qpaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // od9
    public final boolean V(int i, int i2, ue9 ue9Var) {
        qpa[] qpaVarArr = this.s.w1;
        if (qpaVarArr[3].c.size() != 0 || qpaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // od9
    public final void W(int i, int i2, ue9 ue9Var) {
        bqa bqaVar = this.s;
        qpa[] qpaVarArr = bqaVar.w1;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) qpaVarArr[3].d.get((String) qpaVarArr[3].c.get(i));
        int i4 = ue9Var.f;
        if (i4 == 3) {
            e97 e97Var = (e97) arrayList.get(0);
            if (view instanceof q95) {
                ((q95) view).setText(ag6.e0(e97Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof yla) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            yla ylaVar = (yla) view;
            e97 e97Var2 = (e97) arrayList.get(i2);
            ylaVar.E = i2 != arrayList.size() - 1 || (i == qpaVarArr[3].c.size() - 1 && qpaVarArr[3].g);
            ylaVar.e();
            ylaVar.c0 = e97Var2;
            ylaVar.requestLayout();
            if (bqaVar.F1) {
                ylaVar.f(bqaVar.c1[(e97.B0(e97Var2.k) > bqaVar.m1 ? 1 : (e97.B0(e97Var2.k) == bqaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(e97Var2.f1()) >= 0, !bqaVar.e1);
            } else {
                ylaVar.f(false, !bqaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        q95 q95Var;
        bqa bqaVar = this.s;
        hvb hvbVar = bqaVar.I1;
        Context context = this.r;
        if (i == 3) {
            q95Var = new q95(28, hvbVar, context);
        } else if (i == 4) {
            yla ylaVar = new yla(0, hvbVar, context);
            ylaVar.setDelegate(bqaVar.Y1);
            q95Var = ylaVar;
        } else {
            if (i == 5) {
                ki H = bqa.H(3, bqaVar.m1, hvbVar, context);
                H.setLayoutParams(new ge9(-1, -1));
                return new dd9(H);
            }
            vn4 vn4Var = new vn4(context, hvbVar);
            vn4Var.setIsSingleCell(true);
            vn4Var.x = false;
            vn4Var.setViewType(5);
            q95Var = vn4Var;
        }
        return wx6.h(q95Var, q95Var, -1, -2);
    }
}
