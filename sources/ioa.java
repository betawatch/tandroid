// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ioa extends hc9 {
    public final Context r;
    public final /* synthetic */ uoa s;

    public ioa(uoa uoaVar, Context context) {
        this.s = uoaVar;
        this.r = context;
    }

    @Override // ub9
    public final String F(int i) {
        return null;
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // hc9
    public final int M(int i) {
        joa[] joaVarArr = this.s.w1;
        if ((joaVarArr[3].c.size() == 0 && !joaVarArr[3].g) || i >= joaVarArr[3].c.size()) {
            return 1;
        }
        joa joaVar = joaVarArr[3];
        return ((ArrayList) joaVar.d.get(joaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // hc9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // hc9
    public final int P(int i, int i2) {
        joa[] joaVarArr = this.s.w1;
        if (joaVarArr[3].c.size() == 0 && !joaVarArr[3].g) {
            return 5;
        }
        if (i < joaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // hc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        joa[] joaVarArr = this.s.w1;
        int i = 1;
        if (joaVarArr[3].c.size() == 0 && !joaVarArr[3].g) {
            return 1;
        }
        int size = joaVarArr[3].c.size();
        if (!joaVarArr[3].c.isEmpty()) {
            boolean[] zArr = joaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // hc9
    public final View T(int i, View view) {
        uoa uoaVar = this.s;
        joa[] joaVarArr = uoaVar.w1;
        if (view == null) {
            view = new i95(28, uoaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < joaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((i95) view).setText(qf6.e0(((u87) ((ArrayList) joaVarArr[3].d.get((String) joaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // hc9
    public final boolean V(int i, int i2, pd9 pd9Var) {
        joa[] joaVarArr = this.s.w1;
        if (joaVarArr[3].c.size() != 0 || joaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // hc9
    public final void W(int i, int i2, pd9 pd9Var) {
        uoa uoaVar = this.s;
        joa[] joaVarArr = uoaVar.w1;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) joaVarArr[3].d.get((String) joaVarArr[3].c.get(i));
        int i4 = pd9Var.f;
        if (i4 == 3) {
            u87 u87Var = (u87) arrayList.get(0);
            if (view instanceof i95) {
                ((i95) view).setText(qf6.e0(u87Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof rka) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            rka rkaVar = (rka) view;
            u87 u87Var2 = (u87) arrayList.get(i2);
            rkaVar.E = i2 != arrayList.size() - 1 || (i == joaVarArr[3].c.size() - 1 && joaVarArr[3].g);
            rkaVar.e();
            rkaVar.c0 = u87Var2;
            rkaVar.requestLayout();
            if (uoaVar.F1) {
                rkaVar.f(uoaVar.c1[(u87.B0(u87Var2.k) > uoaVar.m1 ? 1 : (u87.B0(u87Var2.k) == uoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(u87Var2.f1()) >= 0, !uoaVar.e1);
            } else {
                rkaVar.f(false, !uoaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        i95 i95Var;
        uoa uoaVar = this.s;
        stb stbVar = uoaVar.I1;
        Context context = this.r;
        if (i == 3) {
            i95Var = new i95(28, stbVar, context);
        } else if (i == 4) {
            rka rkaVar = new rka(0, stbVar, context);
            rkaVar.setDelegate(uoaVar.Y1);
            i95Var = rkaVar;
        } else {
            if (i == 5) {
                ki H = uoa.H(3, uoaVar.m1, stbVar, context);
                H.setLayoutParams(new bd9(-1, -1));
                return new wb9(H);
            }
            mn4 mn4Var = new mn4(context, stbVar);
            mn4Var.setIsSingleCell(true);
            mn4Var.x = false;
            mn4Var.setViewType(5);
            i95Var = mn4Var;
        }
        return x07.h(i95Var, i95Var, -1, -2);
    }
}
