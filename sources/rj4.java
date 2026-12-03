// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class rj4 extends hc9 {
    public final Context r;
    public final qj4 s = new qj4(this);
    public final /* synthetic */ uj4 w;

    public rj4(uj4 uj4Var, Context context) {
        this.w = uj4Var;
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
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) uj4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // hc9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // hc9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // hc9
    public final int R() {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i = 0;
        if (uj4Var.f.isEmpty() || (arrayList.isEmpty() && uj4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !uj4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // hc9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new i95(this.r, null);
            view.setBackgroundColor(wtb.w0(null, wtb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((i95) view).setText(qf6.e0(((u87) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // hc9
    public final boolean V(int i, int i2, pd9 pd9Var) {
        return true;
    }

    @Override // hc9
    public final void W(int i, int i2, pd9 pd9Var) {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) uj4Var.r.get((String) arrayList.get(i));
            int i4 = pd9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((i95) view).setText(qf6.e0(((u87) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                rka rkaVar = (rka) view;
                u87 u87Var = (u87) arrayList2.get(i2);
                boolean z2 = rkaVar.getMessage() != null && rkaVar.getMessage().f1() == u87Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && uj4Var.N)) {
                    z = true;
                }
                rkaVar.E = z;
                rkaVar.e();
                rkaVar.c0 = u87Var;
                rkaVar.requestLayout();
                rkaVar.getViewTreeObserver().addOnPreDrawListener(new b52(this, rkaVar, u87Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        i95 i95Var;
        Context context = this.r;
        if (i == 0) {
            i95Var = new i95(context, null);
        } else if (i != 1) {
            mn4 mn4Var = new mn4(context, null);
            mn4Var.setViewType(5);
            mn4Var.setIsSingleCell(true);
            i95Var = mn4Var;
        } else {
            rka rkaVar = new rka(1, null, context);
            rkaVar.setDelegate(this.s);
            i95Var = rkaVar;
        }
        return x07.h(i95Var, i95Var, -1, -2);
    }
}
