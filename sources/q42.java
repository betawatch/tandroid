// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class q42 extends lc9 {
    public final /* synthetic */ byte f3;
    public final Paint g3;
    public final /* synthetic */ c52 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q42(c52 c52Var, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.f3 = b;
        switch (b) {
            case 1:
                this.h3 = c52Var;
                super(context, rtbVar);
                this.g3 = new Paint();
                break;
            default:
                this.h3 = c52Var;
                this.g3 = new Paint();
                break;
        }
    }

    @Override // lc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.f3;
        Paint paint = this.g3;
        float f = 2.1474836E9f;
        c52 c52Var = this.h3;
        switch (b) {
            case 0:
                if (c52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(wtb.w0(null, wtb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (c52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(wtb.w0(null, wtb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // lc9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (this.h3.J == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
