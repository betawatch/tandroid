// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mma extends ma9 {
    public final Context r;
    public final /* synthetic */ yma s;

    public mma(yma ymaVar, Context context) {
        this.s = ymaVar;
        this.r = context;
    }

    @Override // z99
    public final String F(int i) {
        return null;
    }

    @Override // z99
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ma9
    public final int M(int i) {
        nma[] nmaVarArr = this.s.w1;
        if ((nmaVarArr[3].c.size() == 0 && !nmaVarArr[3].g) || i >= nmaVarArr[3].c.size()) {
            return 1;
        }
        nma nmaVar = nmaVarArr[3];
        return ((ArrayList) nmaVar.d.get(nmaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // ma9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // ma9
    public final int P(int i, int i2) {
        nma[] nmaVarArr = this.s.w1;
        if (nmaVarArr[3].c.size() == 0 && !nmaVarArr[3].g) {
            return 5;
        }
        if (i < nmaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // ma9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        nma[] nmaVarArr = this.s.w1;
        int i = 1;
        if (nmaVarArr[3].c.size() == 0 && !nmaVarArr[3].g) {
            return 1;
        }
        int size = nmaVarArr[3].c.size();
        if (!nmaVarArr[3].c.isEmpty()) {
            boolean[] zArr = nmaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // ma9
    public final View T(int i, View view) {
        yma ymaVar = this.s;
        nma[] nmaVarArr = ymaVar.w1;
        if (view == null) {
            view = new p75(28, ymaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < nmaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((p75) view).setText(xd6.e0(((a77) ((ArrayList) nmaVarArr[3].d.get((String) nmaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // ma9
    public final boolean V(int i, int i2, ub9 ub9Var) {
        nma[] nmaVarArr = this.s.w1;
        if (nmaVarArr[3].c.size() != 0 || nmaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // ma9
    public final void W(int i, int i2, ub9 ub9Var) {
        yma ymaVar = this.s;
        nma[] nmaVarArr = ymaVar.w1;
        int i3 = ub9Var.f;
        View view = ub9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) nmaVarArr[3].d.get((String) nmaVarArr[3].c.get(i));
        int i4 = ub9Var.f;
        if (i4 == 3) {
            a77 a77Var = (a77) arrayList.get(0);
            if (view instanceof p75) {
                ((p75) view).setText(xd6.e0(a77Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof via) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            via viaVar = (via) view;
            a77 a77Var2 = (a77) arrayList.get(i2);
            viaVar.E = i2 != arrayList.size() - 1 || (i == nmaVarArr[3].c.size() - 1 && nmaVarArr[3].g);
            viaVar.e();
            viaVar.c0 = a77Var2;
            viaVar.requestLayout();
            if (ymaVar.F1) {
                viaVar.f(ymaVar.c1[(a77.B0(a77Var2.k) > ymaVar.m1 ? 1 : (a77.B0(a77Var2.k) == ymaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(a77Var2.e1()) >= 0, !ymaVar.e1);
            } else {
                viaVar.f(false, !ymaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        p75 p75Var;
        yma ymaVar = this.s;
        trb trbVar = ymaVar.I1;
        Context context = this.r;
        if (i == 3) {
            p75Var = new p75(28, trbVar, context);
        } else if (i == 4) {
            via viaVar = new via(0, trbVar, context);
            viaVar.setDelegate(ymaVar.W1);
            p75Var = viaVar;
        } else {
            if (i == 5) {
                ci G = yma.G(3, ymaVar.m1, trbVar, context);
                G.setLayoutParams(new gb9(-1, -1));
                return new ba9(G);
            }
            ul4 ul4Var = new ul4(context, trbVar);
            ul4Var.setIsSingleCell(true);
            ul4Var.x = false;
            ul4Var.setViewType(5);
            p75Var = ul4Var;
        }
        return uv6.h(p75Var, p75Var, -1, -2);
    }
}
