// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class tsb extends FrameLayout {
    public final Paint a;
    public final go b;
    public final /* synthetic */ krd c;
    public final /* synthetic */ wsb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tsb(wsb wsbVar, Context context, krd krdVar) {
        super(context);
        this.d = wsbVar;
        this.c = krdVar;
        this.a = new Paint(1);
        this.b = new go(this, 0L, 350L, d93.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int u0 = ord.u0(ord.b5, this.c);
        Paint paint = this.a;
        paint.setColor(u0);
        wsb wsbVar = this.d;
        float max = Math.max(0.0f, wsbVar.z0());
        boolean z = max < ((float) an.m);
        go goVar = this.b;
        float V1 = an.V1(max, 0.0f, goVar.e(z));
        RectF rectF = an.P;
        rectF.set(wsbVar.v0, V1, getWidth() - wsbVar.v0, an.M(14.0f) + getHeight());
        float M = (1.0f - goVar.c) * an.M(14.0f);
        canvas.drawRoundRect(rectF, M, M, paint);
        wsbVar.p1.setTranslationY(Math.max(an.M(8.0f) + an.m, an.M(14.0f) + V1));
        canvas.save();
        canvas.clipRect(wsbVar.v0, an.M(14.0f) + an.m, getWidth() - wsbVar.v0, getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        wsb wsbVar = this.d;
        if (y >= wsbVar.z0()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        wsbVar.dismiss();
        return true;
    }
}
