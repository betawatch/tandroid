// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class j1b extends de0 {
    public yra H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public j1b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = b00.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        j1b j1bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        yra yraVar = this.H;
        if (yraVar == null) {
            yraVar = yra.e(this);
            this.H = yraVar;
        }
        if (yraVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, gl.M(24.0f), gl.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            j1bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, j1bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            j1bVar = this;
            canvas2 = canvas;
        }
        int width2 = j1bVar.getWidth();
        Drawable drawable = j1bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (j1bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + j1bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + j1bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // de0, android.view.View
    public final void onAttachedToWindow() {
        yra yraVar = this.H;
        if (yraVar != null) {
            yraVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // de0, android.view.View
    public final void onDetachedFromWindow() {
        yra yraVar = this.H;
        if (yraVar != null) {
            yraVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
