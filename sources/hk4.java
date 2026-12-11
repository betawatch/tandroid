// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hk4 extends te9 {
    public final Context r;
    public final gk4 s = new gk4(this);
    public final /* synthetic */ kk4 w;

    public hk4(kk4 kk4Var, Context context) {
        this.w = kk4Var;
        this.r = context;
    }

    @Override // ge9
    public final String F(int i) {
        return null;
    }

    @Override // ge9
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // te9
    public final int M(int i) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) kk4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // te9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // te9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // te9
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

    @Override // te9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new ab5(this.r, null);
            view.setBackgroundColor(jwb.x0(null, jwb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((ab5) view).setText(jh6.e0(((ca7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // te9
    public final boolean V(int i, int i2, zf9 zf9Var) {
        return true;
    }

    @Override // te9
    public final void W(int i, int i2, zf9 zf9Var) {
        kk4 kk4Var = this.w;
        ArrayList arrayList = kk4Var.n;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) kk4Var.r.get((String) arrayList.get(i));
            int i4 = zf9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((ab5) view).setText(jh6.e0(((ca7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                zma zmaVar = (zma) view;
                ca7 ca7Var = (ca7) arrayList2.get(i2);
                boolean z2 = zmaVar.getMessage() != null && zmaVar.getMessage().f1() == ca7Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && kk4Var.N)) {
                    z = true;
                }
                zmaVar.E = z;
                zmaVar.e();
                zmaVar.c0 = ca7Var;
                zmaVar.requestLayout();
                zmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, zmaVar, ca7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ab5 ab5Var;
        Context context = this.r;
        if (i == 0) {
            ab5Var = new ab5(context, null);
        } else if (i != 1) {
            ao4 ao4Var = new ao4(context, null);
            ao4Var.setViewType(5);
            ao4Var.setIsSingleCell(true);
            ab5Var = ao4Var;
        } else {
            zma zmaVar = new zma(1, null, context);
            zmaVar.setDelegate(this.s);
            ab5Var = zmaVar;
        }
        return xz6.h(ab5Var, ab5Var, -1, -2);
    }
}
