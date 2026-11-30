// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class n32 extends ra9 {
    public final /* synthetic */ byte f3;
    public final Paint g3;
    public final /* synthetic */ z32 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n32(z32 z32Var, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.f3 = b;
        switch (b) {
            case 1:
                this.h3 = z32Var;
                super(context, trbVar);
                this.g3 = new Paint();
                break;
            default:
                this.h3 = z32Var;
                this.g3 = new Paint();
                break;
        }
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.f3;
        Paint paint = this.g3;
        float f = 2.1474836E9f;
        z32 z32Var = this.h3;
        switch (b) {
            case 0:
                if (z32Var.n == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(xrb.w0(null, xrb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (z32Var.n == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(xrb.w0(null, xrb.h5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ra9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.f3) {
            case 0:
                if (this.h3.n == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
