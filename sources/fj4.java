// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class fj4 extends mb9 {
    public final Context r;
    public final ej4 s = new ej4(this, 0);
    public final /* synthetic */ hj4 w;

    public fj4(hj4 hj4Var, Context context) {
        this.w = hj4Var;
        this.r = context;
    }

    @Override // za9
    public final String F(int i) {
        return null;
    }

    @Override // za9
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // mb9
    public final int M(int i) {
        hj4 hj4Var = this.w;
        ArrayList arrayList = hj4Var.n;
        if (i < arrayList.size()) {
            return ((ArrayList) hj4Var.r.get(arrayList.get(i))).size() + (i == 0 ? 0 : 1);
        }
        return 1;
    }

    @Override // mb9
    public final Object O(int i, int i2) {
        return null;
    }

    @Override // mb9
    public final int P(int i, int i2) {
        if (i < this.w.n.size()) {
            return (i == 0 || i2 != 0) ? 1 : 0;
        }
        return 2;
    }

    @Override // mb9
    public final int R() {
        hj4 hj4Var = this.w;
        ArrayList arrayList = hj4Var.n;
        int i = 0;
        if (hj4Var.f.isEmpty() || (arrayList.isEmpty() && hj4Var.Q)) {
            return 0;
        }
        int size = arrayList.size();
        if (!arrayList.isEmpty() && !hj4Var.R) {
            i = 1;
        }
        return size + i;
    }

    @Override // mb9
    public final View T(int i, View view) {
        ArrayList arrayList = this.w.n;
        if (view == null) {
            view = new qa5(this.r, null);
            view.setBackgroundColor(ave.v0(null, ave.Y6, false) & (-218103809));
        }
        if (i == 0) {
            view.setAlpha(0.0f);
            return view;
        }
        if (i < arrayList.size()) {
            view.setAlpha(1.0f);
            ((qa5) view).setText(rf6.e0(((z77) ((ArrayList) r0.r.get((String) arrayList.get(i))).get(0)).k.date, false));
        }
        return view;
    }

    @Override // mb9
    public final boolean V(int i, int i2, rc9 rc9Var) {
        return true;
    }

    @Override // mb9
    public final void W(int i, int i2, rc9 rc9Var) {
        hj4 hj4Var = this.w;
        ArrayList arrayList = hj4Var.n;
        int i3 = rc9Var.f;
        View view = rc9Var.a;
        if (i3 != 2) {
            ArrayList arrayList2 = (ArrayList) hj4Var.r.get((String) arrayList.get(i));
            int i4 = rc9Var.f;
            boolean z = false;
            if (i4 == 0) {
                ((qa5) view).setText(rf6.e0(((z77) arrayList2.get(0)).k.date, false));
                return;
            }
            if (i4 == 1) {
                if (i != 0) {
                    i2--;
                }
                tia tiaVar = (tia) view;
                z77 z77Var = (z77) arrayList2.get(i2);
                boolean z2 = tiaVar.getMessage() != null && tiaVar.getMessage().j1() == z77Var.j1();
                if (i2 != arrayList2.size() - 1 || (i == arrayList.size() - 1 && hj4Var.Q)) {
                    z = true;
                }
                tiaVar.H = z;
                tiaVar.e();
                tiaVar.f0 = z77Var;
                tiaVar.requestLayout();
                tiaVar.getViewTreeObserver().addOnPreDrawListener(new w32(this, tiaVar, z77Var, z2, (byte) 4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        qa5 qa5Var;
        Context context = this.r;
        if (i == 0) {
            qa5Var = new qa5(context, null);
        } else if (i != 1) {
            zm4 zm4Var = new zm4(context, null);
            zm4Var.setViewType(5);
            zm4Var.setIsSingleCell(true);
            qa5Var = zm4Var;
        } else {
            tia tiaVar = new tia(1, null, context);
            tiaVar.setDelegate(this.s);
            qa5Var = tiaVar;
        }
        return zo6.j(qa5Var, qa5Var, -1, -2);
    }
}
