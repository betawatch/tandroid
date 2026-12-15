// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class m8b extends mf0 {
    public yya H;
    private Path I;
    public final RectF J;
    public final Drawable K;

    public m8b(Context context, Context context2) {
        super(context);
        this.I = new Path();
        this.J = new RectF();
        this.K = o40.e(context2, R.drawable.large_locked_post);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        m8b m8bVar;
        Canvas canvas2;
        super.dispatchDraw(canvas);
        yya yyaVar = this.H;
        if (yyaVar == null) {
            yyaVar = yya.e(this);
            this.H = yyaVar;
        }
        if (yyaVar != null) {
            float width = getWidth();
            float height = getHeight();
            RectF rectF = this.J;
            rectF.set(0.0f, 0.0f, width, height);
            this.I.rewind();
            this.I.addRoundRect(rectF, bm.M(24.0f), bm.M(24.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.I);
            m8bVar = this;
            canvas2 = canvas;
            this.H.c(canvas2, m8bVar, getWidth(), getHeight(), 1.0f, false);
            canvas2.restore();
        } else {
            m8bVar = this;
            canvas2 = canvas;
        }
        int width2 = m8bVar.getWidth();
        Drawable drawable = m8bVar.K;
        drawable.setBounds((width2 - drawable.getIntrinsicWidth()) / 2, (m8bVar.getHeight() - drawable.getIntrinsicHeight()) / 2, (drawable.getIntrinsicWidth() + m8bVar.getWidth()) / 2, (drawable.getIntrinsicHeight() + m8bVar.getHeight()) / 2);
        drawable.draw(canvas2);
    }

    @Override // mf0, android.view.View
    public final void onAttachedToWindow() {
        yya yyaVar = this.H;
        if (yyaVar != null) {
            yyaVar.a(this);
        }
        super.onAttachedToWindow();
    }

    @Override // mf0, android.view.View
    public final void onDetachedFromWindow() {
        yya yyaVar = this.H;
        if (yyaVar != null) {
            yyaVar.b(this);
        }
        super.onDetachedFromWindow();
    }
}
