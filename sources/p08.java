// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p08 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public float a0;
    public float b0;
    public final u51 c0;
    public boolean d0;

    public p08(q08 q08Var, Context context) {
        super(context, q08Var.m1);
        this.c0 = new u51(this);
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
        u51 u51Var = this.c0;
        if (action == 0) {
            this.a0 = motionEvent.getX();
            this.b0 = motionEvent.getY();
            u51Var.c(this.d0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            u51Var.c(false);
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}
