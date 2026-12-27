// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g1b extends jo9 {
    public final Context r;
    public final /* synthetic */ s1b s;

    public g1b(s1b s1bVar, Context context) {
        this.s = s1bVar;
        this.r = context;
    }

    @Override // wn9
    public final String F(int i) {
        return null;
    }

    @Override // wn9
    public final void G(oo9 oo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // jo9
    public final int M(int i) {
        h1b[] h1bVarArr = this.s.i1;
        if ((h1bVarArr[3].c.size() == 0 && !h1bVarArr[3].g) || i >= h1bVarArr[3].c.size()) {
            return 1;
        }
        h1b h1bVar = h1bVarArr[3];
        return ((ArrayList) h1bVar.d.get(h1bVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // jo9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // jo9
    public final int P(int i, int i2) {
        h1b[] h1bVarArr = this.s.i1;
        if (h1bVarArr[3].c.size() == 0 && !h1bVarArr[3].g) {
            return 5;
        }
        if (i < h1bVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // jo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        h1b[] h1bVarArr = this.s.i1;
        int i = 1;
        if (h1bVarArr[3].c.size() == 0 && !h1bVarArr[3].g) {
            return 1;
        }
        int size = h1bVarArr[3].c.size();
        if (!h1bVarArr[3].c.isEmpty()) {
            boolean[] zArr = h1bVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // jo9
    public final View T(int i, View view) {
        s1b s1bVar = this.s;
        h1b[] h1bVarArr = s1bVar.i1;
        if (view == null) {
            view = new mh5(28, s1bVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < h1bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((mh5) view).setText(qo6.e0(((vh7) ((ArrayList) h1bVarArr[3].d.get((String) h1bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // jo9
    public final boolean V(int i, int i2, pp9 pp9Var) {
        h1b[] h1bVarArr = this.s.i1;
        if (h1bVarArr[3].c.size() != 0 || h1bVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // jo9
    public final void W(int i, int i2, pp9 pp9Var) {
        s1b s1bVar = this.s;
        h1b[] h1bVarArr = s1bVar.i1;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) h1bVarArr[3].d.get((String) h1bVarArr[3].c.get(i));
        int i4 = pp9Var.f;
        if (i4 == 3) {
            vh7 vh7Var = (vh7) arrayList.get(0);
            if (view instanceof mh5) {
                ((mh5) view).setText(qo6.e0(vh7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof uxa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            uxa uxaVar = (uxa) view;
            vh7 vh7Var2 = (vh7) arrayList.get(i2);
            uxaVar.H = i2 != arrayList.size() - 1 || (i == h1bVarArr[3].c.size() - 1 && h1bVarArr[3].g);
            uxaVar.e();
            uxaVar.f0 = vh7Var2;
            uxaVar.requestLayout();
            if (s1bVar.r1) {
                uxaVar.f(s1bVar.S0[(vh7.E0(vh7Var2.k) > s1bVar.c1 ? 1 : (vh7.E0(vh7Var2.k) == s1bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(vh7Var2.i1()) >= 0, !s1bVar.U0);
            } else {
                uxaVar.f(false, !s1bVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        mh5 mh5Var;
        s1b s1bVar = this.s;
        krd krdVar = s1bVar.u1;
        Context context = this.r;
        if (i == 3) {
            mh5Var = new mh5(28, krdVar, context);
        } else if (i == 4) {
            uxa uxaVar = new uxa(0, krdVar, context);
            uxaVar.setDelegate(s1bVar.J1);
            mh5Var = uxaVar;
        } else {
            if (i == 5) {
                wj G = s1b.G(3, s1bVar.c1, krdVar, context);
                G.setLayoutParams(new bp9(-1, -1));
                return new yn9(G);
            }
            it4 it4Var = new it4(context, krdVar);
            it4Var.setIsSingleCell(true);
            it4Var.x = false;
            it4Var.setViewType(5);
            mh5Var = it4Var;
        }
        return qz6.h(mh5Var, mh5Var, -1, -2);
    }
}
