// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bk4 extends xd9 {
    public final Context r;
    public final byte s;
    public final /* synthetic */ gk4 w;

    /* JADX WARN: Multi-variable type inference failed */
    public bk4(gk4 gk4Var, Context context, int i) {
        this.w = gk4Var;
        this.r = context;
        this.s = i;
    }

    @Override // kd9
    public final String F(int i) {
        return null;
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xd9
    public final int M(int i) {
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) gk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // xd9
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

    @Override // xd9
    public final int R() {
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !gk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // xd9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new w95(this.r, null);
            view.setBackgroundColor(svb.x0(null, svb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((w95) view).setText(fg6.e0(((k97) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // xd9
    public final boolean V(int i, int i2, ef9 ef9Var) {
        return i == 0 || i2 != 0;
    }

    @Override // xd9
    public final void W(int i, int i2, ef9 ef9Var) {
        boolean z;
        gk4 gk4Var = this.w;
        ArrayList arrayList = gk4Var.n;
        int i3 = ef9Var.f;
        View view = ef9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) gk4Var.r.get((String) arrayList.get(i));
            int i4 = ef9Var.f;
            boolean z2 = false;
            if (i4 == 0) {
                ((w95) view).setText(fg6.e0(((k97) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 != 1) {
                if (i4 == 3) {
                    if (i != 0) {
                        i2--;
                    }
                    cma cmaVar = (cma) view;
                    k97 k97Var = (k97) arrayList2.get(i2);
                    boolean z3 = cmaVar.getMessage() != null && cmaVar.getMessage().f1() == k97Var.f1();
                    if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && gk4Var.N)) {
                        z2 = true;
                    }
                    cmaVar.f(k97Var, z2);
                    cmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, cmaVar, k97Var, z3, (byte) 3));
                    return;
                }
                return;
            }
            if (i != 0) {
                i2--;
            }
            hma hmaVar = (hma) view;
            k97 k97Var2 = (k97) arrayList2.get(i2);
            if (hmaVar.getMessage() == null || hmaVar.getMessage().f1() != k97Var2.f1()) {
                z = false;
            } else {
                z = false;
                z2 = true;
            }
            if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && gk4Var.N)) {
                z = true;
            }
            hmaVar.c(k97Var2, z);
            hmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, hmaVar, k97Var2, z2, (byte) 2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        FrameLayout w95Var;
        FrameLayout frameLayout;
        Context context = this.r;
        if (i == 0) {
            w95Var = new w95(context, null);
        } else {
            if (i != 1) {
                if (i != 2) {
                    frameLayout = new ak4(this, context);
                } else {
                    wn4 wn4Var = new wn4(context, null);
                    byte b = this.s;
                    if (b == 2 || b == 4) {
                        wn4Var.setViewType(4);
                    } else {
                        wn4Var.setViewType(3);
                    }
                    wn4Var.setIsSingleCell(true);
                    frameLayout = wn4Var;
                }
                return ez6.h(frameLayout, frameLayout, -1, -2);
            }
            w95Var = new hma(2, null, context);
        }
        frameLayout = w95Var;
        return ez6.h(frameLayout, frameLayout, -1, -2);
    }
}
