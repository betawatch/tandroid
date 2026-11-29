// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class afb extends mk5 {
    public final /* synthetic */ lfb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afb(lfb lfbVar, Context context) {
        super(context);
        this.d = lfbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lfb lfbVar = this.d;
        x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
        y6a y6aVar = lfbVar.x;
        if (y6aVar != null && currentPeerView != null) {
            c88 c88Var = currentPeerView.S0;
            y6aVar.setOffset(lfbVar.f0);
            float f = lfbVar.x.f;
            bfb bfbVar = lfbVar.o0;
            if (f == 1.0f) {
                bfbVar.setVisibility(4);
            } else {
                bfbVar.setVisibility(0);
            }
            lfbVar.o0.B();
            float top = c88Var.getTop() + currentPeerView.getTop();
            float f2 = lfbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (c88Var.getMeasuredHeight() > 0) {
                lfbVar.q1 = c88Var.getMeasuredHeight();
            }
            float R1 = hm.R1(1.0f, lfbVar.x.n / lfbVar.q1, f2);
            lfbVar.o0.setPivotY(top);
            lfbVar.o0.setPivotX(getMeasuredWidth() / 2.0f);
            lfbVar.o0.setScaleX(R1);
            lfbVar.o0.setScaleY(R1);
            currentPeerView.L2 = true;
            if (lfbVar.f0 == 0.0f) {
                currentPeerView.S0(0.0f, 0.0f, null);
            } else {
                currentPeerView.S0(f2, R1, lfbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.o1.b = (int) hm.R1(10.0f, 6.0f / r6, lfbVar.x.f);
            c88Var.invalidateOutline();
            lfbVar.o0.setTranslationY((lfbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            lfbVar.d1.setTranslationY(((currentPeerView.S0.getY() + currentPeerView.getY()) - lfbVar.d1.getTop()) - hm.L(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        lfb lfbVar = this.d;
        if (!lfbVar.b || lfbVar.c) {
            View rootView = getRootView();
            Rect rect = hm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? hm.m : 0)) - hm.o1(rootView)) - (rect.bottom - rect.top));
            }
            lfbVar.g(i3);
            size += lfbVar.q0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        bfb bfbVar = lfbVar.o0;
        if (size > i4) {
            bfbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            bfbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        lfbVar.z0.getLayoutParams().height = size + 1;
        lfbVar.z0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) lfbVar.z0.getLayoutParams()).topMargin = hm.m;
        super.onMeasure(i, i2);
    }
}
