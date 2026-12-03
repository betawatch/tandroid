// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class m4b extends af0 {
    public dva H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public m4b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = z00.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        m4b m4bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        dva dvaVar = this.H;
        if (dvaVar == null) {
            dvaVar = dva.e(this);
            this.H = dvaVar;
        }
        if (dvaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, ol.M(24.0f), ol.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            m4bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, m4bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            m4bVar = this;
            canvas2 = canvas;
        }
        int width2 = m4bVar.getWidth();
        Drawable drawable = m4bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (m4bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + m4bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + m4bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // af0, android.view.View
    public final void onAttachedToWindow() {
        dva dvaVar = this.H;
        if (dvaVar != null) {
            dvaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // af0, android.view.View
    public final void onDetachedFromWindow() {
        dva dvaVar = this.H;
        if (dvaVar != null) {
            dvaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
