// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class sna extends ob9 {
    public final Context r;
    public final /* synthetic */ eoa s;

    public sna(eoa eoaVar, Context context) {
        this.s = eoaVar;
        this.r = context;
    }

    @Override // bb9
    public final String F(int i) {
        return null;
    }

    @Override // bb9
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ob9
    public final int M(int i) {
        tna[] tnaVarArr = this.s.w1;
        if ((tnaVarArr[3].c.size() == 0 && !tnaVarArr[3].g) || i >= tnaVarArr[3].c.size()) {
            return 1;
        }
        tna tnaVar = tnaVarArr[3];
        return ((ArrayList) tnaVar.d.get(tnaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // ob9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // ob9
    public final int P(int i, int i2) {
        tna[] tnaVarArr = this.s.w1;
        if (tnaVarArr[3].c.size() == 0 && !tnaVarArr[3].g) {
            return 5;
        }
        if (i < tnaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // ob9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        tna[] tnaVarArr = this.s.w1;
        int i = 1;
        if (tnaVarArr[3].c.size() == 0 && !tnaVarArr[3].g) {
            return 1;
        }
        int size = tnaVarArr[3].c.size();
        if (!tnaVarArr[3].c.isEmpty()) {
            boolean[] zArr = tnaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // ob9
    public final View T(int i, View view) {
        eoa eoaVar = this.s;
        tna[] tnaVarArr = eoaVar.w1;
        if (view == null) {
            view = new n85(28, eoaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < tnaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((n85) view).setText(ve6.e0(((a87) ((ArrayList) tnaVarArr[3].d.get((String) tnaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // ob9
    public final boolean V(int i, int i2, yc9 yc9Var) {
        tna[] tnaVarArr = this.s.w1;
        if (tnaVarArr[3].c.size() != 0 || tnaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // ob9
    public final void W(int i, int i2, yc9 yc9Var) {
        eoa eoaVar = this.s;
        tna[] tnaVarArr = eoaVar.w1;
        int i3 = yc9Var.f;
        View view = yc9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) tnaVarArr[3].d.get((String) tnaVarArr[3].c.get(i));
        int i4 = yc9Var.f;
        if (i4 == 3) {
            a87 a87Var = (a87) arrayList.get(0);
            if (view instanceof n85) {
                ((n85) view).setText(ve6.e0(a87Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof aka) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            aka akaVar = (aka) view;
            a87 a87Var2 = (a87) arrayList.get(i2);
            akaVar.E = i2 != arrayList.size() - 1 || (i == tnaVarArr[3].c.size() - 1 && tnaVarArr[3].g);
            akaVar.e();
            akaVar.c0 = a87Var2;
            akaVar.requestLayout();
            if (eoaVar.F1) {
                akaVar.f(eoaVar.c1[(a87.B0(a87Var2.k) > eoaVar.m1 ? 1 : (a87.B0(a87Var2.k) == eoaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a87Var2.e1()) >= 0, !eoaVar.e1);
            } else {
                akaVar.f(false, !eoaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        n85 n85Var;
        eoa eoaVar = this.s;
        ysb ysbVar = eoaVar.I1;
        Context context = this.r;
        if (i == 3) {
            n85Var = new n85(28, ysbVar, context);
        } else if (i == 4) {
            aka akaVar = new aka(0, ysbVar, context);
            akaVar.setDelegate(eoaVar.W1);
            n85Var = akaVar;
        } else {
            if (i == 5) {
                bi G = eoa.G(3, eoaVar.m1, ysbVar, context);
                G.setLayoutParams(new kc9(-1, -1));
                return new db9(G);
            }
            sm4 sm4Var = new sm4(context, ysbVar);
            sm4Var.setIsSingleCell(true);
            sm4Var.x = false;
            sm4Var.setViewType(5);
            n85Var = sm4Var;
        }
        return sw6.h(n85Var, n85Var, -1, -2);
    }
}
