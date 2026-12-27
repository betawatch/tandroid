// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m62 extends pn9 {
    public final /* synthetic */ byte i3;
    public final Paint j3;
    public final /* synthetic */ y62 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m62(y62 y62Var, Context context, bqd bqdVar, byte b) {
        super(context, bqdVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = y62Var;
                super(context, bqdVar);
                this.j3 = new Paint();
                break;
            default:
                this.k3 = y62Var;
                this.j3 = new Paint();
                break;
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        y62 y62Var = this.k3;
        switch (b) {
            case 0:
                if (y62Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(fqd.v0(null, fqd.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (y62Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(fqd.v0(null, fqd.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // pn9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.i3) {
            case 0:
                if (this.k3.M == 0) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }
}
