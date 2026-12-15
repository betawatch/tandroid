// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rk4 extends vf9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ wk4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public rk4(wk4 wk4Var, Context context, int i) {
        this.w = wk4Var;
        this.r = context;
        this.s = i;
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
    public final int P(int i, int i2) {
        if (i >= this.w.n.size()) {
            return 2;
        }
        if (i != 0 && i2 == 0) {
            return 0;
        }
        byte b = this.s;
        return (b == 2 || b == 4) ? 3 : 1;
    }

    @Override // vf9
    public final int R() {
        wk4 wk4Var = this.w;
        ArrayList arrayList = wk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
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
        return i == 0 || i2 != 0;
    }

    @Override // vf9
    public final void W(int i, int i2, bh9 bh9Var) {
        boolean z;
        wk4 wk4Var = this.w;
        ArrayList arrayList = wk4Var.n;
        int i3 = bh9Var.f;
        View view = bh9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) wk4Var.r.get((String) arrayList.get(i));
            int i4 = bh9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((sb5) view).setText(fi6.e0(((xa7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    boa boaVar = (boa) view;
                    xa7 xa7Var = (xa7) arrayList2.get(i2);
                    boolean z3 = boaVar.getMessage() != null && boaVar.getMessage().f1() == xa7Var.f1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && wk4Var.N)) {
                        z2 = true;
                    }
                    boaVar.f(xa7Var, z2);
                    boaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, boaVar, xa7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            foa foaVar = (foa) view;
            xa7 xa7Var2 = (xa7) arrayList2.get(i2);
            if (foaVar.getMessage() == null || foaVar.getMessage().f1() != xa7Var2.f1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && wk4Var.N)) {
                z = true;
            }
            foaVar.c(xa7Var2, z);
            foaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, foaVar, xa7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        FrameLayout sb5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            sb5Var = new sb5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new qk4(this, context);
                } else {
                    oo4 oo4Var = new oo4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        oo4Var.setViewType(4);
                    } else {
                        oo4Var.setViewType(3);
                    }
                    oo4Var.setIsSingleCell(true);
                    frameLayout = oo4Var;
                }
                return a37.h(frameLayout, frameLayout, -1, -2);
            }
            sb5Var = new foa(2, null, context);
        }
        frameLayout = sb5Var;
        return a37.h(frameLayout, frameLayout, -1, -2);
    }
}
