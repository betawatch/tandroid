// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u1b extends wf0 {
    public rsa K;
    private Path L;
    public final RectF M;
    public final Drawable N;

    public u1b(Context context, Context context2) {
        super(context);
        this.L = new Path();
        this.M = new RectF();
        this.N = c50.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        u1b u1bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        rsa rsaVar = this.K;
        if (rsaVar == null) {
            rsaVar = rsa.e(this);
            this.K = rsaVar;
        }
        if (rsaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.M;
            rectF.set(0.0f, 0.0f, width, height);
            this.L.rewind();
            this.L.addRoundRect(rectF, pm.M(24.0f), pm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.L);
            u1bVar = this;
            canvas2 = canvas;
            this.K.c(canvas2, u1bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            u1bVar = this;
            canvas2 = canvas;
        }
        int width2 = u1bVar.getWidth();
        Drawable drawable = u1bVar.N;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (u1bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + u1bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + u1bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // wf0, android.view.View
    public final void onAttachedToWindow() {
        rsa rsaVar = this.K;
        if (rsaVar != null) {
            rsaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // wf0, android.view.View
    public final void onDetachedFromWindow() {
        rsa rsaVar = this.K;
        if (rsaVar != null) {
            rsaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
