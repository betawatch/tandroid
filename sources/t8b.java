// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t8b extends mf0 {
    public eza H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public t8b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = o40.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        t8b t8bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        eza ezaVar = this.H;
        if (ezaVar == null) {
            ezaVar = eza.e(this);
            this.H = ezaVar;
        }
        if (ezaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            t8bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, t8bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            t8bVar = this;
            canvas2 = canvas;
        }
        int width2 = t8bVar.getWidth();
        Drawable drawable = t8bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (t8bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + t8bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + t8bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        eza ezaVar = this.H;
        if (ezaVar != null) {
            ezaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // mf0, android.view.View
    public final void onDetachedFromWindow() {
        eza ezaVar = this.H;
        if (ezaVar != null) {
            ezaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
