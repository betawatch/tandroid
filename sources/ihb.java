// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ihb extends FrameLayout {
    public final Paint a;
    public final fn b;
    public final /* synthetic */ ewb c;
    public final /* synthetic */ lhb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ihb(lhb lhbVar, Context context, ewb ewbVar) {
        super(context);
        this.d = lhbVar;
        this.c = ewbVar;
        this.a = new Paint(1);
        this.b = new fn(this, 0L, 350L, r63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int w0 = jwb.w0(jwb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(w0);
        lhb lhbVar = this.d;
        float max = Math.max(0.0f, lhbVar.y0());
        boolean z = max < ((float) am.m);
        fn fnVar = this.b;
        float U1 = am.U1(max, 0.0f, fnVar.d(z));
        RectF rectF = am.P;
        rectF.set(lhbVar.s0, U1, getWidth() - lhbVar.s0, am.M(14.0f) + getHeight());
        float M = (1.0f - fnVar.c) * am.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        lhbVar.m1.setTranslationY(Math.max(am.M(8.0f) + am.m, am.M(14.0f) + U1));
        canvas.save();
        canvas.clipRect(lhbVar.s0, am.M(14.0f) + am.m, getWidth() - lhbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        lhb lhbVar = this.d;
        if (y >= lhbVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        lhbVar.dismiss();
        return true;
    }
}
