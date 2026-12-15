// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rq1 extends k38 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ db7 g;
    public final /* synthetic */ gc9 h;
    public final /* synthetic */ db7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ rsc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ gw1 p;

    public rq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, db7 db7Var, gc9 gc9Var, db7 db7Var2, SparseIntArray sparseIntArray, int i2, rsc rscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = db7Var;
        this.h = gc9Var;
        this.i = db7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = rscVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // k38
    public final void a(rsc rscVar, Object obj) {
        rscVar.removeView((View) obj);
    }

    @Override // k38
    public final int b() {
        return this.c;
    }

    @Override // k38
    public final Object e(rsc rscVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            rscVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = rscVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Ga;
        i2 = ((e) gw1Var).currentAccount;
        tc9 tc9Var = new tc9(context, ew1Var, i2, this.g, reactionCount, true);
        gc9 gc9Var = this.h;
        tc9Var.d(gc9Var.getSeenUsers());
        tc9Var.H = new ff1(this, (byte) 6);
        tc9Var.F = new q11(this, this.i, (byte) 16);
        tc9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            tc9Var.setPredictiveCount(this.o);
            gc9Var.setSeenCallback(new dx(tc9Var, (byte) 3));
        }
        rscVar.addView(tc9Var);
        sparseArray.put(i, tc9Var);
        return tc9Var;
    }

    @Override // k38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
