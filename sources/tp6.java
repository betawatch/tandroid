// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tp6 extends c5b implements py7 {
    public final bh9 a0;
    public boolean b0;
    public final /* synthetic */ vp6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp6(vp6 vp6Var, Context context) {
        super(context, null);
        this.c0 = vp6Var;
        this.b0 = true;
        this.a0 = new bh9((byte) 3);
    }

    @Override // oy7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // py7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        op6 op6Var;
        vp6 vp6Var = this.c0;
        try {
            if (view == vp6Var.U && (op6Var = vp6Var.U0) != null && op6Var.isAttachedToWindow()) {
                pn9 currentListView = vp6Var.U0.getCurrentListView();
                int top = vp6Var.U0.getTop();
                if (currentListView == null || top != 0) {
                    return;
                }
                iArr[1] = i4;
                currentListView.scrollBy(0, i4);
            }
        } catch (Throwable th) {
            lk4.g(th, true);
            an.h3(new k46(this, (byte) 15));
        }
    }

    @Override // oy7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.c0.U0 != null && i == 2;
    }

    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vp6 vp6Var = this.c0;
        if (!z) {
            vp6Var.V0(true);
        } else {
            vp6Var.v0(this.b0);
            this.b0 = false;
        }
    }

    @Override // oy7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    @Override // oy7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        op6 op6Var;
        o3b o3bVar;
        boolean z;
        int i4;
        pn9 currentListView;
        o3b o3bVar2;
        vp6 vp6Var = this.c0;
        if (view != vp6Var.U || (op6Var = vp6Var.U0) == null || !op6Var.isAttachedToWindow()) {
            return;
        }
        o3bVar = ((e) vp6Var).simpleActionBar;
        boolean z2 = false;
        if (o3bVar != null) {
            o3bVar2 = ((e) vp6Var).simpleActionBar;
            if (o3bVar2.Q) {
                z = true;
                int top = vp6Var.U0.getTop();
                if (i2 < 0) {
                    if (z) {
                        pn9 currentListView2 = vp6Var.U0.getCurrentListView();
                        iArr[1] = i2;
                        if (top > 0) {
                            iArr[1] = 0;
                        }
                        if (currentListView2 == null || (i4 = iArr[1]) <= 0) {
                            return;
                        }
                        currentListView2.scrollBy(0, i4);
                        return;
                    }
                    return;
                }
                if (top <= 0 && (currentListView = vp6Var.U0.getCurrentListView()) != null) {
                    int K0 = ((vh6) currentListView.getLayoutManager()).K0();
                    if (K0 != -1) {
                        qo9 N = currentListView.N(K0);
                        int top2 = N != null ? N.a.getTop() : -1;
                        int paddingTop = currentListView.getPaddingTop();
                        if (top2 != paddingTop || K0 != 0) {
                            iArr[1] = K0 != 0 ? i2 : Math.max(i2, top2 - paddingTop);
                            currentListView.scrollBy(0, i2);
                            z2 = true;
                        }
                    }
                }
                if (z) {
                    if (z2 || top >= 0) {
                        iArr[1] = i2;
                        return;
                    } else {
                        iArr[1] = i2 - Math.max(top, i2);
                        return;
                    }
                }
                return;
            }
        }
        z = false;
        int top3 = vp6Var.U0.getTop();
        if (i2 < 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // oy7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
