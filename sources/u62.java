// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u62 extends uo9 {
    public final /* synthetic */ byte i3;
    public final Paint j3;
    public final /* synthetic */ g72 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u62(g72 g72Var, Context context, h8c h8cVar, byte b) {
        super(context, h8cVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = g72Var;
                super(context, h8cVar);
                this.j3 = new Paint();
                break;
            default:
                this.k3 = g72Var;
                this.j3 = new Paint();
                break;
        }
    }

    @Override // uo9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        g72 g72Var = this.k3;
        switch (b) {
            case 0:
                if (g72Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(l8c.v0(null, l8c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (g72Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(l8c.v0(null, l8c.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // uo9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
