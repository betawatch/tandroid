// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class mab extends mf0 {
    public c1b H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public mab(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = o40.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mab mabVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        c1b c1bVar = this.H;
        if (c1bVar == null) {
            c1bVar = c1b.e(this);
            this.H = c1bVar;
        }
        if (c1bVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            mabVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, mabVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            mabVar = this;
            canvas2 = canvas;
        }
        int width2 = mabVar.getWidth();
        Drawable drawable = mabVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (mabVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + mabVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + mabVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        c1b c1bVar = this.H;
        if (c1bVar != null) {
            c1bVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // mf0, android.view.View
    public final void onDetachedFromWindow() {
        c1b c1bVar = this.H;
        if (c1bVar != null) {
            c1bVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
