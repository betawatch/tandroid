// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class o1b extends po9 {
    public final Context r;
    public final /* synthetic */ a2b s;

    public o1b(a2b a2bVar, Context context) {
        this.s = a2bVar;
        this.r = context;
    }

    @Override // co9
    public final String F(int i) {
        return null;
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // po9
    public final int M(int i) {
        p1b[] p1bVarArr = this.s.i1;
        if ((p1bVarArr[3].c.size() == 0 && !p1bVarArr[3].g) || i >= p1bVarArr[3].c.size()) {
            return 1;
        }
        p1b p1bVar = p1bVarArr[3];
        return ((ArrayList) p1bVar.d.get(p1bVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // po9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // po9
    public final int P(int i, int i2) {
        p1b[] p1bVarArr = this.s.i1;
        if (p1bVarArr[3].c.size() == 0 && !p1bVarArr[3].g) {
            return 5;
        }
        if (i < p1bVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // po9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        p1b[] p1bVarArr = this.s.i1;
        int i = 1;
        if (p1bVarArr[3].c.size() == 0 && !p1bVarArr[3].g) {
            return 1;
        }
        int size = p1bVarArr[3].c.size();
        if (!p1bVarArr[3].c.isEmpty()) {
            boolean[] zArr = p1bVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // po9
    public final View T(int i, View view) {
        a2b a2bVar = this.s;
        p1b[] p1bVarArr = a2bVar.i1;
        if (view == null) {
            view = new vh5(28, a2bVar.u1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < p1bVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((vh5) view).setText(xo6.e0(((fi7) ((ArrayList) p1bVarArr[3].d.get((String) p1bVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // po9
    public final boolean V(int i, int i2, vp9 vp9Var) {
        p1b[] p1bVarArr = this.s.i1;
        if (p1bVarArr[3].c.size() != 0 || p1bVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // po9
    public final void W(int i, int i2, vp9 vp9Var) {
        a2b a2bVar = this.s;
        p1b[] p1bVarArr = a2bVar.i1;
        int i3 = vp9Var.f;
        View view = vp9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) p1bVarArr[3].d.get((String) p1bVarArr[3].c.get(i));
        int i4 = vp9Var.f;
        if (i4 == 3) {
            fi7 fi7Var = (fi7) arrayList.get(0);
            if (view instanceof vh5) {
                ((vh5) view).setText(xo6.e0(fi7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof dya) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            dya dyaVar = (dya) view;
            fi7 fi7Var2 = (fi7) arrayList.get(i2);
            dyaVar.H = i2 != arrayList.size() - 1 || (i == p1bVarArr[3].c.size() - 1 && p1bVarArr[3].g);
            dyaVar.e();
            dyaVar.f0 = fi7Var2;
            dyaVar.requestLayout();
            if (a2bVar.r1) {
                dyaVar.f(a2bVar.S0[(fi7.E0(fi7Var2.k) > a2bVar.c1 ? 1 : (fi7.E0(fi7Var2.k) == a2bVar.c1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(fi7Var2.i1()) >= 0, !a2bVar.U0);
            } else {
                dyaVar.f(false, !a2bVar.U0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        vh5 vh5Var;
        a2b a2bVar = this.s;
        h8c h8cVar = a2bVar.u1;
        Context context = this.r;
        if (i == 3) {
            vh5Var = new vh5(28, h8cVar, context);
        } else if (i == 4) {
            dya dyaVar = new dya(0, h8cVar, context);
            dyaVar.setDelegate(a2bVar.J1);
            vh5Var = dyaVar;
        } else {
            if (i == 5) {
                xj G = a2b.G(3, a2bVar.c1, h8cVar, context);
                G.setLayoutParams(new hp9(-1, -1));
                return new eo9(G);
            }
            pt4 pt4Var = new pt4(context, h8cVar);
            pt4Var.setIsSingleCell(true);
            pt4Var.x = false;
            pt4Var.setViewType(5);
            vh5Var = pt4Var;
        }
        return yz6.g(vh5Var, vh5Var, -1, -2);
    }
}
