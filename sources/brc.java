// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class brc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final lpc e;
    public final RectF f;

    public brc(Context context, lpc lpcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = lpcVar;
        lpcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, sye.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, sye.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        lpc lpcVar = this.e;
        lpcVar.d(x, y);
        Paint paint = lpcVar.l;
        int alpha = (this.d ? paint : lpcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : lpcVar.b()).setAlpha(ds7.d4);
        canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), this.d ? paint : lpcVar.b());
        if (!this.d) {
            paint = lpcVar.b();
        }
        paint.setAlpha(alpha);
        if (lpcVar.e) {
            int alpha2 = ((Paint) lpcVar.d.a).getAlpha();
            ((Paint) lpcVar.d.a).setAlpha(ds7.d4);
            canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), (Paint) lpcVar.d.a);
            ((Paint) lpcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
