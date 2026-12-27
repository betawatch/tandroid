// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hs1 extends ia8 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ hh7 g;
    public final /* synthetic */ rj9 h;
    public final /* synthetic */ hh7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ ane l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ qx1 p;

    public hs1(qx1 qx1Var, int i, SparseArray sparseArray, boolean z, List list, hh7 hh7Var, rj9 rj9Var, hh7 hh7Var2, SparseIntArray sparseIntArray, int i2, ane aneVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = qx1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = hh7Var;
        this.h = rj9Var;
        this.i = hh7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = aneVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // ia8
    public final void a(ane aneVar, Object obj) {
        aneVar.removeView((View) obj);
    }

    @Override // ia8
    public final int b() {
        return this.c;
    }

    @Override // ia8
    public final Object e(ane aneVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            aneVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = aneVar.getContext();
        qx1 qx1Var = this.p;
        ox1 ox1Var = qx1Var.Na;
        i2 = ((e) qx1Var).currentAccount;
        ek9 ek9Var = new ek9(context, ox1Var, i2, this.g, reactionCount, true);
        rj9 rj9Var = this.h;
        ek9Var.d(rj9Var.getSeenUsers());
        ek9Var.K = new te1(this, (byte) 8);
        ek9Var.I = new z21(this, this.i, (byte) 16);
        ek9Var.H = new mp0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            ek9Var.setPredictiveCount(this.o);
            rj9Var.setSeenCallback(new ey(ek9Var, (byte) 3));
        }
        aneVar.addView(ek9Var);
        sparseArray.put(i, ek9Var);
        return ek9Var;
    }

    @Override // ia8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
