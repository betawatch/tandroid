// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class e7b extends lf0 {
    public vxa H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public e7b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = k10.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        e7b e7bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        vxa vxaVar = this.H;
        if (vxaVar == null) {
            vxaVar = vxa.e(this);
            this.H = vxaVar;
        }
        if (vxaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            e7bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, e7bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            e7bVar = this;
            canvas2 = canvas;
        }
        int width2 = e7bVar.getWidth();
        Drawable drawable = e7bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (e7bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + e7bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + e7bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // lf0, android.view.View
    public final void onAttachedToWindow() {
        vxa vxaVar = this.H;
        if (vxaVar != null) {
            vxaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // lf0, android.view.View
    public final void onDetachedFromWindow() {
        vxa vxaVar = this.H;
        if (vxaVar != null) {
            vxaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
