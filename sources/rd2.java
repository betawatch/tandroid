// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rd2 extends wf0 {
    Path K;
    public final /* synthetic */ ssa L;
    public final /* synthetic */ sd2 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd2(sd2 sd2Var, Context context, ssa ssaVar) {
        super(context);
        this.M = sd2Var;
        this.L = ssaVar;
        this.K = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = pm.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = en2.p(-1, 82);
            ssa ssaVar = this.L;
            ssaVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            ssaVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            ssaVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
