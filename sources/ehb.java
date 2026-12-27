// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ehb extends vg0 {
    public r7b K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public ehb(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = w50.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ehb ehbVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        r7b r7bVar = this.K;
        if (r7bVar == null) {
            r7bVar = r7b.e(this);
            this.K = r7bVar;
        }
        if (r7bVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, width, height);
            this.L.rewind();
            this.L.addRoundRect(rectF, an.M(24.0f), an.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            ehbVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, ehbVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            ehbVar = this;
            canvas2 = canvas;
        }
        int width2 = ehbVar.getWidth();
        Drawable drawable = ehbVar.N;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (ehbVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + ehbVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + ehbVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // vg0, android.view.View
    public final void onAttachedToWindow() {
        r7b r7bVar = this.K;
        if (r7bVar != null) {
            r7bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // vg0, android.view.View
    public final void onDetachedFromWindow() {
        r7b r7bVar = this.K;
        if (r7bVar != null) {
            r7bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
