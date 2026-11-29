// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class nla extends p99 {
    public final Context r;
    public final /* synthetic */ zla s;

    public nla(zla zlaVar, Context context) {
        this.s = zlaVar;
        this.r = context;
    }

    @Override // c99
    public final String F(int i) {
        return null;
    }

    @Override // c99
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // p99
    public final int M(int i) {
        ola[] olaVarArr = this.s.w1;
        if ((olaVarArr[3].c.size() == 0 && !olaVarArr[3].g) || i >= olaVarArr[3].c.size()) {
            return 1;
        }
        ola olaVar = olaVarArr[3];
        return ((ArrayList) olaVar.d.get(olaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // p99
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // p99
    public final int P(int i, int i2) {
        ola[] olaVarArr = this.s.w1;
        if (olaVarArr[3].c.size() == 0 && !olaVarArr[3].g) {
            return 5;
        }
        if (i < olaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // p99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        ola[] olaVarArr = this.s.w1;
        int i = 1;
        if (olaVarArr[3].c.size() == 0 && !olaVarArr[3].g) {
            return 1;
        }
        int size = olaVarArr[3].c.size();
        if (!olaVarArr[3].c.isEmpty()) {
            boolean[] zArr = olaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // p99
    public final View T(int i, View view) {
        zla zlaVar = this.s;
        ola[] olaVarArr = zlaVar.w1;
        if (view == null) {
            view = new h75(28, zlaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < olaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((h75) view).setText(nd6.e0(((s67) ((ArrayList) olaVarArr[3].d.get((String) olaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // p99
    public final boolean V(int i, int i2, xa9 xa9Var) {
        ola[] olaVarArr = this.s.w1;
        if (olaVarArr[3].c.size() != 0 || olaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // p99
    public final void W(int i, int i2, xa9 xa9Var) {
        zla zlaVar = this.s;
        ola[] olaVarArr = zlaVar.w1;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) olaVarArr[3].d.get((String) olaVarArr[3].c.get(i));
        int i4 = xa9Var.f;
        if (i4 == 3) {
            s67 s67Var = (s67) arrayList.get(0);
            if (view instanceof h75) {
                ((h75) view).setText(nd6.e0(s67Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof wha) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            wha whaVar = (wha) view;
            s67 s67Var2 = (s67) arrayList.get(i2);
            whaVar.E = i2 != arrayList.size() - 1 || (i == olaVarArr[3].c.size() - 1 && olaVarArr[3].g);
            whaVar.e();
            whaVar.c0 = s67Var2;
            whaVar.requestLayout();
            if (zlaVar.F1) {
                whaVar.f(zlaVar.c1[(s67.B0(s67Var2.k) > zlaVar.m1 ? 1 : (s67.B0(s67Var2.k) == zlaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s67Var2.e1()) >= 0, !zlaVar.e1);
            } else {
                whaVar.f(false, !zlaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        h75 h75Var;
        zla zlaVar = this.s;
        wqb wqbVar = zlaVar.I1;
        Context context = this.r;
        if (i == 3) {
            h75Var = new h75(28, wqbVar, context);
        } else if (i == 4) {
            wha whaVar = new wha(0, wqbVar, context);
            whaVar.setDelegate(zlaVar.W1);
            h75Var = whaVar;
        } else {
            if (i == 5) {
                cj G = zla.G(3, zlaVar.m1, wqbVar, context);
                G.setLayoutParams(new ja9(-1, -1));
                return new e99(G);
            }
            xl4 xl4Var = new xl4(context, wqbVar);
            xl4Var.setIsSingleCell(true);
            xl4Var.x = false;
            xl4Var.setViewType(5);
            h75Var = xl4Var;
        }
        return ow6.h(h75Var, h75Var, -1, -2);
    }
}
