// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rq1 extends c38 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ xa7 g;
    public final /* synthetic */ ac9 h;
    public final /* synthetic */ xa7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ fsc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ gw1 p;

    public rq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, xa7 xa7Var, ac9 ac9Var, xa7 xa7Var2, SparseIntArray sparseIntArray, int i2, fsc fscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = xa7Var;
        this.h = ac9Var;
        this.i = xa7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = fscVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // c38
    public final void a(fsc fscVar, Object obj) {
        fscVar.removeView((View) obj);
    }

    @Override // c38
    public final int b() {
        return this.c;
    }

    @Override // c38
    public final Object e(fsc fscVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            fscVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = fscVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Ga;
        i2 = ((e) gw1Var).currentAccount;
        nc9 nc9Var = new nc9(context, ew1Var, i2, this.g, reactionCount, true);
        ac9 ac9Var = this.h;
        nc9Var.d(ac9Var.getSeenUsers());
        nc9Var.H = new ff1(this, (byte) 6);
        nc9Var.F = new q11(this, this.i, (byte) 16);
        nc9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            nc9Var.setPredictiveCount(this.o);
            ac9Var.setSeenCallback(new dx(nc9Var, (byte) 3));
        }
        fscVar.addView(nc9Var);
        sparseArray.put(i, nc9Var);
        return nc9Var;
    }

    @Override // c38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
