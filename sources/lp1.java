// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lp1 extends yx7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ a77 g;
    public final /* synthetic */ q69 h;
    public final /* synthetic */ a77 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ emc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ cv1 p;

    public lp1(cv1 cv1Var, int i, SparseArray sparseArray, boolean z, List list, a77 a77Var, q69 q69Var, a77 a77Var2, SparseIntArray sparseIntArray, int i2, emc emcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = cv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = a77Var;
        this.h = q69Var;
        this.i = a77Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = emcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // yx7
    public final void a(emc emcVar, Object obj) {
        emcVar.removeView((View) obj);
    }

    @Override // yx7
    public final int b() {
        return this.c;
    }

    @Override // yx7
    public final Object e(emc emcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            emcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = emcVar.getContext();
        cv1 cv1Var = this.p;
        av1 av1Var = cv1Var.Da;
        i2 = ((e) cv1Var).currentAccount;
        c79 c79Var = new c79(context, av1Var, i2, this.g, reactionCount, true);
        q69 q69Var = this.h;
        c79Var.d(q69Var.getSeenUsers());
        c79Var.H = new ce1(this, (byte) 6);
        c79Var.F = new i01(this, this.i, (byte) 16);
        c79Var.E = new qm0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            c79Var.setPredictiveCount(this.o);
            q69Var.setSeenCallback(new gw(c79Var, (byte) 3));
        }
        emcVar.addView(c79Var);
        sparseArray.put(i, c79Var);
        return c79Var;
    }

    @Override // yx7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
