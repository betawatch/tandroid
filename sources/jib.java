// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jib extends yg0 {
    public x8b K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public jib(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = y50.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jib jibVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        x8b x8bVar = this.K;
        if (x8bVar == null) {
            x8bVar = x8b.e(this);
            this.K = x8bVar;
        }
        if (x8bVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, width, height);
            this.L.rewind();
            this.L.addRoundRect(rectF, cn.M(24.0f), cn.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            jibVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, jibVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            jibVar = this;
            canvas2 = canvas;
        }
        int width2 = jibVar.getWidth();
        Drawable drawable = jibVar.N;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (jibVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + jibVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + jibVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // yg0, android.view.View
    public final void onAttachedToWindow() {
        x8b x8bVar = this.K;
        if (x8bVar != null) {
            x8bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // yg0, android.view.View
    public final void onDetachedFromWindow() {
        x8b x8bVar = this.K;
        if (x8bVar != null) {
            x8bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
