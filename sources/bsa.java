// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bsa extends vf9 {
    public final Context r;
    public final /* synthetic */ nsa s;

    public bsa(nsa nsaVar, Context context) {
        this.s = nsaVar;
        this.r = context;
    }

    @Override // if9
    public final String F(int i) {
        return null;
    }

    @Override // if9
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // vf9
    public final int M(int i) {
        csa[] csaVarArr = this.s.w1;
        if ((csaVarArr[3].c.size() == 0 && !csaVarArr[3].g) || i >= csaVarArr[3].c.size()) {
            return 1;
        }
        csa csaVar = csaVarArr[3];
        return ((ArrayList) csaVar.d.get(csaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // vf9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // vf9
    public final int P(int i, int i2) {
        csa[] csaVarArr = this.s.w1;
        if (csaVarArr[3].c.size() == 0 && !csaVarArr[3].g) {
            return 5;
        }
        if (i < csaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // vf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        csa[] csaVarArr = this.s.w1;
        int i = 1;
        if (csaVarArr[3].c.size() == 0 && !csaVarArr[3].g) {
            return 1;
        }
        int size = csaVarArr[3].c.size();
        if (!csaVarArr[3].c.isEmpty()) {
            boolean[] zArr = csaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // vf9
    public final View T(int i, View view) {
        nsa nsaVar = this.s;
        csa[] csaVarArr = nsaVar.w1;
        if (view == null) {
            view = new sb5(28, nsaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < csaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((sb5) view).setText(fi6.e0(((xa7) ((ArrayList) csaVarArr[3].d.get((String) csaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // vf9
    public final boolean V(int i, int i2, bh9 bh9Var) {
        csa[] csaVarArr = this.s.w1;
        if (csaVarArr[3].c.size() != 0 || csaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // vf9
    public final void W(int i, int i2, bh9 bh9Var) {
        nsa nsaVar = this.s;
        csa[] csaVarArr = nsaVar.w1;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) csaVarArr[3].d.get((String) csaVarArr[3].c.get(i));
        int i4 = bh9Var.f;
        if (i4 == 3) {
            xa7 xa7Var = (xa7) arrayList.get(0);
            if (view instanceof sb5) {
                ((sb5) view).setText(fi6.e0(xa7Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof ioa) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            ioa ioaVar = (ioa) view;
            xa7 xa7Var2 = (xa7) arrayList.get(i2);
            ioaVar.E = i2 != arrayList.size() - 1 || (i == csaVarArr[3].c.size() - 1 && csaVarArr[3].g);
            ioaVar.e();
            ioaVar.c0 = xa7Var2;
            ioaVar.requestLayout();
            if (nsaVar.F1) {
                ioaVar.f(nsaVar.c1[(xa7.B0(xa7Var2.k) > nsaVar.m1 ? 1 : (xa7.B0(xa7Var2.k) == nsaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(xa7Var2.f1()) >= 0, !nsaVar.e1);
            } else {
                ioaVar.f(false, !nsaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        sb5 sb5Var;
        nsa nsaVar = this.s;
        rxb rxbVar = nsaVar.I1;
        Context context = this.r;
        if (i == 3) {
            sb5Var = new sb5(28, rxbVar, context);
        } else if (i == 4) {
            ioa ioaVar = new ioa(0, rxbVar, context);
            ioaVar.setDelegate(nsaVar.Y1);
            sb5Var = ioaVar;
        } else {
            if (i == 5) {
                wi H = nsa.H(3, nsaVar.m1, rxbVar, context);
                H.setLayoutParams(new ng9(-1, -1));
                return new kf9(H);
            }
            oo4 oo4Var = new oo4(context, rxbVar);
            oo4Var.setIsSingleCell(true);
            oo4Var.x = false;
            oo4Var.setViewType(5);
            sb5Var = oo4Var;
        }
        return a37.h(sb5Var, sb5Var, -1, -2);
    }
}
