// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oj6 extends zua implements xr7 {
    public final b99 a0;
    public boolean b0;
    public final /* synthetic */ qj6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj6(qj6 qj6Var, Context context) {
        super(context, null);
        this.c0 = qj6Var;
        this.b0 = true;
        this.a0 = new b99((byte) 3);
    }

    @Override // wr7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // xr7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        jj6 jj6Var;
        qj6 qj6Var = this.c0;
        try {
            if (view == qj6Var.U && (jj6Var = qj6Var.U0) != null && jj6Var.isAttachedToWindow()) {
                kf9 currentListView = qj6Var.U0.getCurrentListView();
                int top = qj6Var.U0.getTop();
                if (currentListView == null || top != 0) {
                    return;
                }
                iArr[1] = i4;
                currentListView.scrollBy(0, i4);
            }
        } catch (Throwable th) {
            tg4.g(th, true);
            nm.h3(new xy5(this, (byte) 17));
        }
    }

    @Override // wr7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.c0.U0 != null && i == 2;
    }

    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qj6 qj6Var = this.c0;
        if (!z) {
            qj6Var.V0(true);
        } else {
            qj6Var.v0(this.b0);
            this.b0 = false;
        }
    }

    @Override // wr7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    @Override // wr7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        jj6 jj6Var;
        mta mtaVar;
        boolean z;
        int i4;
        kf9 currentListView;
        mta mtaVar2;
        qj6 qj6Var = this.c0;
        if (view != qj6Var.U || (jj6Var = qj6Var.U0) == null || !jj6Var.isAttachedToWindow()) {
            return;
        }
        mtaVar = ((e) qj6Var).simpleActionBar;
        boolean z2 = false;
        if (mtaVar != null) {
            mtaVar2 = ((e) qj6Var).simpleActionBar;
            if (mtaVar2.Q) {
                z = true;
                int top = qj6Var.U0.getTop();
                if (i2 < 0) {
                    if (z) {
                        kf9 currentListView2 = qj6Var.U0.getCurrentListView();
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
                if (top <= 0 && (currentListView = qj6Var.U0.getCurrentListView()) != null) {
                    int K0 = ((tb6) currentListView.getLayoutManager()).K0();
                    if (K0 != -1) {
                        kg9 N = currentListView.N(K0);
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
        int top3 = qj6Var.U0.getTop();
        if (i2 < 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // wr7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
