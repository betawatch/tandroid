// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ms1 extends na8 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ qh7 g;
    public final /* synthetic */ wj9 h;
    public final /* synthetic */ qh7 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ y3d l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ wx1 p;

    public ms1(wx1 wx1Var, int i, SparseArray sparseArray, boolean z, List list, qh7 qh7Var, wj9 wj9Var, qh7 qh7Var2, SparseIntArray sparseIntArray, int i2, y3d y3dVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = wx1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = qh7Var;
        this.h = wj9Var;
        this.i = qh7Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = y3dVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // na8
    public final void a(y3d y3dVar, Object obj) {
        y3dVar.removeView((View) obj);
    }

    @Override // na8
    public final int b() {
        return this.c;
    }

    @Override // na8
    public final Object e(y3d y3dVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            y3dVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = y3dVar.getContext();
        wx1 wx1Var = this.p;
        ux1 ux1Var = wx1Var.Ma;
        i2 = ((e) wx1Var).currentAccount;
        jk9 jk9Var = new jk9(context, ux1Var, i2, this.g, reactionCount, true);
        wj9 wj9Var = this.h;
        jk9Var.d(wj9Var.getSeenUsers());
        jk9Var.K = new ye1(this, (byte) 8);
        jk9Var.I = new e31(this, this.i, (byte) 16);
        jk9Var.H = new pp0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            jk9Var.setPredictiveCount(this.o);
            wj9Var.setSeenCallback(new gy(jk9Var, (byte) 3));
        }
        y3dVar.addView(jk9Var);
        sparseArray.put(i, jk9Var);
        return jk9Var;
    }

    @Override // na8
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
