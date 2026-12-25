// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s62 extends un9 {
    public final /* synthetic */ byte i3;
    public final Paint j3;
    public final /* synthetic */ e72 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s62(e72 e72Var, Context context, z6c z6cVar, byte b) {
        super(context, z6cVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = e72Var;
                super(context, z6cVar);
                this.j3 = new Paint();
                break;
            default:
                this.k3 = e72Var;
                this.j3 = new Paint();
                break;
        }
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        e72 e72Var = this.k3;
        switch (b) {
            case 0:
                if (e72Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(d7c.v0(null, d7c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (e72Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(d7c.v0(null, d7c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
