// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class goa extends tb9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ toa f;

    /* JADX WARN: Multi-variable type inference failed */
    public goa(toa toaVar, Context context, int i) {
        this.f = toaVar;
        this.c = context;
        this.d = i;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override // tb9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((sna) arrayList.get(i2)).b) {
                return ((sna) arrayList.get(i2)).a;
            }
        }
        return ((sna) z00.g(1, arrayList)).a;
    }

    @Override // tb9
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        int measuredHeight = lc9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // tb9
    public final void J(lc9 lc9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < lc9Var.getChildCount() && (i = toa.Q(lc9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.L(this.d, lc9Var, true);
            }
        }
    }

    @Override // tb9
    public final void K() {
        this.e = true;
        nna P = this.f.P(this.d);
        if (P != null) {
            toa.m1(P, null, false);
        }
    }

    @Override // rc9
    public final int b() {
        ioa[] ioaVarArr = this.f.w1;
        byte b = this.d;
        ioa ioaVar = ioaVarArr[b];
        if (ioaVar.o) {
            return ioaVar.e();
        }
        if (ioaVar.a.size() == 0 && !ioaVarArr[b].g) {
            return 1;
        }
        if (ioaVarArr[b].a.size() == 0) {
            ioa ioaVar2 = ioaVarArr[b];
            boolean[] zArr = ioaVar2.i;
            if ((!zArr[0] || !zArr[1]) && ioaVar2.l) {
                return 0;
            }
        }
        if (ioaVarArr[b].e() != 0) {
            return Math.max(ioaVarArr[b].e(), ioaVarArr[b].c().size() + ioaVarArr[b].d());
        }
        int size = ioaVarArr[b].c().size() + ioaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        ioa ioaVar3 = ioaVarArr[b];
        boolean[] zArr2 = ioaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = ioaVar3.r;
        if ((z ? ioaVar3.u : ioaVar3.n) != 0) {
            return (z ? ioaVar3.u : ioaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // rc9
    public final int d(int i) {
        ioa[] ioaVarArr = this.f.w1;
        byte b = this.d;
        if (ioaVarArr[b].c.size() == 0 && !ioaVarArr[b].g) {
            return 9;
        }
        ioa ioaVar = ioaVarArr[b];
        int i2 = ioaVar.m;
        if (i < i2 || i >= ioaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // rc9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        toa toaVar = this.f;
        long j = toaVar.m1;
        SparseArray[] sparseArrayArr = toaVar.c1;
        ioa ioaVar = toaVar.w1[this.d];
        ArrayList arrayList = ioaVar.a;
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 == 7) {
            if (view instanceof nka) {
                nka nkaVar = (nka) view;
                s87 s87Var = (s87) arrayList.get(i - ioaVar.m);
                nkaVar.c(s87Var, i != arrayList.size() - 1);
                if (toaVar.F1) {
                    nkaVar.b(sparseArrayArr[(s87.B0(s87Var.k) > j ? 1 : (s87.B0(s87Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s87Var.e1()) >= 0, !toaVar.e1);
                    return;
                } else {
                    nkaVar.b(false, !toaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof jka)) {
            jka jkaVar = (jka) view;
            s87 s87Var2 = (s87) arrayList.get(i - ioaVar.m);
            jkaVar.f(s87Var2, i != arrayList.size() - 1);
            if (toaVar.F1) {
                jkaVar.e(sparseArrayArr[(s87.B0(s87Var2.k) > j ? 1 : (s87.B0(s87Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s87Var2.e1()) >= 0, !toaVar.e1);
            } else {
                jkaVar.e(false, !toaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        View nj4Var;
        toa toaVar = this.f;
        kn4 kn4Var = toaVar.E;
        ArrayList arrayList = toaVar.J0;
        rtb rtbVar = toaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                kn4 kn4Var2 = new kn4(context, rtbVar);
                if (b2 == 2) {
                    kn4Var2.setViewType(4);
                } else {
                    kn4Var2.setViewType(3);
                }
                kn4Var2.x = false;
                kn4Var2.setIsSingleCell(true);
                kn4Var2.setGlobalGradientView(kn4Var);
                view = kn4Var2;
            } else {
                if (i == 9) {
                    ji G = toa.G(b2, toaVar.m1, rtbVar, context);
                    G.setLayoutParams(new ad9(-1, -1));
                    return new vb9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    nj4Var = new nj4(this, context, rtbVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    nj4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        nj4Var = view2;
                    }
                }
                jka jkaVar = (jka) nj4Var;
                jkaVar.setGlobalGradientView(kn4Var);
                view = nj4Var;
                if (b2 == 4) {
                    toaVar.K0.add(jkaVar);
                    view = nj4Var;
                }
            }
        } else {
            nka nkaVar = new nka(0, rtbVar, context);
            nkaVar.setGlobalGradientView(kn4Var);
            view = nkaVar;
        }
        return my6.h(view, view, -1, -2);
    }
}
