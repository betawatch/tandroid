// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hoa extends ub9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ uoa f;

    /* JADX WARN: Multi-variable type inference failed */
    public hoa(uoa uoaVar, Context context, int i) {
        this.f = uoaVar;
        this.c = context;
        this.d = i;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override // ub9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((tna) arrayList.get(i2)).b) {
                return ((tna) arrayList.get(i2)).a;
            }
        }
        return ((tna) z00.g(1, arrayList)).a;
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // ub9
    public final void J(mc9 mc9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < mc9Var.getChildCount() && (i = uoa.Q(mc9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, mc9Var, true);
            }
        }
    }

    @Override // ub9
    public final void K() {
        this.e = true;
        ona P = this.f.P(this.d);
        if (P != null) {
            uoa.m1(P, null, false);
        }
    }

    @Override // sc9
    public final int b() {
        joa[] joaVarArr = this.f.w1;
        byte b = this.d;
        joa joaVar = joaVarArr[b];
        if (joaVar.o) {
            return joaVar.e();
        }
        if (joaVar.a.size() == 0 && !joaVarArr[b].g) {
            return 1;
        }
        if (joaVarArr[b].a.size() == 0) {
            joa joaVar2 = joaVarArr[b];
            boolean[] zArr = joaVar2.i;
            if ((!zArr[0] || !zArr[1]) && joaVar2.l) {
                return 0;
            }
        }
        if (joaVarArr[b].e() != 0) {
            return Math.max(joaVarArr[b].e(), joaVarArr[b].c().size() + joaVarArr[b].d());
        }
        int size = joaVarArr[b].c().size() + joaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        joa joaVar3 = joaVarArr[b];
        boolean[] zArr2 = joaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = joaVar3.r;
        if ((z ? joaVar3.u : joaVar3.n) != 0) {
            return (z ? joaVar3.u : joaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // sc9
    public final int d(int i) {
        joa[] joaVarArr = this.f.w1;
        byte b = this.d;
        if (joaVarArr[b].c.size() == 0 && !joaVarArr[b].g) {
            return 9;
        }
        joa joaVar = joaVarArr[b];
        int i2 = joaVar.m;
        if (i < i2 || i >= joaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // sc9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        uoa uoaVar = this.f;
        long j = uoaVar.m1;
        SparseArray[] sparseArrayArr = uoaVar.c1;
        joa joaVar = uoaVar.w1[this.d];
        ArrayList arrayList = joaVar.a;
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 == 7) {
            if (view instanceof oka) {
                oka okaVar = (oka) view;
                t87 t87Var = (t87) arrayList.get(i - joaVar.m);
                okaVar.c(t87Var, i != arrayList.size() - 1);
                if (uoaVar.F1) {
                    okaVar.b(sparseArrayArr[(t87.B0(t87Var.k) > j ? 1 : (t87.B0(t87Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(t87Var.e1()) >= 0, !uoaVar.e1);
                    return;
                } else {
                    okaVar.b(false, !uoaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof kka)) {
            kka kkaVar = (kka) view;
            t87 t87Var2 = (t87) arrayList.get(i - joaVar.m);
            kkaVar.f(t87Var2, i != arrayList.size() - 1);
            if (uoaVar.F1) {
                kkaVar.e(sparseArrayArr[(t87.B0(t87Var2.k) > j ? 1 : (t87.B0(t87Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(t87Var2.e1()) >= 0, !uoaVar.e1);
            } else {
                kkaVar.e(false, !uoaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        View oj4Var;
        uoa uoaVar = this.f;
        ln4 ln4Var = uoaVar.E;
        ArrayList arrayList = uoaVar.J0;
        stb stbVar = uoaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                ln4 ln4Var2 = new ln4(context, stbVar);
                if (b2 == 2) {
                    ln4Var2.setViewType(4);
                } else {
                    ln4Var2.setViewType(3);
                }
                ln4Var2.x = false;
                ln4Var2.setIsSingleCell(true);
                ln4Var2.setGlobalGradientView(ln4Var);
                view = ln4Var2;
            } else {
                if (i == 9) {
                    ji G = uoa.G(b2, uoaVar.m1, stbVar, context);
                    G.setLayoutParams(new bd9(-1, -1));
                    return new wb9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    oj4Var = new oj4(this, context, stbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    oj4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        oj4Var = view2;
                    }
                }
                kka kkaVar = (kka) oj4Var;
                kkaVar.setGlobalGradientView(ln4Var);
                view = oj4Var;
                if (b2 == 4) {
                    uoaVar.K0.add(kkaVar);
                    view = oj4Var;
                }
            }
        } else {
            oka okaVar = new oka(0, stbVar, context);
            okaVar.setGlobalGradientView(ln4Var);
            view = okaVar;
        }
        return ny6.h(view, view, -1, -2);
    }
}
