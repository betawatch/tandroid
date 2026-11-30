// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class p99 extends mlc {
    public final ina W;
    public boolean a0;
    public View b0;
    public View c0;

    public p99(Context context, kqb kqbVar, ina inaVar) {
        super(context, kqbVar);
        this.W = inaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // mlc
    public final void B(int i) {
        ina inaVar = this.W;
        inaVar.g("PAGER_TAB_END");
        inaVar.s();
    }

    @Override // mlc
    public final boolean C(MotionEvent motionEvent) {
        boolean z = this.I;
        boolean C = super.C(motionEvent);
        if (z && !this.I && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.b0 = view;
                this.c0 = view2;
                ina inaVar = this.W;
                inaVar.g("PAGER_DRAG_ABORTED");
                inaVar.s();
            }
        }
        return C;
    }

    @Override // mlc
    public final void G(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.G(view, f);
        invalidate();
    }

    public final void M(View view) {
        this.b0 = null;
        this.c0 = null;
        ina inaVar = this.W;
        inaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (inaVar.P == null) {
            return;
        }
        if (inaVar.e0) {
            inaVar.i("page_bound");
        }
        RecyclerView j = inaVar.P.j(view);
        inaVar.b(j);
        inaVar.P.p(j);
        inaVar.s();
    }

    public final void N(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ina inaVar = this.W;
        boolean o = inaVar.o(x, y);
        this.a0 = o;
        inaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // mlc
    public final boolean c(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        ina inaVar = this.W;
        canvas.clipRect(x, -inaVar.getTopBleed(), view.getX() + view.getWidth(), inaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // mlc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // mlc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        N(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // mlc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ina inaVar = this.W;
        if (motionEvent == null) {
            inaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return C(null);
        }
        N(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            inaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && C(motionEvent);
    }

    @Override // mlc
    public final void v() {
        ina inaVar = this.W;
        inaVar.g("PAGER_SCROLL_END");
        inaVar.s();
    }

    @Override // mlc
    public final void w() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // mlc
    public final void x(boolean z) {
        this.W.s();
    }
}
