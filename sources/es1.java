// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class es1 extends em1 {
    public final /* synthetic */ bw1 z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es1(bw1 bw1Var, stb stbVar, Context context) {
        super(stbVar, context, false);
        this.z2 = bw1Var;
    }

    @Override // em1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        bw1 bw1Var = this.z2;
        if (bw1Var.T8 == null) {
            float y = ((bw1Var.A0.getY() + bw1Var.R9) - getY()) - ol.M(4.0f);
            aVar = ((e) bw1Var).actionBar;
            if (aVar.getVisibility() == 0 || bw1Var.Ca != null) {
                y -= a.getCurrentActionBarHeight() / 2.0f;
            }
            if (y <= 0.0f) {
                super.onDraw(canvas);
            } else if (y < getMeasuredHeight()) {
                canvas.save();
                canvas.clipRect(0.0f, y, getMeasuredWidth(), getMeasuredHeight());
                super.onDraw(canvas);
                canvas.restore();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        bw1 bw1Var = this.z2;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.B() || bw1Var.b8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // em1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        bw1 bw1Var = this.z2;
        aVar = ((e) bw1Var).actionBar;
        if (aVar.B() || bw1Var.b8()) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            invalidate();
        }
        super.setTranslationY(f);
    }
}
