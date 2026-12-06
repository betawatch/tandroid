// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class sgb extends FrameLayout {
    public final Paint a;
    public final zm b;
    public final /* synthetic */ nvb c;
    public final /* synthetic */ vgb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sgb(vgb vgbVar, Context context, nvb nvbVar) {
        super(context);
        this.d = vgbVar;
        this.c = nvbVar;
        this.a = new Paint(1);
        this.b = new zm(this, 0L, 350L, n63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int w0 = svb.w0(svb.h5, this.c);
        Paint paint = this.a;
        paint.setColor(w0);
        vgb vgbVar = this.d;
        float max = Math.max(0.0f, vgbVar.y0());
        boolean z = max < ((float) ul.m);
        zm zmVar = this.b;
        float T1 = ul.T1(max, 0.0f, zmVar.d(z));
        RectF rectF = ul.P;
        rectF.set(vgbVar.s0, T1, getWidth() - vgbVar.s0, ul.M(14.0f) + getHeight());
        float M = (1.0f - zmVar.c) * ul.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        vgbVar.m1.setTranslationY(Math.max(ul.M(8.0f) + ul.m, ul.M(14.0f) + T1));
        canvas.save();
        canvas.clipRect(vgbVar.s0, ul.M(14.0f) + ul.m, getWidth() - vgbVar.s0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        vgb vgbVar = this.d;
        if (y >= vgbVar.y0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        vgbVar.dismiss();
        return true;
    }
}
