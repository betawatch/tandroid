// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class i6b extends gf0 {
    public zwa H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public i6b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = f10.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        i6b i6bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        zwa zwaVar = this.H;
        if (zwaVar == null) {
            zwaVar = zwa.e(this);
            this.H = zwaVar;
        }
        if (zwaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, ul.M(24.0f), ul.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            i6bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, i6bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            i6bVar = this;
            canvas2 = canvas;
        }
        int width2 = i6bVar.getWidth();
        Drawable drawable = i6bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (i6bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + i6bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + i6bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // gf0, android.view.View
    public final void onAttachedToWindow() {
        zwa zwaVar = this.H;
        if (zwaVar != null) {
            zwaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // gf0, android.view.View
    public final void onDetachedFromWindow() {
        zwa zwaVar = this.H;
        if (zwaVar != null) {
            zwaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
