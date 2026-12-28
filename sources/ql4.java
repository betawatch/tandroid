// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ql4 extends ff9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ ul4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public ql4(ul4 ul4Var, Context context, int i) {
        this.w = ul4Var;
        this.r = context;
        this.s = i;
    }

    @Override // se9
    public final String F(int i) {
        return null;
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ff9
    public final int M(int i) {
        ul4 ul4Var = this.w;
        ArrayList arrayList = ul4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) ul4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // ff9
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

    @Override // ff9
    public final int R() {
        ul4 ul4Var = this.w;
        ArrayList arrayList = ul4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ul4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override // ff9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new id5(this.r, null);
            view.setBackgroundColor(aje.v0(null, aje.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((id5) view).setText(ki6.e0(((xa7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // ff9
    public final boolean V(int i, int i2, kg9 kg9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // ff9
    public final void W(int i, int i2, kg9 kg9Var) {
        boolean z;
        ul4 ul4Var = this.w;
        ArrayList arrayList = ul4Var.n;
        int i3 = kg9Var.f;
        View view = kg9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ul4Var.r.get((String) arrayList.get(i));
            int i4 = kg9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((id5) view).setText(ki6.e0(((xa7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    dna dnaVar = (dna) view;
                    xa7 xa7Var = (xa7) arrayList2.get(i2);
                    boolean z3 = dnaVar.getMessage() != null && dnaVar.getMessage().j1() == xa7Var.j1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ul4Var.Q)) {
                        z2 = true;
                    }
                    dnaVar.f(xa7Var, z2);
                    dnaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, dnaVar, xa7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            hna hnaVar = (hna) view;
            xa7 xa7Var2 = (xa7) arrayList2.get(i2);
            if (hnaVar.getMessage() == null || hnaVar.getMessage().j1() != xa7Var2.j1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ul4Var.Q)) {
                z = true;
            }
            hnaVar.c(xa7Var2, z);
            hnaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, hnaVar, xa7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        FrameLayout id5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            id5Var = new id5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new pl4(this, context);
                } else {
                    kp4 kp4Var = new kp4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        kp4Var.setViewType(4);
                    } else {
                        kp4Var.setViewType(3);
                    }
                    kp4Var.setIsSingleCell(true);
                    frameLayout = kp4Var;
                }
                return ss6.i(frameLayout, frameLayout, -1, -2);
            }
            id5Var = new hna(2, null, context);
        }
        frameLayout = id5Var;
        return ss6.i(frameLayout, frameLayout, -1, -2);
    }
}
