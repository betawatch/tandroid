// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class kp4 extends kn9 {
    public final Context r;
    public final jp4 s = new jp4(this);
    public final /* synthetic */ np4 w;

    public kp4(np4 np4Var, Context context) {
        this.w = np4Var;
        this.r = context;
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
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // kn9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // kn9
    public final int R() {
        np4 np4Var = this.w;
        ArrayList arrayList = np4Var.n;
        int i = 0;
        if (np4Var.f.isEmpty() || (arrayList.isEmpty() && np4Var.Q)) {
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
        return true;
    }

    @Override // kn9
    public final void W(int i, int i2, qo9 qo9Var) {
        np4 np4Var = this.w;
        ArrayList arrayList = np4Var.n;
        int i3 = qo9Var.f;
        View view = qo9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) np4Var.r.get((String) arrayList.get(i));
            int i4 = qo9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((kh5) view).setText(oo6.e0(((hh7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                uwa uwaVar = (uwa) view;
                hh7 hh7Var = (hh7) arrayList2.get(i2);
                boolean z2 = uwaVar.getMessage() != null && uwaVar.getMessage().i1() == hh7Var.i1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && np4Var.Q)) {
                    z = true;
                }
                uwaVar.H = z;
                uwaVar.e();
                uwaVar.f0 = hh7Var;
                uwaVar.requestLayout();
                uwaVar.getViewTreeObserver().addOnPreDrawListener(new w62(this, uwaVar, hh7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        kh5 kh5Var;
        Context context = this.r;
        if (i == 0) {
            kh5Var = new kh5(context, null);
        } else if (i != 1) {
            ht4 ht4Var = new ht4(context, null);
            ht4Var.setViewType(5);
            ht4Var.setIsSingleCell(true);
            kh5Var = ht4Var;
        } else {
            uwa uwaVar = new uwa(1, null, context);
            uwaVar.setDelegate(this.s);
            kh5Var = uwaVar;
        }
        return cz6.h(kh5Var, kh5Var, -1, -2);
    }
}
