// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mf2 extends mf0 {
    Path H;
    public final /* synthetic */ dza I;
    public final /* synthetic */ nf2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf2(nf2 nf2Var, Context context, dza dzaVar) {
        super(context);
        this.J = nf2Var;
        this.I = dzaVar;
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
            int o = hp2.o(-1, 82);
            dza dzaVar = this.I;
            dzaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            dzaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            dzaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
