// default package

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class iqa extends se9 {
    public final Context c;
    public final byte d;
    public boolean e;
    public final /* synthetic */ uqa f;

    /* JADX WARN: Multi-variable type inference failed */
    public iqa(uqa uqaVar, Context context, int i) {
        this.f = uqaVar;
        this.c = context;
        this.d = i;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        return true;
    }

    @Override // se9
    public final String F(int i) {
        ArrayList arrayList = this.f.i1[this.d].e;
        if (arrayList.isEmpty()) {
            return "";
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (i <= ((wpa) arrayList.get(i2)).b) {
                return ((wpa) arrayList.get(i2)).a;
            }
        }
        return ((wpa) h50.g(1, arrayList)).a;
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        int measuredHeight = kf9Var.getChildAt(0).getMeasuredHeight();
        float e = f * ((e() * measuredHeight) - (kf9Var.getMeasuredHeight() - kf9Var.getPaddingTop()));
        iArr[0] = (int) (e / measuredHeight);
        iArr[1] = ((int) e) % measuredHeight;
    }

    @Override // se9
    public final void J(kf9 kf9Var) {
        if (this.e) {
            this.e = false;
            int i = 0;
            for (int i2 = 0; i2 < kf9Var.getChildCount() && (i = uqa.S(kf9Var.getChildAt(i2))) == 0; i2++) {
            }
            if (i == 0) {
                this.f.N(this.d, kf9Var, true);
            }
        }
    }

    @Override // se9
    public final void K() {
        this.e = true;
        spa R = this.f.R(this.d);
        if (R != null) {
            uqa.t1(R, null, false);
        }
    }

    @Override // of9
    public final int b() {
        kqa[] kqaVarArr = this.f.i1;
        byte b = this.d;
        kqa kqaVar = kqaVarArr[b];
        if (kqaVar.o) {
            return kqaVar.c();
        }
        if (kqaVar.a.size() == 0 && !kqaVarArr[b].g) {
            return 1;
        }
        if (kqaVarArr[b].a.size() == 0) {
            kqa kqaVar2 = kqaVarArr[b];
            boolean[] zArr = kqaVar2.i;
            if ((!zArr[0] || !zArr[1]) && kqaVar2.l) {
                return 0;
            }
        }
        if (kqaVarArr[b].c() != 0) {
            int c = kqaVarArr[b].c();
            kqa kqaVar3 = kqaVarArr[b];
            return Math.max(c, kqaVar3.a.size() + kqaVar3.m);
        }
        kqa kqaVar4 = kqaVarArr[b];
        int size = kqaVar4.a.size() + kqaVar4.m;
        if (size == 0) {
            return size;
        }
        kqa kqaVar5 = kqaVarArr[b];
        boolean[] zArr2 = kqaVar5.i;
        if (zArr2[0] && zArr2[1]) {
            return size;
        }
        int i = kqaVar5.n;
        return i != 0 ? size + i : size + 1;
    }

    @Override // of9
    public final int d(int i) {
        kqa[] kqaVarArr = this.f.i1;
        byte b = this.d;
        if (kqaVarArr[b].c.size() == 0 && !kqaVarArr[b].g) {
            return 9;
        }
        kqa kqaVar = kqaVarArr[b];
        int i2 = kqaVar.m;
        if (i < i2 || i >= kqaVar.a.size() + i2) {
            return 8;
        }
        return (b == 2 || b == 4) ? 10 : 7;
    }

    @Override // of9
    public final int e() {
        return this.f.i1[this.d].c();
    }

    @Override // of9
    public final void t(kg9 kg9Var, int i) {
        uqa uqaVar = this.f;
        long j = uqaVar.c1;
        SparseArray[] sparseArrayArr = uqaVar.S0;
        kqa kqaVar = uqaVar.i1[this.d];
        ArrayList arrayList = kqaVar.a;
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 == 7) {
            if (view instanceof hna) {
                hna hnaVar = (hna) view;
                xa7 xa7Var = (xa7) arrayList.get(i - kqaVar.m);
                hnaVar.c(xa7Var, i != arrayList.size() - 1);
                if (uqaVar.r1) {
                    hnaVar.b(sparseArrayArr[(xa7.E0(xa7Var.k) > j ? 1 : (xa7.E0(xa7Var.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var.j1()) >= 0, !uqaVar.U0);
                    return;
                } else {
                    hnaVar.b(false, !uqaVar.U0);
                    return;
                }
            }
            return;
        }
        if (i2 == 10 && (view instanceof dna)) {
            dna dnaVar = (dna) view;
            xa7 xa7Var2 = (xa7) arrayList.get(i - kqaVar.m);
            dnaVar.f(xa7Var2, i != arrayList.size() - 1);
            if (uqaVar.r1) {
                dnaVar.e(sparseArrayArr[(xa7.E0(xa7Var2.k) > j ? 1 : (xa7.E0(xa7Var2.k) == j ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var2.j1()) >= 0, !uqaVar.U0);
            } else {
                dnaVar.e(false, !uqaVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        View pl4Var;
        uqa uqaVar = this.f;
        kp4 kp4Var = uqaVar.b;
        ArrayList arrayList = uqaVar.x0;
        wie wieVar = uqaVar.u1;
        Context context = this.c;
        if (i != 7) {
            byte b = 3;
            byte b2 = this.d;
            if (i == 8) {
                kp4 kp4Var2 = new kp4(context, wieVar);
                if (b2 == 2) {
                    kp4Var2.setViewType(4);
                } else {
                    kp4Var2.setViewType(3);
                }
                kp4Var2.x = false;
                kp4Var2.setIsSingleCell(true);
                kp4Var2.setGlobalGradientView(kp4Var);
                view = kp4Var2;
            } else {
                if (i == 9) {
                    nj G = uqa.G(b2, uqaVar.c1, wieVar, context);
                    G.setLayoutParams(new wf9(-1, -1));
                    return new ue9(G);
                }
                if (b2 != 4 || arrayList.isEmpty()) {
                    pl4Var = new pl4(this, context, wieVar, b);
                } else {
                    View view2 = (View) arrayList.get(0);
                    arrayList.remove(0);
                    ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                    pl4Var = view2;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(view2);
                        pl4Var = view2;
                    }
                }
                dna dnaVar = (dna) pl4Var;
                dnaVar.setGlobalGradientView(kp4Var);
                view = pl4Var;
                if (b2 == 4) {
                    uqaVar.y0.add(dnaVar);
                    view = pl4Var;
                }
            }
        } else {
            hna hnaVar = new hna(0, wieVar, context);
            hnaVar.setGlobalGradientView(kp4Var);
            view = hnaVar;
        }
        return ss6.i(view, view, -1, -2);
    }
}
