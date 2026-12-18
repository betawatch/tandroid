// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mo4 extends wm9 {
    public final Context r;
    public final lo4 s = new lo4(this);
    public final /* synthetic */ po4 w;

    public mo4(po4 po4Var, Context context) {
        this.w = po4Var;
        this.r = context;
    }

    @Override // jm9
    public final String F(int i) {
        return null;
    }

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // wm9
    public final int M(int i) {
        po4 po4Var = this.w;
        ArrayList arrayList = po4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) po4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // wm9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // wm9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // wm9
    public final int R() {
        po4 po4Var = this.w;
        ArrayList arrayList = po4Var.n;
        int i = 0;
        if (po4Var.f.isEmpty() || (arrayList.isEmpty() && po4Var.Q)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !po4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override // wm9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new og5(this.r, null);
            view.setBackgroundColor(j6c.v0(null, j6c.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((og5) view).setText(on6.e0(((ug7) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // wm9
    public final boolean V(int i, int i2, co9 co9Var) {
        return true;
    }

    @Override // wm9
    public final void W(int i, int i2, co9 co9Var) {
        po4 po4Var = this.w;
        ArrayList arrayList = po4Var.n;
        int i3 = co9Var.f;
        View view = co9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) po4Var.r.get((String) arrayList.get(i));
            int i4 = co9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((og5) view).setText(on6.e0(((ug7) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                mwa mwaVar = (mwa) view;
                ug7 ug7Var = (ug7) arrayList2.get(i2);
                boolean z2 = mwaVar.getMessage() != null && mwaVar.getMessage().f1() == ug7Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && po4Var.Q)) {
                    z = true;
                }
                mwaVar.H = z;
                mwaVar.e();
                mwaVar.f0 = ug7Var;
                mwaVar.requestLayout();
                mwaVar.getViewTreeObserver().addOnPreDrawListener(new h62(this, mwaVar, ug7Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        og5 og5Var;
        Context context = this.r;
        if (i == 0) {
            og5Var = new og5(context, null);
        } else if (i != 1) {
            js4 js4Var = new js4(context, null);
            js4Var.setViewType(5);
            js4Var.setIsSingleCell(true);
            og5Var = js4Var;
        } else {
            mwa mwaVar = new mwa(1, null, context);
            mwaVar.setDelegate(this.s);
            og5Var = mwaVar;
        }
        return ny6.g(og5Var, og5Var, -1, -2);
    }
}
