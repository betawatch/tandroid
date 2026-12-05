// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kq1 extends a18 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ e97 g;
    public final /* synthetic */ u99 h;
    public final /* synthetic */ e97 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ vpc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ bw1 p;

    public kq1(bw1 bw1Var, int i, SparseArray sparseArray, boolean z, List list, e97 e97Var, u99 u99Var, e97 e97Var2, SparseIntArray sparseIntArray, int i2, vpc vpcVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = bw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = e97Var;
        this.h = u99Var;
        this.i = e97Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = vpcVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // a18
    public final void a(vpc vpcVar, Object obj) {
        vpcVar.removeView((View) obj);
    }

    @Override // a18
    public final int b() {
        return this.c;
    }

    @Override // a18
    public final Object e(vpc vpcVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            vpcVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = vpcVar.getContext();
        bw1 bw1Var = this.p;
        zv1 zv1Var = bw1Var.Da;
        i2 = ((e) bw1Var).currentAccount;
        ga9 ga9Var = new ga9(context, zv1Var, i2, this.g, reactionCount, true);
        u99 u99Var = this.h;
        ga9Var.d(u99Var.getSeenUsers());
        ga9Var.H = new se1(this, (byte) 7);
        ga9Var.F = new g11(this, this.i, (byte) 16);
        ga9Var.E = new on0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            ga9Var.setPredictiveCount(this.o);
            u99Var.setSeenCallback(new tw(ga9Var, (byte) 3));
        }
        vpcVar.addView(ga9Var);
        sparseArray.put(i, ga9Var);
        return ga9Var;
    }

    @Override // a18
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
