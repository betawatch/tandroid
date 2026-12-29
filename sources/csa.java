// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class csa extends xg9 {
    public final Context r;
    public final /* synthetic */ nsa s;

    public csa(nsa nsaVar, Context context) {
        this.s = nsaVar;
        this.r = context;
    }

    @Override // kg9
    public final String F(int i) {
        return null;
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xg9
    public final int M(int i) {
        dsa[] dsaVarArr = this.s.i1;
        if ((dsaVarArr[3].c.size() == 0 && !dsaVarArr[3].g) || i >= dsaVarArr[3].c.size()) {
            return 1;
        }
        dsa dsaVar = dsaVarArr[3];
        return ((ArrayList) dsaVar.d.get(dsaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // xg9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // xg9
    public final int P(int i, int i2) {
        dsa[] dsaVarArr = this.s.i1;
        if (dsaVarArr[3].c.size() == 0 && !dsaVarArr[3].g) {
            return 5;
        }
        if (i < dsaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // xg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        dsa[] dsaVarArr = this.s.i1;
        int i = 1;
        if (dsaVarArr[3].c.size() == 0 && !dsaVarArr[3].g) {
            return 1;
        }
        int size = dsaVarArr[3].c.size();
        if (!dsaVarArr[3].c.isEmpty()) {
            boolean[] zArr = dsaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // xg9
    public final View T(int i, View view) {
        nsa nsaVar = this.s;
        dsa[] dsaVarArr = nsaVar.i1;
        if (view == null) {
            view = new kd5(28, nsaVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < dsaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((kd5) view).setText(fj6.e0(((dc7) ((ArrayList) dsaVarArr[3].d.get((String) dsaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // xg9
    public final boolean V(int i, int i2, ci9 ci9Var) {
        dsa[] dsaVarArr = this.s.i1;
        if (dsaVarArr[3].c.size() != 0 || dsaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // xg9
    public final void W(int i, int i2, ci9 ci9Var) {
        nsa nsaVar = this.s;
        dsa[] dsaVarArr = nsaVar.i1;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) dsaVarArr[3].d.get((String) dsaVarArr[3].c.get(i));
        int i4 = ci9Var.f;
        if (i4 == 3) {
            dc7 dc7Var = (dc7) arrayList.get(0);
            if (view instanceof kd5) {
                ((kd5) view).setText(fj6.e0(dc7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof fpa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            fpa fpaVar = (fpa) view;
            dc7 dc7Var2 = (dc7) arrayList.get(i2);
            fpaVar.H = i2 != arrayList.size() - 1 || (i == dsaVarArr[3].c.size() - 1 && dsaVarArr[3].g);
            fpaVar.e();
            fpaVar.f0 = dc7Var2;
            fpaVar.requestLayout();
            if (nsaVar.r1) {
                fpaVar.f(nsaVar.S0[(dc7.E0(dc7Var2.k) > nsaVar.c1 ? 1 : (dc7.E0(dc7Var2.k) == nsaVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(dc7Var2.j1()) >= 0, !nsaVar.U0);
            } else {
                fpaVar.f(false, !nsaVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        kd5 kd5Var;
        nsa nsaVar = this.s;
        ule uleVar = nsaVar.u1;
        Context context = this.r;
        if (i == 3) {
            kd5Var = new kd5(28, uleVar, context);
        } else if (i == 4) {
            fpa fpaVar = new fpa(0, uleVar, context);
            fpaVar.setDelegate(nsaVar.J1);
            kd5Var = fpaVar;
        } else {
            if (i == 5) {
                nj G = nsa.G(3, nsaVar.c1, uleVar, context);
                G.setLayoutParams(new oh9(-1, -1));
                return new mg9(G);
            }
            lp4 lp4Var = new lp4(context, uleVar);
            lp4Var.setIsSingleCell(true);
            lp4Var.x = false;
            lp4Var.setViewType(5);
            kd5Var = lp4Var;
        }
        return zt6.i(kd5Var, kd5Var, -1, -2);
    }
}
