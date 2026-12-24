// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p42 extends bi9 {
    public final /* synthetic */ byte f3;
    public final Paint g3;
    public final /* synthetic */ b52 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p42(b52 b52Var, Context context, k0c k0cVar, byte b) {
        super(context, k0cVar);
        this.f3 = b;
        switch (b) {
            case 1:
                this.h3 = b52Var;
                super(context, k0cVar);
                this.g3 = new Paint();
                break;
            default:
                this.h3 = b52Var;
                this.g3 = new Paint();
                break;
        }
    }

    @Override // bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.f3;
        Paint paint = this.g3;
        float f = 2.1474836E9f;
        b52 b52Var = this.h3;
        switch (b) {
            case 0:
                if (b52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(p0c.v0(null, p0c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (b52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(p0c.v0(null, p0c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
