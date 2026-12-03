// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hoa extends gc9 {
    public final Context r;
    public final /* synthetic */ toa s;

    public hoa(toa toaVar, Context context) {
        this.s = toaVar;
        this.r = context;
    }

    @Override // tb9
    public final String F(int i) {
        return null;
    }

    @Override // tb9
    public final void G(lc9 lc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // gc9
    public final int M(int i) {
        ioa[] ioaVarArr = this.s.w1;
        if ((ioaVarArr[3].c.size() == 0 && !ioaVarArr[3].g) || i >= ioaVarArr[3].c.size()) {
            return 1;
        }
        ioa ioaVar = ioaVarArr[3];
        return ((ArrayList) ioaVar.d.get(ioaVar.c.get(i))).size() + (i == 0 ? 0 : 1);
    }

    @Override // gc9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // gc9
    public final int P(int i, int i2) {
        ioa[] ioaVarArr = this.s.w1;
        if (ioaVarArr[3].c.size() == 0 && !ioaVarArr[3].g) {
            return 5;
        }
        if (i < ioaVarArr[3].c.size()) {
            return (i == 0 || i2 != 0) ? 4 : 3;
        }
        return 6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if (r5[1] != false) goto L13;
     */
    @Override // gc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int R() {
        ioa[] ioaVarArr = this.s.w1;
        int i = 1;
        if (ioaVarArr[3].c.size() == 0 && !ioaVarArr[3].g) {
            return 1;
        }
        int size = ioaVarArr[3].c.size();
        if (!ioaVarArr[3].c.isEmpty()) {
            boolean[] zArr = ioaVarArr[3].i;
            if (zArr[0]) {
            }
            return size + i;
        }
        i = 0;
        return size + i;
    }

    @Override // gc9
    public final View T(int i, View view) {
        toa toaVar = this.s;
        ioa[] ioaVarArr = toaVar.w1;
        if (view == null) {
            view = new g95(28, toaVar.I1, this.r);
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < ioaVarArr[3].c.size()) {
            view.setAlpha(1.0f);
            ((g95) view).setText(of6.e0(((s87) ((ArrayList) ioaVarArr[3].d.get((String) ioaVarArr[3].c.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // gc9
    public final boolean V(int i, int i2, od9 od9Var) {
        ioa[] ioaVarArr = this.s.w1;
        if (ioaVarArr[3].c.size() != 0 || ioaVarArr[3].g) {
            return i == 0 || i2 != 0;
        }
        return false;
    }

    @Override // gc9
    public final void W(int i, int i2, od9 od9Var) {
        toa toaVar = this.s;
        ioa[] ioaVarArr = toaVar.w1;
        int i3 = od9Var.f;
        View view = od9Var.a;
        if (i3 == 6 || i3 == 5) {
            return;
        }
        ArrayList arrayList = (ArrayList) ioaVarArr[3].d.get((String) ioaVarArr[3].c.get(i));
        int i4 = od9Var.f;
        if (i4 == 3) {
            s87 s87Var = (s87) arrayList.get(0);
            if (view instanceof g95) {
                ((g95) view).setText(of6.e0(s87Var.k.date, false));
                return;
            }
            return;
        }
        if (i4 == 4) {
            if (i != 0) {
                i2--;
            }
            if (!(view instanceof qka) || i2 < 0 || i2 >= arrayList.size()) {
                return;
            }
            qka qkaVar = (qka) view;
            s87 s87Var2 = (s87) arrayList.get(i2);
            qkaVar.E = i2 != arrayList.size() - 1 || (i == ioaVarArr[3].c.size() - 1 && ioaVarArr[3].g);
            qkaVar.e();
            qkaVar.c0 = s87Var2;
            qkaVar.requestLayout();
            if (toaVar.F1) {
                qkaVar.f(toaVar.c1[(s87.B0(s87Var2.k) > toaVar.m1 ? 1 : (s87.B0(s87Var2.k) == toaVar.m1 ? 0 : -1)) == 0 ? (char) 0 : (char) 1].indexOfKey(s87Var2.e1()) >= 0, !toaVar.e1);
            } else {
                qkaVar.f(false, !toaVar.e1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        g95 g95Var;
        toa toaVar = this.s;
        rtb rtbVar = toaVar.I1;
        Context context = this.r;
        if (i == 3) {
            g95Var = new g95(28, rtbVar, context);
        } else if (i == 4) {
            qka qkaVar = new qka(0, rtbVar, context);
            qkaVar.setDelegate(toaVar.W1);
            g95Var = qkaVar;
        } else {
            if (i == 5) {
                ji G = toa.G(3, toaVar.m1, rtbVar, context);
                G.setLayoutParams(new ad9(-1, -1));
                return new vb9(G);
            }
            kn4 kn4Var = new kn4(context, rtbVar);
            kn4Var.setIsSingleCell(true);
            kn4Var.x = false;
            kn4Var.setViewType(5);
            g95Var = kn4Var;
        }
        return my6.h(g95Var, g95Var, -1, -2);
    }
}
