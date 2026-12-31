// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class tb9 extends urf {
    public final ona c0;
    public boolean d0;
    public View e0;
    public View f0;

    public tb9(Context context, wue wueVar, ona onaVar) {
        super(context, wueVar);
        this.c0 = onaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // urf
    public final void D(View view, float f) {
        if (view.getTranslationX() == f) {
            return;
        }
        super.D(view, f);
        invalidate();
    }

    public final void K(View view) {
        this.e0 = null;
        this.f0 = null;
        ona onaVar = this.c0;
        onaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (onaVar.S == null) {
            return;
        }
        if (onaVar.h0) {
            onaVar.i("page_bound");
        }
        RecyclerView i = onaVar.S.i(view);
        onaVar.b(i);
        onaVar.S.t(i);
        onaVar.s();
    }

    public final void L(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        ona onaVar = this.c0;
        boolean o = onaVar.o(x, y);
        this.d0 = o;
        onaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // urf
    public final boolean c(MotionEvent motionEvent) {
        return !this.d0 && this.c0.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        ona onaVar = this.c0;
        canvas.clipRect(x, -onaVar.getTopBleed(), view.getX() + view.getWidth(), onaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // urf
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // urf, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        L(motionEvent);
        return !this.d0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // urf, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ona onaVar = this.c0;
        if (motionEvent == null) {
            onaVar.g("PAGER_CANCEL_NULL");
            this.d0 = false;
            return z(null);
        }
        L(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            onaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.d0 && z(motionEvent);
    }

    @Override // urf
    public final void s() {
        ona onaVar = this.c0;
        onaVar.g("PAGER_SCROLL_END");
        onaVar.s();
    }

    @Override // urf
    public final void t() {
        this.e0 = null;
        this.f0 = null;
    }

    @Override // urf
    public final void u(boolean z) {
        this.c0.s();
    }

    @Override // urf
    public final void y(int i) {
        ona onaVar = this.c0;
        onaVar.g("PAGER_TAB_END");
        onaVar.s();
    }

    @Override // urf
    public final boolean z(MotionEvent motionEvent) {
        boolean z = this.L;
        boolean z2 = super.z(motionEvent);
        if (z && !this.L && motionEvent != null && motionEvent.getActionMasked() == 2) {
            View[] viewPages = getViewPages();
            View view = viewPages[0];
            View view2 = viewPages[1];
            if (view != null && view2 != null && view.getTranslationX() == 0.0f && view.getMeasuredWidth() > 0 && Math.abs(view2.getTranslationX()) >= view.getMeasuredWidth()) {
                this.e0 = view;
                this.f0 = view2;
                ona onaVar = this.c0;
                onaVar.g("PAGER_DRAG_ABORTED");
                onaVar.s();
            }
        }
        return z2;
    }
}
