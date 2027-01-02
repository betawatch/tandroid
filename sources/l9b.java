// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class l9b extends fk5 {
    public final /* synthetic */ v9b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9b(v9b v9bVar, Context context) {
        super(context);
        this.d = v9bVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        v9b v9bVar = this.d;
        f98 currentPeerView = v9bVar.r0.getCurrentPeerView();
        p3a p3aVar = v9bVar.x;
        if (p3aVar != null && currentPeerView != null) {
            m88 m88Var = currentPeerView.G0;
            p3aVar.setOffset(v9bVar.i0);
            float f = v9bVar.x.f;
            m9b m9bVar = v9bVar.r0;
            if (f == 1.0f) {
                m9bVar.setVisibility(4);
            } else {
                m9bVar.setVisibility(0);
            }
            v9bVar.r0.B();
            float top = m88Var.getTop() + currentPeerView.getTop();
            float f2 = v9bVar.x.f;
            getMeasuredHeight();
            getMeasuredHeight();
            if (m88Var.getMeasuredHeight() > 0) {
                v9bVar.t1 = m88Var.getMeasuredHeight();
            }
            float V1 = pm.V1(1.0f, v9bVar.x.n / v9bVar.t1, f2);
            v9bVar.r0.setPivotY(top);
            v9bVar.r0.setPivotX(getMeasuredWidth() / 2.0f);
            v9bVar.r0.setScaleX(V1);
            v9bVar.r0.setScaleY(V1);
            currentPeerView.z2 = true;
            if (v9bVar.i0 == 0.0f) {
                currentPeerView.M0(0.0f, 0.0f, null);
            } else {
                currentPeerView.M0(f2, V1, v9bVar.x.getCrossfadeToImage());
            }
            currentPeerView.invalidate();
            currentPeerView.c1.b = (int) pm.V1(10.0f, 6.0f / r6, v9bVar.x.f);
            m88Var.invalidateOutline();
            v9bVar.r0.setTranslationY((v9bVar.x.b - top) * f2);
        }
        if (currentPeerView != null) {
            v9bVar.g1.setTranslationY(((currentPeerView.G0.getY() + currentPeerView.getY()) - v9bVar.g1.getTop()) - pm.M(4.0f));
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        v9b v9bVar = this.d;
        if (!v9bVar.b || v9bVar.c) {
            View rootView = getRootView();
            Rect rect = pm.Q;
            getWindowVisibleDisplayFrame(rect);
            int i3 = 0;
            if (rect.bottom != 0 || rect.top != 0) {
                i3 = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? pm.m : 0)) - pm.s1(rootView)) - (rect.bottom - rect.top));
            }
            v9bVar.h(i3);
            size += v9bVar.t0;
        }
        int size2 = View.MeasureSpec.getSize(i);
        int i4 = (int) ((size2 * 16.0f) / 9.0f);
        m9b m9bVar = v9bVar.r0;
        if (size > i4) {
            m9bVar.getLayoutParams().width = -1;
            size = i4;
        } else {
            int i5 = (int) ((size / 16.0f) * 9.0f);
            m9bVar.getLayoutParams().width = i5;
            size2 = i5;
        }
        v9bVar.C0.getLayoutParams().height = size + 1;
        v9bVar.C0.getLayoutParams().width = size2;
        ((FrameLayout.LayoutParams) v9bVar.C0.getLayoutParams()).topMargin = pm.m;
        super.onMeasure(i, i2);
    }
}
