// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rq1 extends g38 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ab7 g;
    public final /* synthetic */ dc9 h;
    public final /* synthetic */ ab7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ nsc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ gw1 p;

    public rq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, ab7 ab7Var, dc9 dc9Var, ab7 ab7Var2, SparseIntArray sparseIntArray, int i2, nsc nscVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = ab7Var;
        this.h = dc9Var;
        this.i = ab7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = nscVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // g38
    public final void a(nsc nscVar, Object obj) {
        nscVar.removeView((View) obj);
    }

    @Override // g38
    public final int b() {
        return this.c;
    }

    @Override // g38
    public final Object e(nsc nscVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            nscVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = nscVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Ga;
        i2 = ((e) gw1Var).currentAccount;
        qc9 qc9Var = new qc9(context, ew1Var, i2, this.g, reactionCount, true);
        dc9 dc9Var = this.h;
        qc9Var.d(dc9Var.getSeenUsers());
        qc9Var.H = new ff1(this, (byte) 6);
        qc9Var.F = new q11(this, this.i, (byte) 16);
        qc9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            qc9Var.setPredictiveCount(this.o);
            dc9Var.setSeenCallback(new dx(qc9Var, (byte) 3));
        }
        nscVar.addView(qc9Var);
        sparseArray.put(i, qc9Var);
        return qc9Var;
    }

    @Override // g38
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
