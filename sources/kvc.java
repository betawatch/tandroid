// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class kvc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final utc e;
    public final RectF f;

    public kvc(Context context, utc utcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = utcVar;
        utcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, j3f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, j3f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        utc utcVar = this.e;
        utcVar.d(x, y);
        Paint paint = utcVar.l;
        int alpha = (this.d ? paint : utcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : utcVar.b()).setAlpha(sv7.d4);
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), this.d ? paint : utcVar.b());
        if (!this.d) {
            paint = utcVar.b();
        }
        paint.setAlpha(alpha);
        if (utcVar.e) {
            int alpha2 = ((Paint) utcVar.d.a).getAlpha();
            ((Paint) utcVar.d.a).setAlpha(sv7.d4);
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), (Paint) utcVar.d.a);
            ((Paint) utcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
