// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class lp1 extends rw7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ y57 g;
    public final /* synthetic */ k59 h;
    public final /* synthetic */ y57 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ wkc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ cv1 p;

    public lp1(cv1 cv1Var, int i, SparseArray sparseArray, boolean z, List list, y57 y57Var, k59 k59Var, y57 y57Var2, SparseIntArray sparseIntArray, int i2, wkc wkcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = cv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = y57Var;
        this.h = k59Var;
        this.i = y57Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = wkcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // rw7
    public final void a(wkc wkcVar, Object obj) {
        wkcVar.removeView((View) obj);
    }

    @Override // rw7
    public final int b() {
        return this.c;
    }

    @Override // rw7
    public final Object e(wkc wkcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            wkcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = wkcVar.getContext();
        cv1 cv1Var = this.p;
        av1 av1Var = cv1Var.Ca;
        i2 = ((e) cv1Var).currentAccount;
        w59 w59Var = new w59(context, av1Var, i2, this.g, reactionCount, true);
        k59 k59Var = this.h;
        w59Var.d(k59Var.getSeenUsers());
        w59Var.H = new td1(this, (byte) 7);
        w59Var.F = new i01(this, this.i, (byte) 16);
        w59Var.E = new qm0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            w59Var.setPredictiveCount(this.o);
            k59Var.setSeenCallback(new gw(w59Var, (byte) 3));
        }
        wkcVar.addView(w59Var);
        sparseArray.put(i, w59Var);
        return w59Var;
    }

    @Override // rw7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
