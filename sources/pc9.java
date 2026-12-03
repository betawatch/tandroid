// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class pc9 extends voc {
    public final mqa W;
    public boolean a0;
    public View b0;
    public View c0;

    public pc9(Context context, rtb rtbVar, mqa mqaVar) {
        super(context, rtbVar);
        this.W = mqaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // voc
    public final boolean A(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean A = super.A(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                mqa mqaVar = this.W;
                mqaVar.g("PAGER_DRAG_ABORTED");
                mqaVar.s();
            }
        }
        return A;
    }

    @Override // voc
    public final void E(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.E(view, f);
        invalidate();
    }

    public final void K(View view) {
        this.b0 = null;
        this.c0 = null;
        mqa mqaVar = this.W;
        mqaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (mqaVar.P == null) {
            return;
        }
        if (mqaVar.e0) {
            mqaVar.i("page_bound");
        }
        RecyclerView i = mqaVar.P.i(view);
        mqaVar.b(i);
        mqaVar.P.q(i);
        mqaVar.s();
    }

    public final void L(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        mqa mqaVar = this.W;
        boolean o = mqaVar.o(x, y);
        this.a0 = o;
        mqaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // voc
    public final boolean c(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        mqa mqaVar = this.W;
        canvas.clipRect(x, -mqaVar.getTopBleed(), view.getX() + view.getWidth(), mqaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // voc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // voc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        L(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // voc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        mqa mqaVar = this.W;
        if (motionEvent == null) {
            mqaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return A(null);
        }
        L(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            mqaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && A(motionEvent);
    }

    @Override // voc
    public final void t() {
        mqa mqaVar = this.W;
        mqaVar.g("PAGER_SCROLL_END");
        mqaVar.s();
    }

    @Override // voc
    public final void u() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // voc
    public final void v(boolean z) {
        this.W.s();
    }

    @Override // voc
    public final void z(int i) {
        mqa mqaVar = this.W;
        mqaVar.g("PAGER_TAB_END");
        mqaVar.s();
    }
}
