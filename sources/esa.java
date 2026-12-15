// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class esa extends mf9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ rsa f;

    /* JADX WARN: Multi-variable type inference failed */
    public esa(rsa rsaVar, Context context, int i) {
        this.f = rsaVar;
        this.c = context;
        this.d = i;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        return true;
    }

    @Override // mf9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((rra) arrayList.get(i2)).b) {
                return ((rra) arrayList.get(i2)).a;
            }
        }
        return ((rra) o40.h(1, arrayList)).a;
    }

    @Override // mf9
    public final void G(eg9 eg9Var, float f, int[] iArr) {
        int measuredHeight = eg9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (eg9Var.getMeasuredHeight() - eg9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // mf9
    public final void J(eg9 eg9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < eg9Var.getChildCount() && (i = rsa.S(eg9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, eg9Var, true);
            }
        }
    }

    @Override // mf9
    public final void K() {
        this.e = true;
        lra R = this.f.R(this.d);
        if (R != null) {
            rsa.q1(R, null, false);
        }
    }

    @Override // jg9
    public final int b() {
        gsa[] gsaVarArr = this.f.w1;
        byte b = this.d;
        gsa gsaVar = gsaVarArr[b];
        if (gsaVar.o) {
            return gsaVar.e();
        }
        if (gsaVar.a.size() == 0 && !gsaVarArr[b].g) {
            return 1;
        }
        if (gsaVarArr[b].a.size() == 0) {
            gsa gsaVar2 = gsaVarArr[b];
            boolean[] zArr = gsaVar2.i;
            if ((!zArr[0] || !zArr[1]) && gsaVar2.l) {
                return 0;
            }
        }
        if (gsaVarArr[b].e() != 0) {
            return Math.max(gsaVarArr[b].e(), gsaVarArr[b].c().size() + gsaVarArr[b].d());
        }
        int size = gsaVarArr[b].c().size() + gsaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        gsa gsaVar3 = gsaVarArr[b];
        boolean[] zArr2 = gsaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = gsaVar3.r;
        if ((z ? gsaVar3.u : gsaVar3.n) != 0) {
            return (z ? gsaVar3.u : gsaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // jg9
    public final int d(int i) {
        gsa[] gsaVarArr = this.f.w1;
        byte b = this.d;
        if (gsaVarArr[b].c.size() == 0 && !gsaVarArr[b].g) {
            return 9;
        }
        gsa gsaVar = gsaVarArr[b];
        int i2 = gsaVar.m;
        if (i < i2 || i >= gsaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // jg9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        rsa rsaVar = this.f;
        long j = rsaVar.m1;
        SparseArray[] sparseArrayArr = rsaVar.c1;
        gsa gsaVar = rsaVar.w1[this.d];
        ArrayList arrayList = gsaVar.a;
        int i2 = fh9Var.f;
        View view = fh9Var.a;
        if (i2 == 7) {
            if (view instanceof joa) {
                joa joaVar = (joa) view;
                bb7 bb7Var = (bb7) arrayList.get(i - gsaVar.m);
                joaVar.c(bb7Var, i != arrayList.size() - 1);
                if (rsaVar.F1) {
                    joaVar.b(sparseArrayArr[(bb7.B0(bb7Var.k) > j ? 1 : (bb7.B0(bb7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(bb7Var.f1()) >= 0, !rsaVar.e1);
                    return;
                } else {
                    joaVar.b(false, !rsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof foa)) {
            foa foaVar = (foa) view;
            bb7 bb7Var2 = (bb7) arrayList.get(i - gsaVar.m);
            foaVar.f(bb7Var2, i != arrayList.size() - 1);
            if (rsaVar.F1) {
                foaVar.e(sparseArrayArr[(bb7.B0(bb7Var2.k) > j ? 1 : (bb7.B0(bb7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(bb7Var2.f1()) >= 0, !rsaVar.e1);
            } else {
                foaVar.e(false, !rsaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        View tk4Var;
        rsa rsaVar = this.f;
        ro4 ro4Var = rsaVar.E;
        ArrayList arrayList = rsaVar.J0;
        ayb aybVar = rsaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                ro4 ro4Var2 = new ro4(context, aybVar);
                if (b2 == 2) {
                    ro4Var2.setViewType(4);
                } else {
                    ro4Var2.setViewType(3);
                }
                ro4Var2.x = false;
                ro4Var2.setIsSingleCell(true);
                ro4Var2.setGlobalGradientView(ro4Var);
                view = ro4Var2;
            } else {
                if (i == 9) {
                    wi H = rsa.H(b2, rsaVar.m1, aybVar, context);
                    H.setLayoutParams(new rg9(-1, -1));
                    return new of9(H);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    tk4Var = new tk4(this, context, aybVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    tk4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        tk4Var = view2;
                    }
                }
                foa foaVar = (foa) tk4Var;
                foaVar.setGlobalGradientView(ro4Var);
                view = tk4Var;
                if (b2 == 4) {
                    rsaVar.K0.add(foaVar);
                    view = tk4Var;
                }
            }
        } else {
            joa joaVar = new joa(0, aybVar, context);
            joaVar.setGlobalGradientView(ro4Var);
            view = joaVar;
        }
        return e37.h(view, view, -1, -2);
    }
}
