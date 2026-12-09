// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class hk4 extends cf9 {
    public final Context r;
    public final gk4 s = new gk4(this);
    public final /* synthetic */ kk4 w;

    public hk4(kk4 kk4Var, Context context) {
        this.w = kk4Var;
        this.r = context;
    }

    @Override // pe9
    public final String F(int i) {
        return null;
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // cf9
    public final int M(int i) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) kk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // cf9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // cf9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // cf9
    public final int R() {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i = 0;
        if (kk4Var.f.isEmpty() || (arrayList.isEmpty() && kk4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !kk4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // cf9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new bb5(this.r, null);
            view.setBackgroundColor(nwb.x0(null, nwb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((bb5) view).setText(kh6.e0(((pa7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // cf9
    public final boolean V(int i, int i2, ig9 ig9Var) {
        return true;
    }

    @Override // cf9
    public final void W(int i, int i2, ig9 ig9Var) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) kk4Var.r.get((String) arrayList.get(i));
            int i4 = ig9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((bb5) view).setText(kh6.e0(((pa7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                gna gnaVar = (gna) view;
                pa7 pa7Var = (pa7) arrayList2.get(i2);
                boolean z2 = gnaVar.getMessage() != null && gnaVar.getMessage().f1() == pa7Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                    z = true;
                }
                gnaVar.E = z;
                gnaVar.e();
                gnaVar.c0 = pa7Var;
                gnaVar.requestLayout();
                gnaVar.getViewTreeObserver().addOnPreDrawListener(new j52(this, gnaVar, pa7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        bb5 bb5Var;
        Context context = this.r;
        if (i == 0) {
            bb5Var = new bb5(context, null);
        } else if (i != 1) {
            bo4 bo4Var = new bo4(context, null);
            bo4Var.setViewType(5);
            bo4Var.setIsSingleCell(true);
            bb5Var = bo4Var;
        } else {
            gna gnaVar = new gna(1, null, context);
            gnaVar.setDelegate(this.s);
            bb5Var = gnaVar;
        }
        return j07.h(bb5Var, bb5Var, -1, -2);
    }
}
