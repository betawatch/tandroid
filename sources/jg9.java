// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class jg9 extends htc {
    public final kua W;
    public boolean a0;
    public View b0;
    public View c0;

    public jg9(Context context, cyb cybVar, kua kuaVar) {
        super(context, cybVar);
        this.W = kuaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // htc
    public final void A(int i) {
        kua kuaVar = this.W;
        kuaVar.g("PAGER_TAB_END");
        kuaVar.s();
    }

    @Override // htc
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
                kua kuaVar = this.W;
                kuaVar.g("PAGER_DRAG_ABORTED");
                kuaVar.s();
            }
        }
        return B;
    }

    @Override // htc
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
        kua kuaVar = this.W;
        kuaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (kuaVar.P == null) {
            return;
        }
        if (kuaVar.e0) {
            kuaVar.i("page_bound");
        }
        RecyclerView h = kuaVar.P.h(view);
        kuaVar.b(h);
        kuaVar.P.r(h);
        kuaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        kua kuaVar = this.W;
        boolean o = kuaVar.o(x, y);
        this.a0 = o;
        kuaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // htc
    public final boolean d(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        kua kuaVar = this.W;
        canvas.clipRect(x, -kuaVar.getTopBleed(), view.getX() + view.getWidth(), kuaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // htc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // htc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // htc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kua kuaVar = this.W;
        if (motionEvent == null) {
            kuaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            kuaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && B(motionEvent);
    }

    @Override // htc
    public final void t() {
        kua kuaVar = this.W;
        kuaVar.g("PAGER_SCROLL_END");
        kuaVar.s();
    }

    @Override // htc
    public final void v() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // htc
    public final void w(boolean z) {
        this.W.s();
    }
}
