// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class gg9 extends dtc {
    public final hua W;
    public boolean a0;
    public View b0;
    public View c0;

    public gg9(Context context, yxb yxbVar, hua huaVar) {
        super(context, yxbVar);
        this.W = huaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // dtc
    public final void A(int i) {
        hua huaVar = this.W;
        huaVar.g("PAGER_TAB_END");
        huaVar.s();
    }

    @Override // dtc
    public final boolean B(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean B = super.B(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                hua huaVar = this.W;
                huaVar.g("PAGER_DRAG_ABORTED");
                huaVar.s();
            }
        }
        return B;
    }

    @Override // dtc
    public final void F(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.F(view, f);
        invalidate();
    }

    public final void L(View view) {
        this.b0 = null;
        this.c0 = null;
        hua huaVar = this.W;
        huaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (huaVar.P == null) {
            return;
        }
        if (huaVar.e0) {
            huaVar.i("page_bound");
        }
        RecyclerView h = huaVar.P.h(view);
        huaVar.b(h);
        huaVar.P.r(h);
        huaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        hua huaVar = this.W;
        boolean o = huaVar.o(x, y);
        this.a0 = o;
        huaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // dtc
    public final boolean d(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        hua huaVar = this.W;
        canvas.clipRect(x, -huaVar.getTopBleed(), view.getX() + view.getWidth(), huaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // dtc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // dtc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // dtc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hua huaVar = this.W;
        if (motionEvent == null) {
            huaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            huaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && B(motionEvent);
    }

    @Override // dtc
    public final void t() {
        hua huaVar = this.W;
        huaVar.g("PAGER_SCROLL_END");
        huaVar.s();
    }

    @Override // dtc
    public final void v() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // dtc
    public final void w(boolean z) {
        this.W.s();
    }
}
