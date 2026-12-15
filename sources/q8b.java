// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class q8b extends mf0 {
    public cza H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public q8b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = o40.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        q8b q8bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        cza czaVar = this.H;
        if (czaVar == null) {
            czaVar = cza.e(this);
            this.H = czaVar;
        }
        if (czaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            q8bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, q8bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            q8bVar = this;
            canvas2 = canvas;
        }
        int width2 = q8bVar.getWidth();
        Drawable drawable = q8bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (q8bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + q8bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + q8bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        cza czaVar = this.H;
        if (czaVar != null) {
            czaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // mf0, android.view.View
    public final void onDetachedFromWindow() {
        cza czaVar = this.H;
        if (czaVar != null) {
            czaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
