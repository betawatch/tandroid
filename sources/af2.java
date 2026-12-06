// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class af2 extends gf0 {
    Path H;
    public final /* synthetic */ axa I;
    public final /* synthetic */ bf2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af2(bf2 bf2Var, Context context, axa axaVar) {
        super(context);
        this.J = bf2Var;
        this.I = axaVar;
        this.H = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.J.h) {
            this.H.rewind();
            RectF rectF = ul.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.L0, imageReceiver.M0, imageReceiver.w(), this.a.x());
            this.H.addRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.H);
            int o = qo2.o(-1, 82);
            axa axaVar = this.I;
            axaVar.h(o);
            ImageReceiver imageReceiver2 = this.a;
            axaVar.setBounds((int) imageReceiver2.L0, (int) imageReceiver2.M0, (int) imageReceiver2.w(), (int) this.a.x());
            axaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
