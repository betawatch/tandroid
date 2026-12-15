// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gsa extends of9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ tsa f;

    /* JADX WARN: Multi-variable type inference failed */
    public gsa(tsa tsaVar, Context context, int i) {
        this.f = tsaVar;
        this.c = context;
        this.d = i;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override // of9
    public final String F(int i) {
        ArrayList arrayList = this.f.w1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((tra) arrayList.get(i2)).b) {
                return ((tra) arrayList.get(i2)).a;
            }
        }
        return ((tra) o40.h(1, arrayList)).a;
    }

    @Override // of9
    public final void G(gg9 gg9Var, float f, int[] iArr) {
        int measuredHeight = gg9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (gg9Var.getMeasuredHeight() - gg9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // of9
    public final void J(gg9 gg9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < gg9Var.getChildCount() && (i = tsa.S(gg9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, gg9Var, true);
            }
        }
    }

    @Override // of9
    public final void K() {
        this.e = true;
        nra R = this.f.R(this.d);
        if (R != null) {
            tsa.q1(R, null, false);
        }
    }

    @Override // lg9
    public final int b() {
        isa[] isaVarArr = this.f.w1;
        byte b = this.d;
        isa isaVar = isaVarArr[b];
        if (isaVar.o) {
            return isaVar.e();
        }
        if (isaVar.a.size() == 0 && !isaVarArr[b].g) {
            return 1;
        }
        if (isaVarArr[b].a.size() == 0) {
            isa isaVar2 = isaVarArr[b];
            boolean[] zArr = isaVar2.i;
            if ((!zArr[0] || !zArr[1]) && isaVar2.l) {
                return 0;
            }
        }
        if (isaVarArr[b].e() != 0) {
            return Math.max(isaVarArr[b].e(), isaVarArr[b].c().size() + isaVarArr[b].d());
        }
        int size = isaVarArr[b].c().size() + isaVarArr[b].d();
        if (size == 0) {
            return size;
        }
        isa isaVar3 = isaVarArr[b];
        boolean[] zArr2 = isaVar3.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        boolean z = isaVar3.r;
        if ((z ? isaVar3.u : isaVar3.n) != 0) {
            return (z ? isaVar3.u : isaVar3.n) + size;
        }
        return size + 1;
    }

    @Override // lg9
    public final int d(int i) {
        isa[] isaVarArr = this.f.w1;
        byte b = this.d;
        if (isaVarArr[b].c.size() == 0 && !isaVarArr[b].g) {
            return 9;
        }
        isa isaVar = isaVarArr[b];
        int i2 = isaVar.m;
        if (i < i2 || i >= isaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // lg9
    public final int e() {
        return this.f.w1[this.d].e();
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        tsa tsaVar = this.f;
        long j = tsaVar.m1;
        SparseArray[] sparseArrayArr = tsaVar.c1;
        isa isaVar = tsaVar.w1[this.d];
        ArrayList arrayList = isaVar.a;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        if (i2 == 7) {
            if (view instanceof loa) {
                loa loaVar = (loa) view;
                db7 db7Var = (db7) arrayList.get(i - isaVar.m);
                loaVar.c(db7Var, i != arrayList.size() - 1);
                if (tsaVar.F1) {
                    loaVar.b(sparseArrayArr[(db7.B0(db7Var.k) > j ? 1 : (db7.B0(db7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(db7Var.f1()) >= 0, !tsaVar.e1);
                    return;
                } else {
                    loaVar.b(false, !tsaVar.e1);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof hoa)) {
            hoa hoaVar = (hoa) view;
            db7 db7Var2 = (db7) arrayList.get(i - isaVar.m);
            hoaVar.f(db7Var2, i != arrayList.size() - 1);
            if (tsaVar.F1) {
                hoaVar.e(sparseArrayArr[(db7.B0(db7Var2.k) > j ? 1 : (db7.B0(db7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(db7Var2.f1()) >= 0, !tsaVar.e1);
            } else {
                hoaVar.e(false, !tsaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View tk4Var;
        tsa tsaVar = this.f;
        ro4 ro4Var = tsaVar.E;
        ArrayList arrayList = tsaVar.J0;
        cyb cybVar = tsaVar.I1;
        Context context = this.c;
        if (i != 7) {
            byte b = 2;
            byte b2 = this.d;
            if (i == 8) {
                ro4 ro4Var2 = new ro4(context, cybVar);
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
                    wi H = tsa.H(b2, tsaVar.m1, cybVar, context);
                    H.setLayoutParams(new tg9(-1, -1));
                    return new qf9(H);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    tk4Var = new tk4(this, context, cybVar, b);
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
                hoa hoaVar = (hoa) tk4Var;
                hoaVar.setGlobalGradientView(ro4Var);
                view = tk4Var;
                if (b2 == 4) {
                    tsaVar.K0.add(hoaVar);
                    view = tk4Var;
                }
            }
        } else {
            loa loaVar = new loa(0, cybVar, context);
            loaVar.setGlobalGradientView(ro4Var);
            view = loaVar;
        }
        return g37.h(view, view, -1, -2);
    }
}
