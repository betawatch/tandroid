// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mf2 extends mf0 {
    Path H;
    public final /* synthetic */ zya I;
    public final /* synthetic */ nf2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf2(nf2 nf2Var, Context context, zya zyaVar) {
        super(context);
        this.J = nf2Var;
        this.I = zyaVar;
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
            zya zyaVar = this.I;
            zyaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            zyaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            zyaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
