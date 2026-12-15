// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tk4 extends vf9 {
    public final Context r;
    public final sk4 s = new sk4(this);
    public final /* synthetic */ wk4 w;

    public tk4(wk4 wk4Var, Context context) {
        this.w = wk4Var;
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
        wk4 wk4Var = this.w;
        ArrayList arrayList = wk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) wk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // vf9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // vf9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // vf9
    public final int R() {
        wk4 wk4Var = this.w;
        ArrayList arrayList = wk4Var.n;
        int i = 0;
        if (wk4Var.f.isEmpty() || (arrayList.isEmpty() && wk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !wk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // vf9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new sb5(this.r, null);
            view.setBackgroundColor(vxb.v0(null, vxb.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((sb5) view).setText(fi6.e0(((xa7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // vf9
    public final boolean V(int i, int i2, bh9 bh9Var) {
        return true;
    }

    @Override // vf9
    public final void W(int i, int i2, bh9 bh9Var) {
        wk4 wk4Var = this.w;
        ArrayList arrayList = wk4Var.n;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) wk4Var.r.get((String) arrayList.get(i));
            int i4 = bh9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((sb5) view).setText(fi6.e0(((xa7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                ioa ioaVar = (ioa) view;
                xa7 xa7Var = (xa7) arrayList2.get(i2);
                boolean z2 = ioaVar.getMessage() != null && ioaVar.getMessage().f1() == xa7Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && wk4Var.N)) {
                    z = true;
                }
                ioaVar.E = z;
                ioaVar.e();
                ioaVar.c0 = xa7Var;
                ioaVar.requestLayout();
                ioaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, ioaVar, xa7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        sb5 sb5Var;
        Context context = this.r;
        if (i == 0) {
            sb5Var = new sb5(context, null);
        } else if (i != 1) {
            oo4 oo4Var = new oo4(context, null);
            oo4Var.setViewType(5);
            oo4Var.setIsSingleCell(true);
            sb5Var = oo4Var;
        } else {
            ioa ioaVar = new ioa(1, null, context);
            ioaVar.setDelegate(this.s);
            sb5Var = ioaVar;
        }
        return a37.h(sb5Var, sb5Var, -1, -2);
    }
}
