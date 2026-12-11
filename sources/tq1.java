// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tq1 extends b28 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ ca7 g;
    public final /* synthetic */ za9 h;
    public final /* synthetic */ ca7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ mqc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ hw1 p;

    public tq1(hw1 hw1Var, int i, SparseArray sparseArray, boolean z, List list, ca7 ca7Var, za9 za9Var, ca7 ca7Var2, SparseIntArray sparseIntArray, int i2, mqc mqcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = hw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = ca7Var;
        this.h = za9Var;
        this.i = ca7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = mqcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // b28
    public final void a(mqc mqcVar, Object obj) {
        mqcVar.removeView((View) obj);
    }

    @Override // b28
    public final int b() {
        return this.c;
    }

    @Override // b28
    public final Object e(mqc mqcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            mqcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = mqcVar.getContext();
        hw1 hw1Var = this.p;
        fw1 fw1Var = hw1Var.Ha;
        i2 = ((e) hw1Var).currentAccount;
        mb9 mb9Var = new mb9(context, fw1Var, i2, this.g, reactionCount, true);
        za9 za9Var = this.h;
        mb9Var.d(za9Var.getSeenUsers());
        mb9Var.H = new bf1(this, (byte) 7);
        mb9Var.F = new q11(this, this.i, (byte) 16);
        mb9Var.E = new zn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            mb9Var.setPredictiveCount(this.o);
            za9Var.setSeenCallback(new cx(mb9Var, (byte) 3));
        }
        mqcVar.addView(mb9Var);
        sparseArray.put(i, mb9Var);
        return mb9Var;
    }

    @Override // b28
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
