// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class nre extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final upe e;
    public final RectF f;

    public nre(Context context, upe upeVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = upeVar;
        upeVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, tzg.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, tzg.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        upe upeVar = this.e;
        upeVar.d(x, y);
        Paint paint = upeVar.l;
        int alpha = (this.d ? paint : upeVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : upeVar.b()).setAlpha(e38.d4);
        canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), this.d ? paint : upeVar.b());
        if (!this.d) {
            paint = upeVar.b();
        }
        paint.setAlpha(alpha);
        if (upeVar.e) {
            int alpha2 = ((Paint) upeVar.d.a).getAlpha();
            ((Paint) upeVar.d.a).setAlpha(e38.d4);
            canvas.drawRoundRect(rectF, an.M(16.0f), an.M(16.0f), (Paint) upeVar.d.a);
            ((Paint) upeVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
