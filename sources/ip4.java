// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ip4 extends kn9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ np4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public ip4(np4 np4Var, Context context, int i) {
        this.w = np4Var;
        this.r = context;
        this.s = i;
    }

    @Override // xm9
    public final String F(int i) {
        return null;
    }

    @Override // xm9
    public final void G(pn9 pn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // kn9
    public final int M(int i) {
        np4 np4Var = this.w;
        ArrayList arrayList = np4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) np4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // kn9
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

    @Override // kn9
    public final int R() {
        np4 np4Var = this.w;
        ArrayList arrayList = np4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !np4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override // kn9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new kh5(this.r, null);
            view.setBackgroundColor(fqd.v0(null, fqd.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((kh5) view).setText(oo6.e0(((hh7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // kn9
    public final boolean V(int i, int i2, qo9 qo9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        boolean z;
        np4 np4Var = this.w;
        ArrayList arrayList = np4Var.n;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) np4Var.r.get((String) arrayList.get(i));
            int i4 = qo9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((kh5) view).setText(oo6.e0(((hh7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    nwa nwaVar = (nwa) view;
                    hh7 hh7Var = (hh7) arrayList2.get(i2);
                    boolean z3 = nwaVar.getMessage() != null && nwaVar.getMessage().i1() == hh7Var.i1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && np4Var.Q)) {
                        z2 = true;
                    }
                    nwaVar.f(hh7Var, z2);
                    nwaVar.getViewTreeObserver().addOnPreDrawListener(new w62(this, nwaVar, hh7Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            rwa rwaVar = (rwa) view;
            hh7 hh7Var2 = (hh7) arrayList2.get(i2);
            if (rwaVar.getMessage() == null || rwaVar.getMessage().i1() != hh7Var2.i1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && np4Var.Q)) {
                z = true;
            }
            rwaVar.c(hh7Var2, z);
            rwaVar.getViewTreeObserver().addOnPreDrawListener(new w62(this, rwaVar, hh7Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        FrameLayout kh5Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            kh5Var = new kh5(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new hp4(this, context);
                } else {
                    ht4 ht4Var = new ht4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        ht4Var.setViewType(4);
                    } else {
                        ht4Var.setViewType(3);
                    }
                    ht4Var.setIsSingleCell(true);
                    frameLayout = ht4Var;
                }
                return cz6.h(frameLayout, frameLayout, -1, -2);
            }
            kh5Var = new rwa(2, null, context);
        }
        frameLayout = kh5Var;
        return cz6.h(frameLayout, frameLayout, -1, -2);
    }
}
