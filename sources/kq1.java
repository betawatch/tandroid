// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kq1 extends sz7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ s87 g;
    public final /* synthetic */ k89 h;
    public final /* synthetic */ s87 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ foc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ bw1 p;

    public kq1(bw1 bw1Var, int i, SparseArray sparseArray, boolean z, List list, s87 s87Var, k89 k89Var, s87 s87Var2, SparseIntArray sparseIntArray, int i2, foc focVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = bw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = s87Var;
        this.h = k89Var;
        this.i = s87Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = focVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // sz7
    public final void a(foc focVar, Object obj) {
        focVar.removeView((View) obj);
    }

    @Override // sz7
    public final int b() {
        return this.c;
    }

    @Override // sz7
    public final Object e(foc focVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            focVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = focVar.getContext();
        bw1 bw1Var = this.p;
        zv1 zv1Var = bw1Var.Da;
        i2 = ((e) bw1Var).currentAccount;
        x89 x89Var = new x89(context, zv1Var, i2, this.g, reactionCount, true);
        k89 k89Var = this.h;
        x89Var.d(k89Var.getSeenUsers());
        x89Var.H = new re1(this, (byte) 7);
        x89Var.F = new f11(this, this.i, (byte) 16);
        x89Var.E = new nn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            x89Var.setPredictiveCount(this.o);
            k89Var.setSeenCallback(new sw(x89Var, (byte) 3));
        }
        focVar.addView(x89Var);
        sparseArray.put(i, x89Var);
        return x89Var;
    }

    @Override // sz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
