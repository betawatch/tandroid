// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q42 extends td9 {
    public final /* synthetic */ byte f3;
    public final Paint g3;
    public final /* synthetic */ c52 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q42(c52 c52Var, Context context, hvb hvbVar, byte b) {
        super(context, hvbVar);
        this.f3 = b;
        switch (b) {
            case 1:
                this.h3 = c52Var;
                super(context, hvbVar);
                this.g3 = new Paint();
                break;
            default:
                this.h3 = c52Var;
                this.g3 = new Paint();
                break;
        }
    }

    @Override // td9, android.view.ViewGroup, android.view.View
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
                    paint.setColor(lvb.w0(null, lvb.h5, false));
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
                    paint.setColor(lvb.w0(null, lvb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
