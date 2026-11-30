// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class apc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final jnc e;
    public final RectF f;

    public apc(Context context, jnc jncVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = jncVar;
        jncVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, rwe.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, rwe.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        jnc jncVar = this.e;
        jncVar.d(x, y);
        Paint paint = jncVar.l;
        int alpha = (this.d ? paint : jncVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : jncVar.b()).setAlpha(lq7.d4);
        canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), this.d ? paint : jncVar.b());
        if (!this.d) {
            paint = jncVar.b();
        }
        paint.setAlpha(alpha);
        if (jncVar.e) {
            int alpha2 = ((Paint) jncVar.d.a).getAlpha();
            ((Paint) jncVar.d.a).setAlpha(lq7.d4);
            canvas.drawRoundRect(rectF, hl.M(16.0f), hl.M(16.0f), (Paint) jncVar.d.a);
            ((Paint) jncVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
