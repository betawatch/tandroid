// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class sl4 extends xg9 {
    public final Context r;
    public final be3 s = new be3(this, (byte) 5);
    public final /* synthetic */ vl4 w;

    public sl4(vl4 vl4Var, Context context) {
        this.w = vl4Var;
        this.r = context;
    }

    @Override // kg9
    public final String F(int i) {
        return null;
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xg9
    public final int M(int i) {
        vl4 vl4Var = this.w;
        ArrayList arrayList = vl4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) vl4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // xg9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // xg9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // xg9
    public final int R() {
        vl4 vl4Var = this.w;
        ArrayList arrayList = vl4Var.n;
        int i = 0;
        if (vl4Var.f.isEmpty() || (arrayList.isEmpty() && vl4Var.Q)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !vl4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override // xg9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new kd5(this.r, null);
            view.setBackgroundColor(yle.v0(null, yle.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((kd5) view).setText(fj6.e0(((dc7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // xg9
    public final boolean V(int i, int i2, ci9 ci9Var) {
        return true;
    }

    @Override // xg9
    public final void W(int i, int i2, ci9 ci9Var) {
        vl4 vl4Var = this.w;
        ArrayList arrayList = vl4Var.n;
        int i3 = ci9Var.f;
        View view = ci9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) vl4Var.r.get((String) arrayList.get(i));
            int i4 = ci9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((kd5) view).setText(fj6.e0(((dc7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                fpa fpaVar = (fpa) view;
                dc7 dc7Var = (dc7) arrayList2.get(i2);
                boolean z2 = fpaVar.getMessage() != null && fpaVar.getMessage().j1() == dc7Var.j1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && vl4Var.Q)) {
                    z = true;
                }
                fpaVar.H = z;
                fpaVar.e();
                fpaVar.f0 = dc7Var;
                fpaVar.requestLayout();
                fpaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, fpaVar, dc7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        kd5 kd5Var;
        Context context = this.r;
        if (i == 0) {
            kd5Var = new kd5(context, null);
        } else if (i != 1) {
            lp4 lp4Var = new lp4(context, null);
            lp4Var.setViewType(5);
            lp4Var.setIsSingleCell(true);
            kd5Var = lp4Var;
        } else {
            fpa fpaVar = new fpa(1, null, context);
            fpaVar.setDelegate(this.s);
            kd5Var = fpaVar;
        }
        return zt6.i(kd5Var, kd5Var, -1, -2);
    }
}
