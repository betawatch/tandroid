// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ivc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final stc e;
    public final RectF f;

    public ivc(Context context, stc stcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = stcVar;
        stcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, h3f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, h3f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        stc stcVar = this.e;
        stcVar.d(x, y);
        Paint paint = stcVar.l;
        int alpha = (this.d ? paint : stcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : stcVar.b()).setAlpha(rv7.d4);
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), this.d ? paint : stcVar.b());
        if (!this.d) {
            paint = stcVar.b();
        }
        paint.setAlpha(alpha);
        if (stcVar.e) {
            int alpha2 = ((Paint) stcVar.d.a).getAlpha();
            ((Paint) stcVar.d.a).setAlpha(rv7.d4);
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), (Paint) stcVar.d.a);
            ((Paint) stcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
