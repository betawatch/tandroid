// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jp4 extends jo9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ op4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public jp4(op4 op4Var, Context context, int i) {
        this.w = op4Var;
        this.r = context;
        this.s = i;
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
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) op4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // jo9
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

    @Override // jo9
    public final int R() {
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !op4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override // jo9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new mh5(this.r, null);
            view.setBackgroundColor(ord.v0(null, ord.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((mh5) view).setText(qo6.e0(((vh7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // jo9
    public final boolean V(int i, int i2, pp9 pp9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // jo9
    public final void W(int i, int i2, pp9 pp9Var) {
        boolean z;
        op4 op4Var = this.w;
        ArrayList arrayList = op4Var.n;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) op4Var.r.get((String) arrayList.get(i));
            int i4 = pp9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((mh5) view).setText(qo6.e0(((vh7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    nxa nxaVar = (nxa) view;
                    vh7 vh7Var = (vh7) arrayList2.get(i2);
                    boolean z3 = nxaVar.getMessage() != null && nxaVar.getMessage().i1() == vh7Var.i1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && op4Var.Q)) {
                        z2 = true;
                    }
                    nxaVar.f(vh7Var, z2);
                    nxaVar.getViewTreeObserver().addOnPreDrawListener(new x62(this, nxaVar, vh7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            rxa rxaVar = (rxa) view;
            vh7 vh7Var2 = (vh7) arrayList2.get(i2);
            if (rxaVar.getMessage() == null || rxaVar.getMessage().i1() != vh7Var2.i1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && op4Var.Q)) {
                z = true;
            }
            rxaVar.c(vh7Var2, z);
            rxaVar.getViewTreeObserver().addOnPreDrawListener(new x62(this, rxaVar, vh7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        FrameLayout mh5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            mh5Var = new mh5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ip4(this, context);
                } else {
                    it4 it4Var = new it4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        it4Var.setViewType(4);
                    } else {
                        it4Var.setViewType(3);
                    }
                    it4Var.setIsSingleCell(true);
                    frameLayout = it4Var;
                }
                return qz6.h(frameLayout, frameLayout, -1, -2);
            }
            mh5Var = new rxa(2, null, context);
        }
        frameLayout = mh5Var;
        return qz6.h(frameLayout, frameLayout, -1, -2);
    }
}
