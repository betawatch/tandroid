// default package

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class kq1 extends tz7 {
    public final /* synthetic */ int c;
    public final /* synthetic */ SparseArray d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ List f;
    public final /* synthetic */ t87 g;
    public final /* synthetic */ l89 h;
    public final /* synthetic */ t87 i;
    public final /* synthetic */ SparseIntArray j;
    public final /* synthetic */ int k;
    public final /* synthetic */ goc l;
    public final /* synthetic */ ActionBarPopupWindow$ActionBarPopupWindowLayout m;
    public final /* synthetic */ int[] n;
    public final /* synthetic */ int o;
    public final /* synthetic */ bw1 p;

    public kq1(bw1 bw1Var, int i, SparseArray sparseArray, boolean z, List list, t87 t87Var, l89 l89Var, t87 t87Var2, SparseIntArray sparseIntArray, int i2, goc gocVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int[] iArr, int i3) {
        this.p = bw1Var;
        this.c = i;
        this.d = sparseArray;
        this.e = z;
        this.f = list;
        this.g = t87Var;
        this.h = l89Var;
        this.i = t87Var2;
        this.j = sparseIntArray;
        this.k = i2;
        this.l = gocVar;
        this.m = actionBarPopupWindow$ActionBarPopupWindowLayout;
        this.n = iArr;
        this.o = i3;
    }

    @Override // tz7
    public final void a(goc gocVar, Object obj) {
        gocVar.removeView((View) obj);
    }

    @Override // tz7
    public final int b() {
        return this.c;
    }

    @Override // tz7
    public final Object e(goc gocVar, int i) {
        int i2;
        SparseArray sparseArray = this.d;
        View view = (View) sparseArray.get(i);
        if (view != null) {
            gocVar.addView(view);
            return view;
        }
        int i3 = this.e ? i - 1 : i;
        TLRPC.ReactionCount reactionCount = i3 >= 0 ? (TLRPC.ReactionCount) this.f.get(i3) : null;
        Context context = gocVar.getContext();
        bw1 bw1Var = this.p;
        zv1 zv1Var = bw1Var.Da;
        i2 = ((e) bw1Var).currentAccount;
        y89 y89Var = new y89(context, zv1Var, i2, this.g, reactionCount, true);
        l89 l89Var = this.h;
        y89Var.d(l89Var.getSeenUsers());
        y89Var.H = new re1(this, (byte) 7);
        y89Var.F = new f11(this, this.i, (byte) 16);
        y89Var.E = new nn0(this.j, i, this.k, this.l, this.m, this.n);
        if (i3 < 0) {
            y89Var.setPredictiveCount(this.o);
            l89Var.setSeenCallback(new sw(y89Var, (byte) 3));
        }
        gocVar.addView(y89Var);
        sparseArray.put(i, y89Var);
        return y89Var;
    }

    @Override // tz7
    public final boolean f(View view, Object obj) {
        return view == obj;
    }
}
