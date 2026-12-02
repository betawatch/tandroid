// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tna extends pb9 {
    public final Context r;
    public final /* synthetic */ foa s;

    public tna(foa foaVar, Context context) {
        this.s = foaVar;
        this.r = context;
    }

    @Override // cb9
    public final String F(int i) {
        return null;
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // pb9
    public final int M(int i) {
        una[] unaVarArr = this.s.w1;
        if ((unaVarArr[3].c.size() == 0 && !unaVarArr[3].g) || i >= unaVarArr[3].c.size()) {
            return 1;
        }
        una unaVar = unaVarArr[3];
        return ((ArrayList) unaVar.d.get(unaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // pb9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // pb9
    public final int P(int i, int i2) {
        una[] unaVarArr = this.s.w1;
        if (unaVarArr[3].c.size() == 0 && !unaVarArr[3].g) {
            return 5;
        }
        if (i < unaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // pb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        una[] unaVarArr = this.s.w1;
        int i = 1;
        if (unaVarArr[3].c.size() == 0 && !unaVarArr[3].g) {
            return 1;
        }
        int size = unaVarArr[3].c.size();
        if (!unaVarArr[3].c.isEmpty()) {
            boolean[] zArr = unaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // pb9
    public final View T(int i, View view) {
        foa foaVar = this.s;
        una[] unaVarArr = foaVar.w1;
        if (view == null) {
            view = new m85(28, foaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < unaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((m85) view).setText(ue6.e0(((z77) ((ArrayList) unaVarArr[3].d.get((String) unaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // pb9
    public final boolean V(int i, int i2, zc9 zc9Var) {
        una[] unaVarArr = this.s.w1;
        if (unaVarArr[3].c.size() != 0 || unaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // pb9
    public final void W(int i, int i2, zc9 zc9Var) {
        foa foaVar = this.s;
        una[] unaVarArr = foaVar.w1;
        int i3 = zc9Var.f;
        View view = zc9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) unaVarArr[3].d.get((String) unaVarArr[3].c.get(i));
        int i4 = zc9Var.f;
        if (i4 == 3) {
            z77 z77Var = (z77) arrayList.get(0);
            if (view instanceof m85) {
                ((m85) view).setText(ue6.e0(z77Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof bka) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            bka bkaVar = (bka) view;
            z77 z77Var2 = (z77) arrayList.get(i2);
            bkaVar.E = i2 != arrayList.size() - 1 || (i == unaVarArr[3].c.size() - 1 && unaVarArr[3].g);
            bkaVar.e();
            bkaVar.c0 = z77Var2;
            bkaVar.requestLayout();
            if (foaVar.F1) {
                bkaVar.f(foaVar.c1[(z77.B0(z77Var2.k) > foaVar.m1 ? 1 : (z77.B0(z77Var2.k) == foaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(z77Var2.e1()) >= 0, !foaVar.e1);
            } else {
                bkaVar.f(false, !foaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        m85 m85Var;
        foa foaVar = this.s;
        atb atbVar = foaVar.I1;
        Context context = this.r;
        if (i == 3) {
            m85Var = new m85(28, atbVar, context);
        } else if (i == 4) {
            bka bkaVar = new bka(0, atbVar, context);
            bkaVar.setDelegate(foaVar.W1);
            m85Var = bkaVar;
        } else {
            if (i == 5) {
                bi G = foa.G(3, foaVar.m1, atbVar, context);
                G.setLayoutParams(new lc9(-1, -1));
                return new eb9(G);
            }
            rm4 rm4Var = new rm4(context, atbVar);
            rm4Var.setIsSingleCell(true);
            rm4Var.x = false;
            rm4Var.setViewType(5);
            m85Var = rm4Var;
        }
        return rw6.h(m85Var, m85Var, -1, -2);
    }
}
