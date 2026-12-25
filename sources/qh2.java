// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qh2 extends yg0 {
    Path K;
    public final /* synthetic */ z7b L;
    public final /* synthetic */ rh2 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh2(rh2 rh2Var, Context context, z7b z7bVar) {
        super(context);
        this.M = rh2Var;
        this.L = z7bVar;
        this.K = new Path();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.M.h) {
            this.K.rewind();
            RectF rectF = cn.P;
            ImageReceiver imageReceiver = this.a;
            rectF.set(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), this.a.w());
            this.K.addRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.K);
            int p = mr2.p(-1, 82);
            z7b z7bVar = this.L;
            z7bVar.h(p);
            ImageReceiver imageReceiver2 = this.a;
            z7bVar.setBounds((int) imageReceiver2.O0, (int) imageReceiver2.P0, (int) imageReceiver2.v(), (int) this.a.w());
            z7bVar.draw(canvas);
            invalidate();
            canvas.restore();
        }
    }
}
