// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jq1 extends bx7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ s67 g;
    public final /* synthetic */ r59 h;
    public final /* synthetic */ s67 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ hlc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ zv1 p;

    public jq1(zv1 zv1Var, int i, SparseArray sparseArray, boolean z, List list, s67 s67Var, r59 r59Var, s67 s67Var2, SparseIntArray sparseIntArray, int i2, hlc hlcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = zv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = s67Var;
        this.h = r59Var;
        this.i = s67Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = hlcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // bx7
    public final void a(hlc hlcVar, Object obj) {
        hlcVar.removeView((View) obj);
    }

    @Override // bx7
    public final int b() {
        return this.c;
    }

    @Override // bx7
    public final Object e(hlc hlcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            hlcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = hlcVar.getContext();
        zv1 zv1Var = this.p;
        xv1 xv1Var = zv1Var.Ca;
        i2 = ((e) zv1Var).currentAccount;
        e69 e69Var = new e69(context, xv1Var, i2, this.g, reactionCount, true);
        r59 r59Var = this.h;
        e69Var.d(r59Var.getSeenUsers());
        e69Var.H = new yc1(this, (byte) 9);
        e69Var.F = new h11(this, this.i, (byte) 16);
        e69Var.E = new qn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            e69Var.setPredictiveCount(this.o);
            r59Var.setSeenCallback(new gx(e69Var, (byte) 3));
        }
        hlcVar.addView(e69Var);
        sparseArray.put(i, e69Var);
        return e69Var;
    }

    @Override // bx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
