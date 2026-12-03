// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class lq1 extends tz7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ u87 g;
    public final /* synthetic */ l89 h;
    public final /* synthetic */ u87 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ goc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ cw1 p;

    public lq1(cw1 cw1Var, int i, SparseArray sparseArray, boolean z, List list, u87 u87Var, l89 l89Var, u87 u87Var2, SparseIntArray sparseIntArray, int i2, goc gocVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = cw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = u87Var;
        this.h = l89Var;
        this.i = u87Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = gocVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // tz7
    public final void a(goc gocVar, Object obj) {
        gocVar.removeView((View) obj);
    }

    @Override // tz7
    public final int b() {
        return this.c;
    }

    @Override // tz7
    public final Object e(goc gocVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            gocVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = gocVar.getContext();
        cw1 cw1Var = this.p;
        aw1 aw1Var = cw1Var.Da;
        i2 = ((e) cw1Var).currentAccount;
        y89 y89Var = new y89(context, aw1Var, i2, this.g, reactionCount, true);
        l89 l89Var = this.h;
        y89Var.d(l89Var.getSeenUsers());
        y89Var.H = new se1(this, (byte) 7);
        y89Var.F = new g11(this, this.i, (byte) 16);
        y89Var.E = new on0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            y89Var.setPredictiveCount(this.o);
            l89Var.setSeenCallback(new tw(y89Var, (byte) 3));
        }
        gocVar.addView(y89Var);
        sparseArray.put(i, y89Var);
        return y89Var;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
