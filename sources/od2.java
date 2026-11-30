// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class od2 extends de0 {
    Path H;
    public final /* synthetic */ hta I;
    public final /* synthetic */ pd2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public od2(pd2 pd2Var, Context context, hta htaVar) {
        super(context);
        this.J = pd2Var;
        this.I = htaVar;
        this.H = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = hl.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, hl.M(2.0f), hl.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = fn2.o(-1, 82);
            hta htaVar = this.I;
            htaVar.i(o);
            ImageReceiver imageReceiver2 = this.a;
            htaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            htaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
