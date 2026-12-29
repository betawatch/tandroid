// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class p78 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public float a0;
    public float b0;
    public final m61 c0;
    public boolean d0;

    public p78(q78 q78Var, Context context) {
        super(context, q78Var.m1);
        this.c0 = new m61(this);
        this.d0 = true;
    }

    @Override // org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float a = this.c0.a(0.05f);
        if (a < 1.0f) {
            canvas.save();
            canvas.scale(a, a, this.a0, this.b0);
        }
        super.dispatchDraw(canvas);
        if (a < 1.0f) {
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        m61 m61Var = this.c0;
        if (action == 0) {
            this.a0 = motionEvent.getX();
            this.b0 = motionEvent.getY();
            m61Var.c(this.d0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            m61Var.c(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
