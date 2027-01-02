// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oe6 extends gla implements im7 {
    public final a29 a0;
    public boolean b0;
    public final /* synthetic */ qe6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe6(qe6 qe6Var, Context context) {
        super(context, null);
        this.c0 = qe6Var;
        this.b0 = true;
        this.a0 = new a29((byte) 4);
    }

    @Override // hm7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // im7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        je6 je6Var;
        qe6 qe6Var = this.c0;
        try {
            if (view == qe6Var.U && (je6Var = qe6Var.U0) != null && je6Var.isAttachedToWindow()) {
                a89 currentListView = qe6Var.U0.getCurrentListView();
                int top = qe6Var.U0.getTop();
                if (currentListView == null || top != 0) {
                    return;
                }
                iArr[1] = i4;
                currentListView.scrollBy(0, i4);
            }
        } catch (Throwable th) {
            xc4.g(th, true);
            pm.h3(new rw5(this, (byte) 15));
        }
    }

    @Override // hm7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.c0.U0 != null && i == 2;
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        qe6 qe6Var = this.c0;
        if (!z) {
            qe6Var.V0(true);
        } else {
            qe6Var.v0(this.b0);
            this.b0 = false;
        }
    }

    @Override // hm7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    @Override // hm7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        je6 je6Var;
        sja sjaVar;
        boolean z;
        int i4;
        a89 currentListView;
        sja sjaVar2;
        qe6 qe6Var = this.c0;
        if (view != qe6Var.U || (je6Var = qe6Var.U0) == null || !je6Var.isAttachedToWindow()) {
            return;
        }
        sjaVar = ((e) qe6Var).simpleActionBar;
        boolean z2 = false;
        if (sjaVar != null) {
            sjaVar2 = ((e) qe6Var).simpleActionBar;
            if (sjaVar2.Q) {
                z = true;
                int top = qe6Var.U0.getTop();
                if (i2 < 0) {
                    if (z) {
                        a89 currentListView2 = qe6Var.U0.getCurrentListView();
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
                if (top <= 0 && (currentListView = qe6Var.U0.getCurrentListView()) != null) {
                    int K0 = ((h66) currentListView.getLayoutManager()).K0();
                    if (K0 != -1) {
                        z89 N = currentListView.N(K0);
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
        int top3 = qe6Var.U0.getTop();
        if (i2 < 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // hm7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
