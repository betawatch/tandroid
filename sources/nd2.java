// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nd2 extends de0 {
    Path H;
    public final /* synthetic */ zra I;
    public final /* synthetic */ od2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd2(od2 od2Var, Context context, zra zraVar) {
        super(context);
        this.J = od2Var;
        this.I = zraVar;
        this.H = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = gl.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = en2.o(-1, 82);
            zra zraVar = this.I;
            zraVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            zraVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            zraVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
