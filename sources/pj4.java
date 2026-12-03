// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class pj4 extends hc9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ uj4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public pj4(uj4 uj4Var, Context context, int i) {
        this.w = uj4Var;
        this.r = context;
        this.s = i;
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

    @Override // hc9
    public final int R() {
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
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
        return i == 0 || i2 != 0;
    }

    @Override // hc9
    public final void W(int i, int i2, pd9 pd9Var) {
        boolean z;
        uj4 uj4Var = this.w;
        ArrayList arrayList = uj4Var.n;
        int i3 = pd9Var.f;
        View view = pd9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) uj4Var.r.get((String) arrayList.get(i));
            int i4 = pd9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((i95) view).setText(qf6.e0(((u87) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    kka kkaVar = (kka) view;
                    u87 u87Var = (u87) arrayList2.get(i2);
                    boolean z3 = kkaVar.getMessage() != null && kkaVar.getMessage().f1() == u87Var.f1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && uj4Var.N)) {
                        z2 = true;
                    }
                    kkaVar.f(u87Var, z2);
                    kkaVar.getViewTreeObserver().addOnPreDrawListener(new b52(this, kkaVar, u87Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            oka okaVar = (oka) view;
            u87 u87Var2 = (u87) arrayList2.get(i2);
            if (okaVar.getMessage() == null || okaVar.getMessage().f1() != u87Var2.f1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && uj4Var.N)) {
                z = true;
            }
            okaVar.c(u87Var2, z);
            okaVar.getViewTreeObserver().addOnPreDrawListener(new b52(this, okaVar, u87Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        FrameLayout i95Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            i95Var = new i95(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new oj4(this, context);
                } else {
                    mn4 mn4Var = new mn4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        mn4Var.setViewType(4);
                    } else {
                        mn4Var.setViewType(3);
                    }
                    mn4Var.setIsSingleCell(true);
                    frameLayout = mn4Var;
                }
                return x07.h(frameLayout, frameLayout, -1, -2);
            }
            i95Var = new oka(2, null, context);
        }
        frameLayout = i95Var;
        return x07.h(frameLayout, frameLayout, -1, -2);
    }
}
