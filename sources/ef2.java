// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ef2 extends lf0 {
    Path H;
    public final /* synthetic */ wxa I;
    public final /* synthetic */ ff2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef2(ff2 ff2Var, Context context, wxa wxaVar) {
        super(context);
        this.J = ff2Var;
        this.I = wxaVar;
        this.H = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = bm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = vo2.o(-1, 82);
            wxa wxaVar = this.I;
            wxaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            wxaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            wxaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
