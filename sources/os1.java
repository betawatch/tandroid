// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class os1 extends mb8 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ fi7 g;
    public final /* synthetic */ xk9 h;
    public final /* synthetic */ fi7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ j5d l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ yx1 p;

    public os1(yx1 yx1Var, int i, SparseArray sparseArray, boolean z, List list, fi7 fi7Var, xk9 xk9Var, fi7 fi7Var2, SparseIntArray sparseIntArray, int i2, j5d j5dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = yx1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = fi7Var;
        this.h = xk9Var;
        this.i = fi7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = j5dVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // mb8
    public final void a(j5d j5dVar, Object obj) {
        j5dVar.removeView((View) obj);
    }

    @Override // mb8
    public final int b() {
        return this.c;
    }

    @Override // mb8
    public final Object e(j5d j5dVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            j5dVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = j5dVar.getContext();
        yx1 yx1Var = this.p;
        wx1 wx1Var = yx1Var.Ma;
        i2 = ((e) yx1Var).currentAccount;
        jl9 jl9Var = new jl9(context, wx1Var, i2, this.g, reactionCount, true);
        xk9 xk9Var = this.h;
        jl9Var.d(xk9Var.getSeenUsers());
        jl9Var.K = new af1(this, (byte) 8);
        jl9Var.I = new g31(this, this.i, (byte) 16);
        jl9Var.H = new qp0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            jl9Var.setPredictiveCount(this.o);
            xk9Var.setSeenCallback(new gy(jl9Var, (byte) 3));
        }
        j5dVar.addView(jl9Var);
        sparseArray.put(i, jl9Var);
        return jl9Var;
    }

    @Override // mb8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
