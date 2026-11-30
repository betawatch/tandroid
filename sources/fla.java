// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fla extends t89 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ sla f;

    /* JADX WARN: Multi-variable type inference failed */
    public fla(sla slaVar, Context context, int i) {
        this.f = slaVar;
        this.c = context;
        this.d = i;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override // t89
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((ska) arrayList.get(i2)).b) {
                return ((ska) arrayList.get(i2)).a;
            }
        }
        return ((ska) b00.g(1, arrayList)).a;
    }

    @Override // t89
    public final void G(l99 l99Var, float f, int[] iArr) {
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (l99Var.getMeasuredHeight() - l99Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // t89
    public final void J(l99 l99Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < l99Var.getChildCount() && (i = sla.Q(l99Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, l99Var, true);
            }
        }
    }

    @Override // t89
    public final void K() {
        this.e = true;
        nka P = this.f.P(this.d);
        if (P != null) {
            sla.m1(P, null, false);
        }
    }

    @Override // r99
    public final int b() {
        hla[] hlaVarArr = this.f.w1;
        byte b = this.d;
        hla hlaVar = hlaVarArr[b];
        if (hlaVar.o) {
            return hlaVar.e();
        }
        if (hlaVar.a.size() == 0 && !hlaVarArr[b].g) {
            return 1;
        }
        if (hlaVarArr[b].a.size() == 0) {
            hla hlaVar2 = hlaVarArr[b];
            boolean[] zArr = hlaVar2.i;
            if ((!zArr[0] || !zArr[1]) && hlaVar2.l) {
                return 0;
            }
        }
        if (hlaVarArr[b].e() != 0) {
            return Math.max(hlaVarArr[b].e(), hlaVarArr[b].c().size() + hlaVarArr[b].d());
        }
        int size = hlaVarArr[b].c().size() + hlaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        hla hlaVar3 = hlaVarArr[b];
        boolean[] zArr2 = hlaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = hlaVar3.r;
        if ((z ? hlaVar3.u : hlaVar3.n) != 0) {
            return (z ? hlaVar3.u : hlaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // r99
    public final int d(int i) {
        hla[] hlaVarArr = this.f.w1;
        byte b = this.d;
        if (hlaVarArr[b].c.size() == 0 && !hlaVarArr[b].g) {
            return 9;
        }
        hla hlaVar = hlaVarArr[b];
        int i2 = hlaVar.m;
        if (i < i2 || i >= hlaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // r99
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        sla slaVar = this.f;
        long j = slaVar.m1;
        SparseArray[] sparseArrayArr = slaVar.c1;
        hla hlaVar = slaVar.w1[this.d];
        ArrayList arrayList = hlaVar.a;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 7) {
            if (view instanceof mha) {
                mha mhaVar = (mha) view;
                y57 y57Var = (y57) arrayList.get(i - hlaVar.m);
                mhaVar.c(y57Var, i != arrayList.size() - 1);
                if (slaVar.F1) {
                    mhaVar.b(sparseArrayArr[(y57.B0(y57Var.k) > j ? 1 : (y57.B0(y57Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(y57Var.e1()) >= 0, !slaVar.e1);
                    return;
                } else {
                    mhaVar.b(false, !slaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof iha)) {
            iha ihaVar = (iha) view;
            y57 y57Var2 = (y57) arrayList.get(i - hlaVar.m);
            ihaVar.f(y57Var2, i != arrayList.size() - 1);
            if (slaVar.F1) {
                ihaVar.e(sparseArrayArr[(y57.B0(y57Var2.k) > j ? 1 : (y57.B0(y57Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(y57Var2.e1()) >= 0, !slaVar.e1);
            } else {
                ihaVar.e(false, !slaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View ph4Var;
        sla slaVar = this.f;
        pl4 pl4Var = slaVar.E;
        ArrayList arrayList = slaVar.J0;
        kqb kqbVar = slaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                pl4 pl4Var2 = new pl4(context, kqbVar);
                if (b2 == 2) {
                    pl4Var2.setViewType(4);
                } else {
                    pl4Var2.setViewType(3);
                }
                pl4Var2.x = false;
                pl4Var2.setIsSingleCell(true);
                pl4Var2.setGlobalGradientView(pl4Var);
                view = pl4Var2;
            } else {
                if (i == 9) {
                    bi G = sla.G(b2, slaVar.m1, kqbVar, context);
                    G.setLayoutParams(new z99(-1, -1));
                    return new v89(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    ph4Var = new ph4(this, context, kqbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    ph4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        ph4Var = view2;
                    }
                }
                iha ihaVar = (iha) ph4Var;
                ihaVar.setGlobalGradientView(pl4Var);
                view = ph4Var;
                if (b2 == 4) {
                    slaVar.K0.add(ihaVar);
                    view = ph4Var;
                }
            }
        } else {
            mha mhaVar = new mha(0, kqbVar, context);
            mhaVar.setGlobalGradientView(pl4Var);
            view = mhaVar;
        }
        return uv6.h(view, view, -1, -2);
    }
}
