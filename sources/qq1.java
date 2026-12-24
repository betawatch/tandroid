// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class qq1 extends y48 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ fc7 g;
    public final /* synthetic */ ce9 h;
    public final /* synthetic */ fc7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ yvc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ zv1 p;

    public qq1(zv1 zv1Var, int i, SparseArray sparseArray, boolean z, List list, fc7 fc7Var, ce9 ce9Var, fc7 fc7Var2, SparseIntArray sparseIntArray, int i2, yvc yvcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = zv1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = fc7Var;
        this.h = ce9Var;
        this.i = fc7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = yvcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // y48
    public final void a(yvc yvcVar, Object obj) {
        yvcVar.removeView((View) obj);
    }

    @Override // y48
    public final int b() {
        return this.c;
    }

    @Override // y48
    public final Object e(yvc yvcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            yvcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = yvcVar.getContext();
        zv1 zv1Var = this.p;
        xv1 xv1Var = zv1Var.Ia;
        i2 = ((e) zv1Var).currentAccount;
        pe9 pe9Var = new pe9(context, xv1Var, i2, this.g, reactionCount, true);
        ce9 ce9Var = this.h;
        pe9Var.d(ce9Var.getSeenUsers());
        pe9Var.H = new bf1(this, (byte) 6);
        pe9Var.F = new n11(this, this.i, (byte) 16);
        pe9Var.E = new xn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            pe9Var.setPredictiveCount(this.o);
            ce9Var.setSeenCallback(new dx(pe9Var, (byte) 3));
        }
        yvcVar.addView(pe9Var);
        sparseArray.put(i, pe9Var);
        return pe9Var;
    }

    @Override // y48
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
