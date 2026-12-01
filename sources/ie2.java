// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ie2 extends ne0 {
    Path H;
    public final /* synthetic */ lua I;
    public final /* synthetic */ je2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie2(je2 je2Var, Context context, lua luaVar) {
        super(context);
        this.J = je2Var;
        this.I = luaVar;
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
            int o = yn2.o(-1, 82);
            lua luaVar = this.I;
            luaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            luaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            luaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
