// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ila extends za9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ tla f;

    /* JADX WARN: Multi-variable type inference failed */
    public ila(tla tlaVar, Context context, int i) {
        this.f = tlaVar;
        this.c = context;
        this.d = i;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override // za9
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((ala) arrayList.get(i2)).b) {
                return ((ala) arrayList.get(i2)).a;
            }
        }
        return ((ala) c50.g(1, arrayList)).a;
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        int measuredHeight = rb9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // za9
    public final void J(rb9 rb9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < rb9Var.getChildCount() && (i = tla.S(rb9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, rb9Var, true);
            }
        }
    }

    @Override // za9
    public final void K() {
        this.e = true;
        wka R = this.f.R(this.d);
        if (R != null) {
            tla.t1(R, null, false);
        }
    }

    @Override // vb9
    public final int b() {
        kla[] klaVarArr = this.f.i1;
        byte b = this.d;
        kla klaVar = klaVarArr[b];
        if (klaVar.o) {
            return klaVar.c();
        }
        if (klaVar.a.size() == 0 && !klaVarArr[b].g) {
            return 1;
        }
        if (klaVarArr[b].a.size() == 0) {
            kla klaVar2 = klaVarArr[b];
            boolean[] zArr = klaVar2.i;
            if ((!zArr[0] || !zArr[1]) && klaVar2.l) {
                return 0;
            }
        }
        if (klaVarArr[b].c() != 0) {
            int c = klaVarArr[b].c();
            kla klaVar3 = klaVarArr[b];
            return Math.max(c, klaVar3.a.size() + klaVar3.m);
        }
        kla klaVar4 = klaVarArr[b];
        int size = klaVar4.a.size() + klaVar4.m;
        if (size == 0) {
            return size;
        }
        kla klaVar5 = klaVarArr[b];
        boolean[] zArr2 = klaVar5.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        int i = klaVar5.n;
        return i != 0 ? size + i : size + 1;
    }

    @Override // vb9
    public final int d(int i) {
        kla[] klaVarArr = this.f.i1;
        byte b = this.d;
        if (klaVarArr[b].c.size() == 0 && !klaVarArr[b].g) {
            return 9;
        }
        kla klaVar = klaVarArr[b];
        int i2 = klaVar.m;
        if (i < i2 || i >= klaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // vb9
    public final int e() {
        return this.f.i1[this.d].c();
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        tla tlaVar = this.f;
        long j = tlaVar.c1;
        SparseArray[] sparseArrayArr = tlaVar.S0;
        kla klaVar = tlaVar.i1[this.d];
        ArrayList arrayList = klaVar.a;
        int i2 = rc9Var.f;
        View view = rc9Var.a;
        if (i2 == 7) {
            if (view instanceof qia) {
                qia qiaVar = (qia) view;
                z77 z77Var = (z77) arrayList.get(i - klaVar.m);
                qiaVar.c(z77Var, i != arrayList.size() - 1);
                if (tlaVar.r1) {
                    qiaVar.b(sparseArrayArr[(z77.E0(z77Var.k) > j ? 1 : (z77.E0(z77Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var.j1()) >= 0, !tlaVar.U0);
                    return;
                } else {
                    qiaVar.b(false, !tlaVar.U0);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof mia)) {
            mia miaVar = (mia) view;
            z77 z77Var2 = (z77) arrayList.get(i - klaVar.m);
            miaVar.f(z77Var2, i != arrayList.size() - 1);
            if (tlaVar.r1) {
                miaVar.e(sparseArrayArr[(z77.E0(z77Var2.k) > j ? 1 : (z77.E0(z77Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var2.j1()) >= 0, !tlaVar.U0);
            } else {
                miaVar.e(false, !tlaVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View view;
        View cj4Var;
        tla tlaVar = this.f;
        zm4 zm4Var = tlaVar.b;
        ArrayList arrayList = tlaVar.x0;
        wue wueVar = tlaVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = 3;
            byte b2 = this.d;
            if (i == 8) {
                zm4 zm4Var2 = new zm4(context, wueVar);
                if (b2 == 2) {
                    zm4Var2.setViewType(4);
                } else {
                    zm4Var2.setViewType(3);
                }
                zm4Var2.x = false;
                zm4Var2.setIsSingleCell(true);
                zm4Var2.setGlobalGradientView(zm4Var);
                view = zm4Var2;
            } else {
                if (i == 9) {
                    pj G = tla.G(b2, tlaVar.c1, wueVar, context);
                    G.setLayoutParams(new dc9(-1, -1));
                    return new bb9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    cj4Var = new cj4(this, context, wueVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    cj4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        cj4Var = view2;
                    }
                }
                mia miaVar = (mia) cj4Var;
                miaVar.setGlobalGradientView(zm4Var);
                view = cj4Var;
                if (b2 == 4) {
                    tlaVar.y0.add(miaVar);
                    view = cj4Var;
                }
            }
        } else {
            qia qiaVar = new qia(0, wueVar, context);
            qiaVar.setGlobalGradientView(zm4Var);
            view = qiaVar;
        }
        return zo6.j(view, view, -1, -2);
    }
}
