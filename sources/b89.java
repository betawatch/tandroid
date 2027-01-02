// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class b89 extends srf {
    public final ria c0;
    public boolean d0;
    public View e0;
    public View f0;

    public b89(Context context, ave aveVar, ria riaVar) {
        super(context, aveVar);
        this.c0 = riaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // srf
    public final void A(int i) {
        ria riaVar = this.c0;
        riaVar.g("PAGER_TAB_END");
        riaVar.s();
    }

    @Override // srf
    public final boolean B(MotionEvent motionEvent) {
        boolean z = this.L;
        boolean B = super.B(motionEvent);
        if (z && !this.L && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.e0 = view;
                this.f0 = view2;
                ria riaVar = this.c0;
                riaVar.g("PAGER_DRAG_ABORTED");
                riaVar.s();
            }
        }
        return B;
    }

    @Override // srf
    public final void F(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.F(view, f);
        invalidate();
    }

    public final void L(View view) {
        this.e0 = null;
        this.f0 = null;
        ria riaVar = this.c0;
        riaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (riaVar.S == null) {
            return;
        }
        if (riaVar.h0) {
            riaVar.i("page_bound");
        }
        RecyclerView i = riaVar.S.i(view);
        riaVar.b(i);
        riaVar.S.o(i);
        riaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ria riaVar = this.c0;
        boolean o = riaVar.o(x, y);
        this.d0 = o;
        riaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // srf
    public final boolean d(MotionEvent motionEvent) {
        return !this.d0 && this.c0.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        ria riaVar = this.c0;
        canvas.clipRect(x, -riaVar.getTopBleed(), view.getX() + view.getWidth(), riaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // srf
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // srf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        return !this.d0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // srf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ria riaVar = this.c0;
        if (motionEvent == null) {
            riaVar.g("PAGER_CANCEL_NULL");
            this.d0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            riaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.d0 && B(motionEvent);
    }

    @Override // srf
    public final void u() {
        ria riaVar = this.c0;
        riaVar.g("PAGER_SCROLL_END");
        riaVar.s();
    }

    @Override // srf
    public final void v() {
        this.e0 = null;
        this.f0 = null;
    }

    @Override // srf
    public final void w(boolean z) {
        this.c0.s();
    }
}
