// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gq1 extends y08 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ z77 g;
    public final /* synthetic */ b89 h;
    public final /* synthetic */ z77 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ erf l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ wu1 p;

    public gq1(wu1 wu1Var, int i, SparseArray sparseArray, boolean z, List list, z77 z77Var, b89 b89Var, z77 z77Var2, SparseIntArray sparseIntArray, int i2, erf erfVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = wu1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = z77Var;
        this.h = b89Var;
        this.i = z77Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = erfVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // y08
    public final int b() {
        return this.c;
    }

    @Override // y08
    public final Object e(erf erfVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            erfVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        rqc rqcVar = i3 >= 0 ? (rqc) this.f.get(i3) : null;
        Context context = erfVar.getContext();
        wu1 wu1Var = this.p;
        uu1 uu1Var = wu1Var.Na;
        i2 = ((e) wu1Var).currentAccount;
        k89 k89Var = new k89(context, uu1Var, i2, this.g, rqcVar, true);
        b89 b89Var = this.h;
        k89Var.d(b89Var.getSeenUsers());
        k89Var.K = new xc1(this, (byte) 8);
        k89Var.I = new o11(this, this.i, (byte) 16);
        k89Var.H = new ko0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            k89Var.setPredictiveCount(this.o);
            b89Var.setSeenCallback(new lx(k89Var, (byte) 3));
        }
        erfVar.addView(k89Var);
        sparseArray.put(i, k89Var);
        return k89Var;
    }
}
