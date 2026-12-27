// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ih2 extends vg0 {
    Path K;
    public final /* synthetic */ s7b L;
    public final /* synthetic */ jh2 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ih2(jh2 jh2Var, Context context, s7b s7bVar) {
        super(context);
        this.M = jh2Var;
        this.L = s7bVar;
        this.K = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = an.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, an.M(2.0f), an.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = fr2.p(-1, 82);
            s7b s7bVar = this.L;
            s7bVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            s7bVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            s7bVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
