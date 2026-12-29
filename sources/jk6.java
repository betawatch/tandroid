// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jk6 extends uwa implements ct7 {
    public final ua9 a0;
    public boolean b0;
    public final /* synthetic */ lk6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk6(lk6 lk6Var, Context context) {
        super(context, null);
        this.c0 = lk6Var;
        this.b0 = true;
        this.a0 = new ua9((byte) 3);
    }

    @Override // bt7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // ct7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        ek6 ek6Var;
        lk6 lk6Var = this.c0;
        try {
            if (view == lk6Var.U && (ek6Var = lk6Var.U0) != null && ek6Var.isAttachedToWindow()) {
                ch9 currentListView = lk6Var.U0.getCurrentListView();
                int top = lk6Var.U0.getTop();
                if (currentListView == null || top != 0) {
                    return;
                }
                iArr[1] = i4;
                currentListView.scrollBy(0, i4);
            }
        } catch (Throwable th) {
            ug4.g(th, true);
            nm.h3(new yy5(this, (byte) 19));
        }
    }

    @Override // bt7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.c0.U0 != null && i == 2;
    }

    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lk6 lk6Var = this.c0;
        if (!z) {
            lk6Var.V0(true);
        } else {
            lk6Var.v0(this.b0);
            this.b0 = false;
        }
    }

    @Override // bt7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    @Override // bt7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        ek6 ek6Var;
        gva gvaVar;
        boolean z;
        int i4;
        ch9 currentListView;
        gva gvaVar2;
        lk6 lk6Var = this.c0;
        if (view != lk6Var.U || (ek6Var = lk6Var.U0) == null || !ek6Var.isAttachedToWindow()) {
            return;
        }
        gvaVar = ((e) lk6Var).simpleActionBar;
        boolean z2 = false;
        if (gvaVar != null) {
            gvaVar2 = ((e) lk6Var).simpleActionBar;
            if (gvaVar2.Q) {
                z = true;
                int top = lk6Var.U0.getTop();
                if (i2 < 0) {
                    if (z) {
                        ch9 currentListView2 = lk6Var.U0.getCurrentListView();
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
                if (top <= 0 && (currentListView = lk6Var.U0.getCurrentListView()) != null) {
                    int K0 = ((xb6) currentListView.getLayoutManager()).K0();
                    if (K0 != -1) {
                        ci9 N = currentListView.N(K0);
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
        int top3 = lk6Var.U0.getTop();
        if (i2 < 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // bt7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
