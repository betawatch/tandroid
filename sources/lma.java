// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lma extends z99 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ yma f;

    /* JADX WARN: Multi-variable type inference failed */
    public lma(yma ymaVar, Context context, int i) {
        this.f = ymaVar;
        this.c = context;
        this.d = i;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return true;
    }

    @Override // z99
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((yla) arrayList.get(i2)).b) {
                return ((yla) arrayList.get(i2)).a;
            }
        }
        return ((yla) b00.g(1, arrayList)).a;
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // z99
    public final void J(ra9 ra9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < ra9Var.getChildCount() && (i = yma.Q(ra9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, ra9Var, true);
            }
        }
    }

    @Override // z99
    public final void K() {
        this.e = true;
        tla P = this.f.P(this.d);
        if (P != null) {
            yma.m1(P, null, false);
        }
    }

    @Override // xa9
    public final int b() {
        nma[] nmaVarArr = this.f.w1;
        byte b = this.d;
        nma nmaVar = nmaVarArr[b];
        if (nmaVar.o) {
            return nmaVar.e();
        }
        if (nmaVar.a.size() == 0 && !nmaVarArr[b].g) {
            return 1;
        }
        if (nmaVarArr[b].a.size() == 0) {
            nma nmaVar2 = nmaVarArr[b];
            boolean[] zArr = nmaVar2.i;
            if ((!zArr[0] || !zArr[1]) && nmaVar2.l) {
                return 0;
            }
        }
        if (nmaVarArr[b].e() != 0) {
            return Math.max(nmaVarArr[b].e(), nmaVarArr[b].c().size() + nmaVarArr[b].d());
        }
        int size = nmaVarArr[b].c().size() + nmaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        nma nmaVar3 = nmaVarArr[b];
        boolean[] zArr2 = nmaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = nmaVar3.r;
        if ((z ? nmaVar3.u : nmaVar3.n) != 0) {
            return (z ? nmaVar3.u : nmaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // xa9
    public final int d(int i) {
        nma[] nmaVarArr = this.f.w1;
        byte b = this.d;
        if (nmaVarArr[b].c.size() == 0 && !nmaVarArr[b].g) {
            return 9;
        }
        nma nmaVar = nmaVarArr[b];
        int i2 = nmaVar.m;
        if (i < i2 || i >= nmaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // xa9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        yma ymaVar = this.f;
        long j = ymaVar.m1;
        SparseArray[] sparseArrayArr = ymaVar.c1;
        nma nmaVar = ymaVar.w1[this.d];
        ArrayList arrayList = nmaVar.a;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 7) {
            if (view instanceof sia) {
                sia siaVar = (sia) view;
                a77 a77Var = (a77) arrayList.get(i - nmaVar.m);
                siaVar.c(a77Var, i != arrayList.size() - 1);
                if (ymaVar.F1) {
                    siaVar.b(sparseArrayArr[(a77.B0(a77Var.k) > j ? 1 : (a77.B0(a77Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a77Var.e1()) >= 0, !ymaVar.e1);
                    return;
                } else {
                    siaVar.b(false, !ymaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof oia)) {
            oia oiaVar = (oia) view;
            a77 a77Var2 = (a77) arrayList.get(i - nmaVar.m);
            oiaVar.f(a77Var2, i != arrayList.size() - 1);
            if (ymaVar.F1) {
                oiaVar.e(sparseArrayArr[(a77.B0(a77Var2.k) > j ? 1 : (a77.B0(a77Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a77Var2.e1()) >= 0, !ymaVar.e1);
            } else {
                oiaVar.e(false, !ymaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View vh4Var;
        yma ymaVar = this.f;
        ul4 ul4Var = ymaVar.E;
        ArrayList arrayList = ymaVar.J0;
        trb trbVar = ymaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                ul4 ul4Var2 = new ul4(context, trbVar);
                if (b2 == 2) {
                    ul4Var2.setViewType(4);
                } else {
                    ul4Var2.setViewType(3);
                }
                ul4Var2.x = false;
                ul4Var2.setIsSingleCell(true);
                ul4Var2.setGlobalGradientView(ul4Var);
                view = ul4Var2;
            } else {
                if (i == 9) {
                    ci G = yma.G(b2, ymaVar.m1, trbVar, context);
                    G.setLayoutParams(new gb9(-1, -1));
                    return new ba9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    vh4Var = new vh4(this, context, trbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    vh4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        vh4Var = view2;
                    }
                }
                oia oiaVar = (oia) vh4Var;
                oiaVar.setGlobalGradientView(ul4Var);
                view = vh4Var;
                if (b2 == 4) {
                    ymaVar.K0.add(oiaVar);
                    view = vh4Var;
                }
            }
        } else {
            sia siaVar = new sia(0, trbVar, context);
            siaVar.setGlobalGradientView(ul4Var);
            view = siaVar;
        }
        return uv6.h(view, view, -1, -2);
    }
}
