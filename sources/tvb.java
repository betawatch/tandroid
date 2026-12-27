// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tvb extends uu5 {
    public final /* synthetic */ ewb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tvb(ewb ewbVar, Context context) {
        super(context);
        this.d = ewbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ewb ewbVar = this.d;
        fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
        lma lmaVar = ewbVar.x;
        if (lmaVar != null && currentPeerView != null) {
            mm8 mm8Var = currentPeerView.G0;
            lmaVar.setOffset(ewbVar.i0);
            float f = ewbVar.x.f;
            uvb uvbVar = ewbVar.r0;
            if (f == 1.0f) {
                uvbVar.setVisibility(4);
            } else {
                uvbVar.setVisibility(0);
            }
            ewbVar.r0.B();
            float top = mm8Var.getTop() + currentPeerView.getTop();
            float f2 = ewbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (mm8Var.getMeasuredHeight() > 0) {
                ewbVar.t1 = mm8Var.getMeasuredHeight();
            }
            float V1 = an.V1(1.0f, ewbVar.x.n / ewbVar.t1, f2);
            ewbVar.r0.setPivotY(top);
            ewbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            ewbVar.r0.setScaleX(V1);
            ewbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (ewbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, ewbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) an.V1(10.0f, 6.0f / r6, ewbVar.x.f);
            mm8Var.invalidateOutline();
            ewbVar.r0.setTranslationY((ewbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            ewbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - ewbVar.g1.getTop()) - an.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        ewb ewbVar = this.d;
        if (!ewbVar.b || ewbVar.c) {
            View rootView = getRootView();
            Rect rect = an.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? an.m : 0)) - an.s1(rootView)) - (rect.bottom - rect.top));
            }
            ewbVar.g(i3);
            size += ewbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        uvb uvbVar = ewbVar.r0;
        if (size > i4) {
            uvbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            uvbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        ewbVar.C0.getLayoutParams().height = size + 1;
        ewbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) ewbVar.C0.getLayoutParams()).topMargin = an.m;
        super.onMeasure(i, i2);
    }
}
