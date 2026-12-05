// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class bk4 extends od9 {
    public final Context r;
    public final ak4 s = new ak4(this);
    public final /* synthetic */ ek4 w;

    public bk4(ek4 ek4Var, Context context) {
        this.w = ek4Var;
        this.r = context;
    }

    @Override // bd9
    public final String F(int i) {
        return null;
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // od9
    public final int M(int i) {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) ek4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // od9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // od9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // od9
    public final int R() {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i = 0;
        if (ek4Var.f.isEmpty() || (arrayList.isEmpty() && ek4Var.N)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !ek4Var.O) {
            i = 1;
        }
        return size + i;
    }

    @Override // od9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new q95(this.r, null);
            view.setBackgroundColor(lvb.w0(null, lvb.e7, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((q95) view).setText(ag6.e0(((e97) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // od9
    public final boolean V(int i, int i2, ue9 ue9Var) {
        return true;
    }

    @Override // od9
    public final void W(int i, int i2, ue9 ue9Var) {
        ek4 ek4Var = this.w;
        ArrayList arrayList = ek4Var.n;
        int i3 = ue9Var.f;
        View view = ue9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) ek4Var.r.get((String) arrayList.get(i));
            int i4 = ue9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((q95) view).setText(ag6.e0(((e97) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                yla ylaVar = (yla) view;
                e97 e97Var = (e97) arrayList2.get(i2);
                boolean z2 = ylaVar.getMessage() != null && ylaVar.getMessage().f1() == e97Var.f1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && ek4Var.N)) {
                    z = true;
                }
                ylaVar.E = z;
                ylaVar.e();
                ylaVar.c0 = e97Var;
                ylaVar.requestLayout();
                ylaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, ylaVar, e97Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        q95 q95Var;
        Context context = this.r;
        if (i == 0) {
            q95Var = new q95(context, null);
        } else if (i != 1) {
            vn4 vn4Var = new vn4(context, null);
            vn4Var.setViewType(5);
            vn4Var.setIsSingleCell(true);
            q95Var = vn4Var;
        } else {
            yla ylaVar = new yla(1, null, context);
            ylaVar.setDelegate(this.s);
            q95Var = ylaVar;
        }
        return wx6.h(q95Var, q95Var, -1, -2);
    }
}
