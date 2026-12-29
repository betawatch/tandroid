// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class amb extends hp5 {
    public final /* synthetic */ lmb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amb(lmb lmbVar, Context context) {
        super(context);
        this.d = lmbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lmb lmbVar = this.d;
        tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
        dea deaVar = lmbVar.x;
        if (deaVar != null && currentPeerView != null) {
            ag8 ag8Var = currentPeerView.G0;
            deaVar.setOffset(lmbVar.i0);
            float f = lmbVar.x.f;
            bmb bmbVar = lmbVar.r0;
            if (f == 1.0f) {
                bmbVar.setVisibility(4);
            } else {
                bmbVar.setVisibility(0);
            }
            lmbVar.r0.B();
            float top = ag8Var.getTop() + currentPeerView.getTop();
            float f2 = lmbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ag8Var.getMeasuredHeight() > 0) {
                lmbVar.t1 = ag8Var.getMeasuredHeight();
            }
            float V1 = nm.V1(1.0f, lmbVar.x.n / lmbVar.t1, f2);
            lmbVar.r0.setPivotY(top);
            lmbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            lmbVar.r0.setScaleX(V1);
            lmbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (lmbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, lmbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) nm.V1(10.0f, 6.0f / r6, lmbVar.x.f);
            ag8Var.invalidateOutline();
            lmbVar.r0.setTranslationY((lmbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            lmbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - lmbVar.g1.getTop()) - nm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        lmb lmbVar = this.d;
        if (!lmbVar.b || lmbVar.c) {
            View rootView = getRootView();
            Rect rect = nm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? nm.m : 0)) - nm.s1(rootView)) - (rect.bottom - rect.top));
            }
            lmbVar.g(i3);
            size += lmbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        bmb bmbVar = lmbVar.r0;
        if (size > i4) {
            bmbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            bmbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        lmbVar.C0.getLayoutParams().height = size + 1;
        lmbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) lmbVar.C0.getLayoutParams()).topMargin = nm.m;
        super.onMeasure(i, i2);
    }
}
