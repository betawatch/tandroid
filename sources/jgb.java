// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class jgb extends FrameLayout {
    public final Paint a;
    public final um b;
    public final /* synthetic */ hvb c;
    public final /* synthetic */ mgb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgb(mgb mgbVar, Context context, hvb hvbVar) {
        super(context);
        this.d = mgbVar;
        this.c = hvbVar;
        this.a = new Paint(1);
        this.b = new um(this, 0L, 350L, j63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int v0 = lvb.v0(lvb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(v0);
        mgb mgbVar = this.d;
        float max = Math.max(0.0f, mgbVar.y0());
        boolean z = max < ((float) pl.m);
        um umVar = this.b;
        float T1 = pl.T1(max, 0.0f, umVar.d(z));
        RectF rectF = pl.P;
        rectF.set(mgbVar.s0, T1, getWidth() - mgbVar.s0, pl.M(14.0f) + getHeight());
        float M = (1.0f - umVar.c) * pl.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        mgbVar.m1.setTranslationY(Math.max(pl.M(8.0f) + pl.m, pl.M(14.0f) + T1));
        canvas.save();
        canvas.clipRect(mgbVar.s0, pl.M(14.0f) + pl.m, getWidth() - mgbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        mgb mgbVar = this.d;
        if (y >= mgbVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        mgbVar.dismiss();
        return true;
    }
}
