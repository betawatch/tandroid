// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gla extends g99 {
    public final Context r;
    public final /* synthetic */ sla s;

    public gla(sla slaVar, Context context) {
        this.s = slaVar;
        this.r = context;
    }

    @Override // t89
    public final String F(int i) {
        return null;
    }

    @Override // t89
    public final void G(l99 l99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // g99
    public final int M(int i) {
        hla[] hlaVarArr = this.s.w1;
        if ((hlaVarArr[3].c.size() == 0 && !hlaVarArr[3].g) || i >= hlaVarArr[3].c.size()) {
            return 1;
        }
        hla hlaVar = hlaVarArr[3];
        return ((ArrayList) hlaVar.d.get(hlaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // g99
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // g99
    public final int P(int i, int i2) {
        hla[] hlaVarArr = this.s.w1;
        if (hlaVarArr[3].c.size() == 0 && !hlaVarArr[3].g) {
            return 5;
        }
        if (i < hlaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // g99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        hla[] hlaVarArr = this.s.w1;
        int i = 1;
        if (hlaVarArr[3].c.size() == 0 && !hlaVarArr[3].g) {
            return 1;
        }
        int size = hlaVarArr[3].c.size();
        if (!hlaVarArr[3].c.isEmpty()) {
            boolean[] zArr = hlaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // g99
    public final View T(int i, View view) {
        sla slaVar = this.s;
        hla[] hlaVarArr = slaVar.w1;
        if (view == null) {
            view = new m65(28, slaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < hlaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((m65) view).setText(sc6.e0(((y57) ((ArrayList) hlaVarArr[3].d.get((String) hlaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // g99
    public final boolean V(int i, int i2, na9 na9Var) {
        hla[] hlaVarArr = this.s.w1;
        if (hlaVarArr[3].c.size() != 0 || hlaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // g99
    public final void W(int i, int i2, na9 na9Var) {
        sla slaVar = this.s;
        hla[] hlaVarArr = slaVar.w1;
        int i3 = na9Var.f;
        View view = na9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) hlaVarArr[3].d.get((String) hlaVarArr[3].c.get(i));
        int i4 = na9Var.f;
        if (i4 == 3) {
            y57 y57Var = (y57) arrayList.get(0);
            if (view instanceof m65) {
                ((m65) view).setText(sc6.e0(y57Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof pha) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            pha phaVar = (pha) view;
            y57 y57Var2 = (y57) arrayList.get(i2);
            phaVar.E = i2 != arrayList.size() - 1 || (i == hlaVarArr[3].c.size() - 1 && hlaVarArr[3].g);
            phaVar.e();
            phaVar.c0 = y57Var2;
            phaVar.requestLayout();
            if (slaVar.F1) {
                phaVar.f(slaVar.c1[(y57.B0(y57Var2.k) > slaVar.m1 ? 1 : (y57.B0(y57Var2.k) == slaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(y57Var2.e1()) >= 0, !slaVar.e1);
            } else {
                phaVar.f(false, !slaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        m65 m65Var;
        sla slaVar = this.s;
        kqb kqbVar = slaVar.I1;
        Context context = this.r;
        if (i == 3) {
            m65Var = new m65(28, kqbVar, context);
        } else if (i == 4) {
            pha phaVar = new pha(0, kqbVar, context);
            phaVar.setDelegate(slaVar.W1);
            m65Var = phaVar;
        } else {
            if (i == 5) {
                bi G = sla.G(3, slaVar.m1, kqbVar, context);
                G.setLayoutParams(new z99(-1, -1));
                return new v89(G);
            }
            pl4 pl4Var = new pl4(context, kqbVar);
            pl4Var.setIsSingleCell(true);
            pl4Var.x = false;
            pl4Var.setViewType(5);
            m65Var = pl4Var;
        }
        return uv6.h(m65Var, m65Var, -1, -2);
    }
}
