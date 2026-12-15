// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class hg9 extends ftc {
    public final iua W;
    public boolean a0;
    public View b0;
    public View c0;

    public hg9(Context context, ayb aybVar, iua iuaVar) {
        super(context, aybVar);
        this.W = iuaVar;
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // ftc
    public final void A(int i) {
        iua iuaVar = this.W;
        iuaVar.g("PAGER_TAB_END");
        iuaVar.s();
    }

    @Override // ftc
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
                iua iuaVar = this.W;
                iuaVar.g("PAGER_DRAG_ABORTED");
                iuaVar.s();
            }
        }
        return B;
    }

    @Override // ftc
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
        iua iuaVar = this.W;
        iuaVar.f("PAGE_BOUND", view, 0, 0, true);
        if (iuaVar.P == null) {
            return;
        }
        if (iuaVar.e0) {
            iuaVar.i("page_bound");
        }
        RecyclerView h = iuaVar.P.h(view);
        iuaVar.b(h);
        iuaVar.P.r(h);
        iuaVar.s();
    }

    public final void M(MotionEvent motionEvent) {
        if (motionEvent == null || motionEvent.getActionMasked() != 0) {
            return;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        iua iuaVar = this.W;
        boolean o = iuaVar.o(x, y);
        this.a0 = o;
        iuaVar.g(o ? "PAGER_DOWN_COMMON" : "PAGER_DOWN_PAGE");
    }

    @Override // ftc
    public final boolean d(MotionEvent motionEvent) {
        return !this.a0 && this.W.c();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        int save = canvas.save();
        float x = view.getX();
        iua iuaVar = this.W;
        canvas.clipRect(x, -iuaVar.getTopBleed(), view.getX() + view.getWidth(), iuaVar.getBottomBleed() + getHeight());
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // ftc
    public float getAvailableTranslationX() {
        return Math.max(1, getMeasuredWidth());
    }

    @Override // ftc, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        M(motionEvent);
        return !this.a0 && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // ftc, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        iua iuaVar = this.W;
        if (motionEvent == null) {
            iuaVar.g("PAGER_CANCEL_NULL");
            this.a0 = false;
            return B(null);
        }
        M(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            iuaVar.g(motionEvent.getActionMasked() == 1 ? "PAGER_UP" : "PAGER_CANCEL");
        }
        return !this.a0 && B(motionEvent);
    }

    @Override // ftc
    public final void t() {
        iua iuaVar = this.W;
        iuaVar.g("PAGER_SCROLL_END");
        iuaVar.s();
    }

    @Override // ftc
    public final void v() {
        this.b0 = null;
        this.c0 = null;
    }

    @Override // ftc
    public final void w(boolean z) {
        this.W.s();
    }
}
