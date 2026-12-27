// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class sn9 extends qne {
    public final l2b c0;
    public boolean d0;
    public View e0;
    public View f0;

    public sn9(Context context, bqd bqdVar, l2b l2bVar) {
        super(context, bqdVar);
        this.c0 = l2bVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // qne
    public final void A(int i) {
        l2b l2bVar = this.c0;
        l2bVar.g("PAGER_TAB_END");
        l2bVar.s();
    }

    @Override // qne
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
                l2b l2bVar = this.c0;
                l2bVar.g("PAGER_DRAG_ABORTED");
                l2bVar.s();
            }
        }
        return B;
    }

    @Override // qne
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
        l2b l2bVar = this.c0;
        l2bVar.f("PAGE_BOUND", view, 0, 0, true);
        if (l2bVar.S == null) {
            return;
        }
        if (l2bVar.h0) {
            l2bVar.i("page_bound");
        }
        RecyclerView i = l2bVar.S.i(view);
        l2bVar.b(i);
        l2bVar.S.n(i);
        l2bVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        l2b l2bVar = this.c0;
        boolean o = l2bVar.o(x, y);
        this.d0 = o;
        l2bVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        l2b l2bVar = this.c0;
        canvas.clipRect(x, -l2bVar.getTopBleed(), view.getX() + view.getWidth(), l2bVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // qne
    public final boolean f(MotionEvent motionEvent) {
        return !this.d0 && this.c0.c();
    }

    @Override // qne
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // qne, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        return !this.d0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // qne, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        l2b l2bVar = this.c0;
        if (motionEvent == null) {
            l2bVar.g("PAGER_CANCEL_NULL");
            this.d0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            l2bVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.d0 && B(motionEvent);
    }

    @Override // qne
    public final void t() {
        l2b l2bVar = this.c0;
        l2bVar.g("PAGER_SCROLL_END");
        l2bVar.s();
    }

    @Override // qne
    public final void u() {
        this.e0 = null;
        this.f0 = null;
    }

    @Override // qne
    public final void v(boolean z) {
        this.c0.s();
    }
}
