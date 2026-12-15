// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class asa extends if9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ nsa f;

    /* JADX WARN: Multi-variable type inference failed */
    public asa(nsa nsaVar, Context context, int i) {
        this.f = nsaVar;
        this.c = context;
        this.d = i;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override // if9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((nra) arrayList.get(i2)).b) {
                return ((nra) arrayList.get(i2)).a;
            }
        }
        return ((nra) o40.h(1, arrayList)).a;
    }

    @Override // if9
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        int measuredHeight = ag9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // if9
    public final void J(ag9 ag9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ag9Var.getChildCount() && (i = nsa.S(ag9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, ag9Var, true);
            }
        }
    }

    @Override // if9
    public final void K() {
        this.e = true;
        gra R = this.f.R(this.d);
        if (R != null) {
            nsa.q1(R, null, false);
        }
    }

    @Override // fg9
    public final int b() {
        csa[] csaVarArr = this.f.w1;
        byte b = this.d;
        csa csaVar = csaVarArr[b];
        if (csaVar.o) {
            return csaVar.e();
        }
        if (csaVar.a.size() == 0 && !csaVarArr[b].g) {
            return 1;
        }
        if (csaVarArr[b].a.size() == 0) {
            csa csaVar2 = csaVarArr[b];
            boolean[] zArr = csaVar2.i;
            if ((!zArr[0] || !zArr[1]) && csaVar2.l) {
                return 0;
            }
        }
        if (csaVarArr[b].e() != 0) {
            return Math.max(csaVarArr[b].e(), csaVarArr[b].c().size() + csaVarArr[b].d());
        }
        int size = csaVarArr[b].c().size() + csaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        csa csaVar3 = csaVarArr[b];
        boolean[] zArr2 = csaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = csaVar3.r;
        if ((z ? csaVar3.u : csaVar3.n) != 0) {
            return (z ? csaVar3.u : csaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // fg9
    public final int d(int i) {
        csa[] csaVarArr = this.f.w1;
        byte b = this.d;
        if (csaVarArr[b].c.size() == 0 && !csaVarArr[b].g) {
            return 9;
        }
        csa csaVar = csaVarArr[b];
        int i2 = csaVar.m;
        if (i < i2 || i >= csaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // fg9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        nsa nsaVar = this.f;
        long j = nsaVar.m1;
        SparseArray[] sparseArrayArr = nsaVar.c1;
        csa csaVar = nsaVar.w1[this.d];
        ArrayList arrayList = csaVar.a;
        int i2 = bh9Var.f;
        View view = bh9Var.a;
        if (i2 == 7) {
            if (view instanceof foa) {
                foa foaVar = (foa) view;
                xa7 xa7Var = (xa7) arrayList.get(i - csaVar.m);
                foaVar.c(xa7Var, i != arrayList.size() - 1);
                if (nsaVar.F1) {
                    foaVar.b(sparseArrayArr[(xa7.B0(xa7Var.k) > j ? 1 : (xa7.B0(xa7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.f1()) >= 0, !nsaVar.e1);
                    return;
                } else {
                    foaVar.b(false, !nsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof boa)) {
            boa boaVar = (boa) view;
            xa7 xa7Var2 = (xa7) arrayList.get(i - csaVar.m);
            boaVar.f(xa7Var2, i != arrayList.size() - 1);
            if (nsaVar.F1) {
                boaVar.e(sparseArrayArr[(xa7.B0(xa7Var2.k) > j ? 1 : (xa7.B0(xa7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var2.f1()) >= 0, !nsaVar.e1);
            } else {
                boaVar.e(false, !nsaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        View view;
        View qk4Var;
        nsa nsaVar = this.f;
        oo4 oo4Var = nsaVar.E;
        ArrayList arrayList = nsaVar.J0;
        rxb rxbVar = nsaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                oo4 oo4Var2 = new oo4(context, rxbVar);
                if (b2 == 2) {
                    oo4Var2.setViewType(4);
                } else {
                    oo4Var2.setViewType(3);
                }
                oo4Var2.x = false;
                oo4Var2.setIsSingleCell(true);
                oo4Var2.setGlobalGradientView(oo4Var);
                view = oo4Var2;
            } else {
                if (i == 9) {
                    wi H = nsa.H(b2, nsaVar.m1, rxbVar, context);
                    H.setLayoutParams(new ng9(-1, -1));
                    return new kf9(H);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    qk4Var = new qk4(this, context, rxbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    qk4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        qk4Var = view2;
                    }
                }
                boa boaVar = (boa) qk4Var;
                boaVar.setGlobalGradientView(oo4Var);
                view = qk4Var;
                if (b2 == 4) {
                    nsaVar.K0.add(boaVar);
                    view = qk4Var;
                }
            }
        } else {
            foa foaVar = new foa(0, rxbVar, context);
            foaVar.setGlobalGradientView(oo4Var);
            view = foaVar;
        }
        return a37.h(view, view, -1, -2);
    }
}
