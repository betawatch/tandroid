// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class awb extends dv5 {
    public final /* synthetic */ lwb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awb(lwb lwbVar, Context context) {
        super(context);
        this.d = lwbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        lwb lwbVar = this.d;
        jn8 currentPeerView = lwbVar.r0.getCurrentPeerView();
        tma tmaVar = lwbVar.x;
        if (tmaVar != null && currentPeerView != null) {
            qm8 qm8Var = currentPeerView.G0;
            tmaVar.setOffset(lwbVar.i0);
            float f = lwbVar.x.f;
            bwb bwbVar = lwbVar.r0;
            if (f == 1.0f) {
                bwbVar.setVisibility(4);
            } else {
                bwbVar.setVisibility(0);
            }
            lwbVar.r0.B();
            float top = qm8Var.getTop() + currentPeerView.getTop();
            float f2 = lwbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (qm8Var.getMeasuredHeight() > 0) {
                lwbVar.t1 = qm8Var.getMeasuredHeight();
            }
            float V1 = cn.V1(1.0f, lwbVar.x.n / lwbVar.t1, f2);
            lwbVar.r0.setPivotY(top);
            lwbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            lwbVar.r0.setScaleX(V1);
            lwbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (lwbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, lwbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) cn.V1(10.0f, 6.0f / r6, lwbVar.x.f);
            qm8Var.invalidateOutline();
            lwbVar.r0.setTranslationY((lwbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            lwbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - lwbVar.g1.getTop()) - cn.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        lwb lwbVar = this.d;
        if (!lwbVar.b || lwbVar.c) {
            View rootView = getRootView();
            Rect rect = cn.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? cn.m : 0)) - cn.s1(rootView)) - (rect.bottom - rect.top));
            }
            lwbVar.g(i3);
            size += lwbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        bwb bwbVar = lwbVar.r0;
        if (size > i4) {
            bwbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            bwbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        lwbVar.C0.getLayoutParams().height = size + 1;
        lwbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) lwbVar.C0.getLayoutParams()).topMargin = cn.m;
        super.onMeasure(i, i2);
    }
}
