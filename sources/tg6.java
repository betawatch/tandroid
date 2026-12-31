// default package

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tg6 extends cqa implements wo7 {
    public final n59 a0;
    public boolean b0;
    public final /* synthetic */ vg6 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg6(vg6 vg6Var, Context context) {
        super(context, null);
        this.c0 = vg6Var;
        this.b0 = true;
        this.a0 = new n59((byte) 3);
    }

    @Override // vo7
    public final void k(int i, View view) {
        this.a0.b = 0;
    }

    @Override // wo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        og6 og6Var;
        vg6 vg6Var = this.c0;
        try {
            if (view == vg6Var.U && (og6Var = vg6Var.U0) != null && og6Var.isAttachedToWindow()) {
                rb9 currentListView = vg6Var.U0.getCurrentListView();
                int top = vg6Var.U0.getTop();
                if (currentListView == null || top != 0) {
                    return;
                }
                iArr[1] = i4;
                currentListView.scrollBy(0, i4);
            }
        } catch (Throwable th) {
            qe4.g(th, true);
            pm.h3(new zv5(this, (byte) 16));
        }
    }

    @Override // vo7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.c0.U0 != null && i == 2;
    }

    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vg6 vg6Var = this.c0;
        if (!z) {
            vg6Var.V0(true);
        } else {
            vg6Var.u0(this.b0);
            this.b0 = false;
        }
    }

    @Override // vo7
    public final void q(View view, View view2, int i, int i2) {
        this.a0.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    @Override // vo7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        og6 og6Var;
        poa poaVar;
        boolean z;
        int i4;
        rb9 currentListView;
        poa poaVar2;
        vg6 vg6Var = this.c0;
        if (view != vg6Var.U || (og6Var = vg6Var.U0) == null || !og6Var.isAttachedToWindow()) {
            return;
        }
        poaVar = ((e) vg6Var).simpleActionBar;
        boolean z2 = false;
        if (poaVar != null) {
            poaVar2 = ((e) vg6Var).simpleActionBar;
            if (poaVar2.Q) {
                z = true;
                int top = vg6Var.U0.getTop();
                if (i2 < 0) {
                    if (z) {
                        rb9 currentListView2 = vg6Var.U0.getCurrentListView();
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
                if (top <= 0 && (currentListView = vg6Var.U0.getCurrentListView()) != null) {
                    int K0 = ((l86) currentListView.getLayoutManager()).K0();
                    if (K0 != -1) {
                        rc9 N = currentListView.N(K0);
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
        int top3 = vg6Var.U0.getTop();
        if (i2 < 0) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
    }

    @Override // vo7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
