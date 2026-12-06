// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ks1 extends km1 {
    public final /* synthetic */ gw1 y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks1(gw1 gw1Var, nvb nvbVar, Context context) {
        super(nvbVar, context, false);
        this.y2 = gw1Var;
    }

    @Override // km1, android.view.View
    public final void onDraw(Canvas canvas) {
        a aVar;
        gw1 gw1Var = this.y2;
        if (gw1Var.T8 == null) {
            float y = ((gw1Var.A0.getY() + gw1Var.R9) - getY()) - ul.M(4.0f);
            aVar = ((e) gw1Var).actionBar;
            if (aVar.getVisibility() == 0 || gw1Var.Ca != null) {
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
        gw1 gw1Var = this.y2;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.b8()) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // km1, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (getAlpha() == 0.0f) {
            return false;
        }
        gw1 gw1Var = this.y2;
        aVar = ((e) gw1Var).actionBar;
        if (aVar.C() || gw1Var.b8()) {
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
