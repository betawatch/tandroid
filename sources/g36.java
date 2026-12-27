// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g36 extends l36 {
    public ImageReceiver a;
    public float b;
    public final /* synthetic */ s c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g36(s sVar, Context context) {
        super(context);
        this.c = sVar;
        setWillNotDraw(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        s sVar = this.c;
        me meVar = sVar.H;
        a5a a5aVar = sVar.y;
        e36 e36Var = sVar.I;
        super.dispatchDraw(canvas);
        if (this.a == null) {
            return;
        }
        float f = this.b;
        if (f < 1.0f) {
            this.b = Math.min(1.0f, f + 0.064f);
            invalidate();
        }
        canvas.save();
        canvas.translate(e36Var.getLeft() + meVar.getLeft() + a5aVar.getLeft(), e36Var.getTop() + meVar.getTop() + a5aVar.getTop());
        if (this.a.Q0 != e36Var.getWidth()) {
            float width = e36Var.getWidth() / this.a.Q0;
            canvas.scale(width, width);
        }
        ImageReceiver imageReceiver = this.a;
        canvas.translate(-imageReceiver.O0, -imageReceiver.P0);
        float alpha = this.a.getAlpha();
        this.a.setAlpha(this.b);
        this.a.g(canvas);
        this.a.setAlpha(alpha);
        canvas.restore();
    }

    @Override // l36
    public final void setImageReceiver(ImageReceiver imageReceiver) {
        if (this.a == null) {
            this.b = 0.0f;
        }
        this.a = imageReceiver;
        invalidate();
    }
}
