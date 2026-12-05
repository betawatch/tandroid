// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class opa extends bd9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ bqa f;

    /* JADX WARN: Multi-variable type inference failed */
    public opa(bqa bqaVar, Context context, int i) {
        this.f = bqaVar;
        this.c = context;
        this.d = i;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override // bd9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((bpa) arrayList.get(i2)).b) {
                return ((bpa) arrayList.get(i2)).a;
            }
        }
        return ((bpa) a10.g(1, arrayList)).a;
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (td9Var.getMeasuredHeight() - td9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // bd9
    public final void J(td9 td9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < td9Var.getChildCount() && (i = bqa.S(td9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, td9Var, true);
            }
        }
    }

    @Override // bd9
    public final void K() {
        this.e = true;
        xoa R = this.f.R(this.d);
        if (R != null) {
            bqa.q1(R, null, false);
        }
    }

    @Override // yd9
    public final int b() {
        qpa[] qpaVarArr = this.f.w1;
        byte b = this.d;
        qpa qpaVar = qpaVarArr[b];
        if (qpaVar.o) {
            return qpaVar.e();
        }
        if (qpaVar.a.size() == 0 && !qpaVarArr[b].g) {
            return 1;
        }
        if (qpaVarArr[b].a.size() == 0) {
            qpa qpaVar2 = qpaVarArr[b];
            boolean[] zArr = qpaVar2.i;
            if ((!zArr[0] || !zArr[1]) && qpaVar2.l) {
                return 0;
            }
        }
        if (qpaVarArr[b].e() != 0) {
            return Math.max(qpaVarArr[b].e(), qpaVarArr[b].c().size() + qpaVarArr[b].d());
        }
        int size = qpaVarArr[b].c().size() + qpaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        qpa qpaVar3 = qpaVarArr[b];
        boolean[] zArr2 = qpaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = qpaVar3.r;
        if ((z ? qpaVar3.u : qpaVar3.n) != 0) {
            return (z ? qpaVar3.u : qpaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // yd9
    public final int d(int i) {
        qpa[] qpaVarArr = this.f.w1;
        byte b = this.d;
        if (qpaVarArr[b].c.size() == 0 && !qpaVarArr[b].g) {
            return 9;
        }
        qpa qpaVar = qpaVarArr[b];
        int i2 = qpaVar.m;
        if (i < i2 || i >= qpaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // yd9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        bqa bqaVar = this.f;
        long j = bqaVar.m1;
        SparseArray[] sparseArrayArr = bqaVar.c1;
        qpa qpaVar = bqaVar.w1[this.d];
        ArrayList arrayList = qpaVar.a;
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 == 7) {
            if (view instanceof vla) {
                vla vlaVar = (vla) view;
                e97 e97Var = (e97) arrayList.get(i - qpaVar.m);
                vlaVar.c(e97Var, i != arrayList.size() - 1);
                if (bqaVar.F1) {
                    vlaVar.b(sparseArrayArr[(e97.B0(e97Var.k) > j ? 1 : (e97.B0(e97Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(e97Var.f1()) >= 0, !bqaVar.e1);
                    return;
                } else {
                    vlaVar.b(false, !bqaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof qla)) {
            qla qlaVar = (qla) view;
            e97 e97Var2 = (e97) arrayList.get(i - qpaVar.m);
            qlaVar.f(e97Var2, i != arrayList.size() - 1);
            if (bqaVar.F1) {
                qlaVar.e(sparseArrayArr[(e97.B0(e97Var2.k) > j ? 1 : (e97.B0(e97Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(e97Var2.f1()) >= 0, !bqaVar.e1);
            } else {
                qlaVar.e(false, !bqaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        View view;
        View yj4Var;
        bqa bqaVar = this.f;
        vn4 vn4Var = bqaVar.E;
        ArrayList arrayList = bqaVar.J0;
        hvb hvbVar = bqaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                vn4 vn4Var2 = new vn4(context, hvbVar);
                if (b2 == 2) {
                    vn4Var2.setViewType(4);
                } else {
                    vn4Var2.setViewType(3);
                }
                vn4Var2.x = false;
                vn4Var2.setIsSingleCell(true);
                vn4Var2.setGlobalGradientView(vn4Var);
                view = vn4Var2;
            } else {
                if (i == 9) {
                    ki H = bqa.H(b2, bqaVar.m1, hvbVar, context);
                    H.setLayoutParams(new ge9(-1, -1));
                    return new dd9(H);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    yj4Var = new yj4(this, context, hvbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    yj4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        yj4Var = view2;
                    }
                }
                qla qlaVar = (qla) yj4Var;
                qlaVar.setGlobalGradientView(vn4Var);
                view = yj4Var;
                if (b2 == 4) {
                    bqaVar.K0.add(qlaVar);
                    view = yj4Var;
                }
            }
        } else {
            vla vlaVar = new vla(0, hvbVar, context);
            vlaVar.setGlobalGradientView(vn4Var);
            view = vlaVar;
        }
        return wx6.h(view, view, -1, -2);
    }
}
