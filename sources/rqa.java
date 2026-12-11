// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rqa extends ge9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ era f;

    /* JADX WARN: Multi-variable type inference failed */
    public rqa(era eraVar, Context context, int i) {
        this.f = eraVar;
        this.c = context;
        this.d = i;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override // ge9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((eqa) arrayList.get(i2)).b) {
                return ((eqa) arrayList.get(i2)).a;
            }
        }
        return ((eqa) j10.g(1, arrayList)).a;
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // ge9
    public final void J(ye9 ye9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ye9Var.getChildCount() && (i = era.S(ye9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, ye9Var, true);
            }
        }
    }

    @Override // ge9
    public final void K() {
        this.e = true;
        ypa R = this.f.R(this.d);
        if (R != null) {
            era.q1(R, null, false);
        }
    }

    @Override // df9
    public final int b() {
        tqa[] tqaVarArr = this.f.w1;
        byte b = this.d;
        tqa tqaVar = tqaVarArr[b];
        if (tqaVar.o) {
            return tqaVar.e();
        }
        if (tqaVar.a.size() == 0 && !tqaVarArr[b].g) {
            return 1;
        }
        if (tqaVarArr[b].a.size() == 0) {
            tqa tqaVar2 = tqaVarArr[b];
            boolean[] zArr = tqaVar2.i;
            if ((!zArr[0] || !zArr[1]) && tqaVar2.l) {
                return 0;
            }
        }
        if (tqaVarArr[b].e() != 0) {
            return Math.max(tqaVarArr[b].e(), tqaVarArr[b].c().size() + tqaVarArr[b].d());
        }
        int size = tqaVarArr[b].c().size() + tqaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        tqa tqaVar3 = tqaVarArr[b];
        boolean[] zArr2 = tqaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = tqaVar3.r;
        if ((z ? tqaVar3.u : tqaVar3.n) != 0) {
            return (z ? tqaVar3.u : tqaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // df9
    public final int d(int i) {
        tqa[] tqaVarArr = this.f.w1;
        byte b = this.d;
        if (tqaVarArr[b].c.size() == 0 && !tqaVarArr[b].g) {
            return 9;
        }
        tqa tqaVar = tqaVarArr[b];
        int i2 = tqaVar.m;
        if (i < i2 || i >= tqaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // df9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        era eraVar = this.f;
        long j = eraVar.m1;
        SparseArray[] sparseArrayArr = eraVar.c1;
        tqa tqaVar = eraVar.w1[this.d];
        ArrayList arrayList = tqaVar.a;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 7) {
            if (view instanceof wma) {
                wma wmaVar = (wma) view;
                ca7 ca7Var = (ca7) arrayList.get(i - tqaVar.m);
                wmaVar.c(ca7Var, i != arrayList.size() - 1);
                if (eraVar.F1) {
                    wmaVar.b(sparseArrayArr[(ca7.B0(ca7Var.k) > j ? 1 : (ca7.B0(ca7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ca7Var.f1()) >= 0, !eraVar.e1);
                    return;
                } else {
                    wmaVar.b(false, !eraVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof rma)) {
            rma rmaVar = (rma) view;
            ca7 ca7Var2 = (ca7) arrayList.get(i - tqaVar.m);
            rmaVar.f(ca7Var2, i != arrayList.size() - 1);
            if (eraVar.F1) {
                rmaVar.e(sparseArrayArr[(ca7.B0(ca7Var2.k) > j ? 1 : (ca7.B0(ca7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(ca7Var2.f1()) >= 0, !eraVar.e1);
            } else {
                rmaVar.e(false, !eraVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        View ek4Var;
        era eraVar = this.f;
        ao4 ao4Var = eraVar.E;
        ArrayList arrayList = eraVar.J0;
        ewb ewbVar = eraVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                ao4 ao4Var2 = new ao4(context, ewbVar);
                if (b2 == 2) {
                    ao4Var2.setViewType(4);
                } else {
                    ao4Var2.setViewType(3);
                }
                ao4Var2.x = false;
                ao4Var2.setIsSingleCell(true);
                ao4Var2.setGlobalGradientView(ao4Var);
                view = ao4Var2;
            } else {
                if (i == 9) {
                    vi H = era.H(b2, eraVar.m1, ewbVar, context);
                    H.setLayoutParams(new lf9(-1, -1));
                    return new ie9(H);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    ek4Var = new ek4(this, context, ewbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    ek4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        ek4Var = view2;
                    }
                }
                rma rmaVar = (rma) ek4Var;
                rmaVar.setGlobalGradientView(ao4Var);
                view = ek4Var;
                if (b2 == 4) {
                    eraVar.K0.add(rmaVar);
                    view = ek4Var;
                }
            }
        } else {
            wma wmaVar = new wma(0, ewbVar, context);
            wmaVar.setGlobalGradientView(ao4Var);
            view = wmaVar;
        }
        return xz6.h(view, view, -1, -2);
    }
}
