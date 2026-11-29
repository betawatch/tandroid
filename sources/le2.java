// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class le2 extends df0 {
    Path H;
    public final /* synthetic */ isa I;
    public final /* synthetic */ me2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public le2(me2 me2Var, Context context, isa isaVar) {
        super(context);
        this.J = me2Var;
        this.I = isaVar;
        this.H = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = hm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int p = co2.p(-1, 82);
            isa isaVar = this.I;
            isaVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            isaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            isaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
