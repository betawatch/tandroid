// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v42 extends ce9 {
    public final /* synthetic */ byte g3;
    public final Paint h3;
    public final /* synthetic */ h52 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v42(h52 h52Var, Context context, nvb nvbVar, byte b) {
        super(context, nvbVar);
        this.g3 = b;
        switch (b) {
            case 1:
                this.i3 = h52Var;
                super(context, nvbVar);
                this.h3 = new Paint();
                break;
            default:
                this.i3 = h52Var;
                this.h3 = new Paint();
                break;
        }
    }

    @Override // ce9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.g3;
        Paint paint = this.h3;
        float f = 2.1474836E9f;
        h52 h52Var = this.i3;
        switch (b) {
            case 0:
                if (h52Var.J == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(svb.x0(null, svb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (h52Var.J == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(svb.x0(null, svb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ce9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.g3) {
            case 0:
                if (this.i3.J == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
