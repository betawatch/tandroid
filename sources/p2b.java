// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p2b extends de0 {
    public gta H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public p2b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = b00.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        p2b p2bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        gta gtaVar = this.H;
        if (gtaVar == null) {
            gtaVar = gta.e(this);
            this.H = gtaVar;
        }
        if (gtaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, hl.M(24.0f), hl.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            p2bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, p2bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            p2bVar = this;
            canvas2 = canvas;
        }
        int width2 = p2bVar.getWidth();
        Drawable drawable = p2bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (p2bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + p2bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + p2bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // de0, android.view.View
    public final void onAttachedToWindow() {
        gta gtaVar = this.H;
        if (gtaVar != null) {
            gtaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // de0, android.view.View
    public final void onDetachedFromWindow() {
        gta gtaVar = this.H;
        if (gtaVar != null) {
            gtaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
