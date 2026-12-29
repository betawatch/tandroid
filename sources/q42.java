// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class q42 extends ch9 {
    public final /* synthetic */ byte i3;
    public final Paint j3;
    public final /* synthetic */ c52 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q42(c52 c52Var, Context context, ule uleVar, byte b) {
        super(context, uleVar);
        this.i3 = b;
        switch (b) {
            case 1:
                this.k3 = c52Var;
                super(context, uleVar);
                this.j3 = new Paint();
                break;
            default:
                this.k3 = c52Var;
                this.j3 = new Paint();
                break;
        }
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.i3;
        Paint paint = this.j3;
        float f = 2.1474836E9f;
        c52 c52Var = this.k3;
        switch (b) {
            case 0:
                if (c52Var.M == 2 && getChildCount() > 0) {
                    for (int i = 0; i < getChildCount(); i++) {
                        if (getChildAt(i).getY() < f) {
                            f = getChildAt(i).getY();
                        }
                    }
                    paint.setColor(yle.v0(null, yle.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
            default:
                if (c52Var.M == 1 && getChildCount() > 0) {
                    for (int i2 = 0; i2 < getChildCount(); i2++) {
                        if (getChildAt(i2).getY() < f) {
                            f = getChildAt(i2).getY();
                        }
                    }
                    paint.setColor(yle.v0(null, yle.b5, false));
                }
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // ch9, androidx.recyclerview.widget.RecyclerView, android.view.View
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
