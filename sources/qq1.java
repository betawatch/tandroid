// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qq1 extends h18 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ k97 g;
    public final /* synthetic */ da9 h;
    public final /* synthetic */ k97 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ cqc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ gw1 p;

    public qq1(gw1 gw1Var, int i, SparseArray sparseArray, boolean z, List list, k97 k97Var, da9 da9Var, k97 k97Var2, SparseIntArray sparseIntArray, int i2, cqc cqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = gw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = k97Var;
        this.h = da9Var;
        this.i = k97Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = cqcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // h18
    public final void a(cqc cqcVar, Object obj) {
        cqcVar.removeView((View) obj);
    }

    @Override // h18
    public final int b() {
        return this.c;
    }

    @Override // h18
    public final Object e(cqc cqcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            cqcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = cqcVar.getContext();
        gw1 gw1Var = this.p;
        ew1 ew1Var = gw1Var.Da;
        i2 = ((e) gw1Var).currentAccount;
        pa9 pa9Var = new pa9(context, ew1Var, i2, this.g, reactionCount, true);
        da9 da9Var = this.h;
        pa9Var.d(da9Var.getSeenUsers());
        pa9Var.H = new gf1(this, (byte) 6);
        pa9Var.F = new l11(this, this.i, (byte) 16);
        pa9Var.E = new tn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            pa9Var.setPredictiveCount(this.o);
            da9Var.setSeenCallback(new yw(pa9Var, (byte) 3));
        }
        cqcVar.addView(pa9Var);
        sparseArray.put(i, pa9Var);
        return pa9Var;
    }

    @Override // h18
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
