// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class or1 extends x98 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ug7 g;
    public final /* synthetic */ cj9 h;
    public final /* synthetic */ ug7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ z2d l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ zw1 p;

    public or1(zw1 zw1Var, int i, SparseArray sparseArray, boolean z, List list, ug7 ug7Var, cj9 cj9Var, ug7 ug7Var2, SparseIntArray sparseIntArray, int i2, z2d z2dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = zw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = ug7Var;
        this.h = cj9Var;
        this.i = ug7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = z2dVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // x98
    public final void a(z2d z2dVar, Object obj) {
        z2dVar.removeView((View) obj);
    }

    @Override // x98
    public final int b() {
        return this.c;
    }

    @Override // x98
    public final Object e(z2d z2dVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            z2dVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = z2dVar.getContext();
        zw1 zw1Var = this.p;
        xw1 xw1Var = zw1Var.Ka;
        i2 = ((e) zw1Var).currentAccount;
        pj9 pj9Var = new pj9(context, xw1Var, i2, this.g, reactionCount, true);
        cj9 cj9Var = this.h;
        pj9Var.d(cj9Var.getSeenUsers());
        pj9Var.K = new wf1(this, (byte) 6);
        pj9Var.I = new g21(this, this.i, (byte) 16);
        pj9Var.H = new qo0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            pj9Var.setPredictiveCount(this.o);
            cj9Var.setSeenCallback(new fx(pj9Var, (byte) 3));
        }
        z2dVar.addView(pj9Var);
        sparseArray.put(i, pj9Var);
        return pj9Var;
    }

    @Override // x98
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
