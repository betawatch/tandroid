// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fkb extends fp5 {
    public final /* synthetic */ qkb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fkb(qkb qkbVar, Context context) {
        super(context);
        this.d = qkbVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qkb qkbVar = this.d;
        bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
        jca jcaVar = qkbVar.x;
        if (jcaVar != null && currentPeerView != null) {
            ie8 ie8Var = currentPeerView.G0;
            jcaVar.setOffset(qkbVar.i0);
            float f = qkbVar.x.f;
            gkb gkbVar = qkbVar.r0;
            if (f == 1.0f) {
                gkbVar.setVisibility(4);
            } else {
                gkbVar.setVisibility(0);
            }
            qkbVar.r0.B();
            float top = ie8Var.getTop() + currentPeerView.getTop();
            float f2 = qkbVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (ie8Var.getMeasuredHeight() > 0) {
                qkbVar.t1 = ie8Var.getMeasuredHeight();
            }
            float V1 = nm.V1(1.0f, qkbVar.x.n / qkbVar.t1, f2);
            qkbVar.r0.setPivotY(top);
            qkbVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            qkbVar.r0.setScaleX(V1);
            qkbVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (qkbVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, qkbVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) nm.V1(10.0f, 6.0f / r6, qkbVar.x.f);
            ie8Var.invalidateOutline();
            qkbVar.r0.setTranslationY((qkbVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            qkbVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - qkbVar.g1.getTop()) - nm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        qkb qkbVar = this.d;
        if (!qkbVar.b || qkbVar.c) {
            View rootView = getRootView();
            Rect rect = nm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? nm.m : 0)) - nm.s1(rootView)) - (rect.bottom - rect.top));
            }
            qkbVar.g(i3);
            size += qkbVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        gkb gkbVar = qkbVar.r0;
        if (size > i4) {
            gkbVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            gkbVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        qkbVar.C0.getLayoutParams().height = size + 1;
        qkbVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) qkbVar.C0.getLayoutParams()).topMargin = nm.m;
        super.onMeasure(i, i2);
    }
}
