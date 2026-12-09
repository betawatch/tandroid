// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class nhb extends FrameLayout {
    public final Paint a;
    public final gn b;
    public final /* synthetic */ iwb c;
    public final /* synthetic */ qhb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nhb(qhb qhbVar, Context context, iwb iwbVar) {
        super(context);
        this.d = qhbVar;
        this.c = iwbVar;
        this.a = new Paint(1);
        this.b = new gn(this, 0L, 350L, t63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int w0 = nwb.w0(nwb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(w0);
        qhb qhbVar = this.d;
        float max = Math.max(0.0f, qhbVar.y0());
        boolean z = max < ((float) bm.m);
        gn gnVar = this.b;
        float U1 = bm.U1(max, 0.0f, gnVar.d(z));
        RectF rectF = bm.P;
        rectF.set(qhbVar.s0, U1, getWidth() - qhbVar.s0, bm.M(14.0f) + getHeight());
        float M = (1.0f - gnVar.c) * bm.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        qhbVar.m1.setTranslationY(Math.max(bm.M(8.0f) + bm.m, bm.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(qhbVar.s0, bm.M(14.0f) + bm.m, getWidth() - qhbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        qhb qhbVar = this.d;
        if (y >= qhbVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        qhbVar.dismiss();
        return true;
    }
}
