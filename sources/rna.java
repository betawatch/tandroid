// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rna extends bb9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ eoa f;

    /* JADX WARN: Multi-variable type inference failed */
    public rna(eoa eoaVar, Context context, int i) {
        this.f = eoaVar;
        this.c = context;
        this.d = i;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override // bb9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((ena) arrayList.get(i2)).b) {
                return ((ena) arrayList.get(i2)).a;
            }
        }
        return ((ena) m00.g(1, arrayList)).a;
    }

    @Override // bb9
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        int measuredHeight = tb9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // bb9
    public final void J(tb9 tb9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < tb9Var.getChildCount() && (i = eoa.Q(tb9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, tb9Var, true);
            }
        }
    }

    @Override // bb9
    public final void K() {
        this.e = true;
        zma P = this.f.P(this.d);
        if (P != null) {
            eoa.m1(P, null, false);
        }
    }

    @Override // bc9
    public final int b() {
        tna[] tnaVarArr = this.f.w1;
        byte b = this.d;
        tna tnaVar = tnaVarArr[b];
        if (tnaVar.o) {
            return tnaVar.e();
        }
        if (tnaVar.a.size() == 0 && !tnaVarArr[b].g) {
            return 1;
        }
        if (tnaVarArr[b].a.size() == 0) {
            tna tnaVar2 = tnaVarArr[b];
            boolean[] zArr = tnaVar2.i;
            if ((!zArr[0] || !zArr[1]) && tnaVar2.l) {
                return 0;
            }
        }
        if (tnaVarArr[b].e() != 0) {
            return Math.max(tnaVarArr[b].e(), tnaVarArr[b].c().size() + tnaVarArr[b].d());
        }
        int size = tnaVarArr[b].c().size() + tnaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        tna tnaVar3 = tnaVarArr[b];
        boolean[] zArr2 = tnaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = tnaVar3.r;
        if ((z ? tnaVar3.u : tnaVar3.n) != 0) {
            return (z ? tnaVar3.u : tnaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // bc9
    public final int d(int i) {
        tna[] tnaVarArr = this.f.w1;
        byte b = this.d;
        if (tnaVarArr[b].c.size() == 0 && !tnaVarArr[b].g) {
            return 9;
        }
        tna tnaVar = tnaVarArr[b];
        int i2 = tnaVar.m;
        if (i < i2 || i >= tnaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // bc9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        eoa eoaVar = this.f;
        long j = eoaVar.m1;
        SparseArray[] sparseArrayArr = eoaVar.c1;
        tna tnaVar = eoaVar.w1[this.d];
        ArrayList arrayList = tnaVar.a;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 7) {
            if (view instanceof xja) {
                xja xjaVar = (xja) view;
                a87 a87Var = (a87) arrayList.get(i - tnaVar.m);
                xjaVar.c(a87Var, i != arrayList.size() - 1);
                if (eoaVar.F1) {
                    xjaVar.b(sparseArrayArr[(a87.B0(a87Var.k) > j ? 1 : (a87.B0(a87Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a87Var.e1()) >= 0, !eoaVar.e1);
                    return;
                } else {
                    xjaVar.b(false, !eoaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof tja)) {
            tja tjaVar = (tja) view;
            a87 a87Var2 = (a87) arrayList.get(i - tnaVar.m);
            tjaVar.f(a87Var2, i != arrayList.size() - 1);
            if (eoaVar.F1) {
                tjaVar.e(sparseArrayArr[(a87.B0(a87Var2.k) > j ? 1 : (a87.B0(a87Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a87Var2.e1()) >= 0, !eoaVar.e1);
            } else {
                tjaVar.e(false, !eoaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View ui4Var;
        eoa eoaVar = this.f;
        sm4 sm4Var = eoaVar.E;
        ArrayList arrayList = eoaVar.J0;
        ysb ysbVar = eoaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                sm4 sm4Var2 = new sm4(context, ysbVar);
                if (b2 == 2) {
                    sm4Var2.setViewType(4);
                } else {
                    sm4Var2.setViewType(3);
                }
                sm4Var2.x = false;
                sm4Var2.setIsSingleCell(true);
                sm4Var2.setGlobalGradientView(sm4Var);
                view = sm4Var2;
            } else {
                if (i == 9) {
                    bi G = eoa.G(b2, eoaVar.m1, ysbVar, context);
                    G.setLayoutParams(new kc9(-1, -1));
                    return new db9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    ui4Var = new ui4(this, context, ysbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    ui4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        ui4Var = view2;
                    }
                }
                tja tjaVar = (tja) ui4Var;
                tjaVar.setGlobalGradientView(sm4Var);
                view = ui4Var;
                if (b2 == 4) {
                    eoaVar.K0.add(tjaVar);
                    view = ui4Var;
                }
            }
        } else {
            xja xjaVar = new xja(0, ysbVar, context);
            xjaVar.setGlobalGradientView(sm4Var);
            view = xjaVar;
        }
        return sw6.h(view, view, -1, -2);
    }
}
