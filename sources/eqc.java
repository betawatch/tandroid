// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class eqc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final noc e;
    public final RectF f;

    public eqc(Context context, noc nocVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = nocVar;
        nocVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, uxe.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, uxe.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        noc nocVar = this.e;
        nocVar.d(x, y);
        Paint paint = nocVar.l;
        int alpha = (this.d ? paint : nocVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : nocVar.b()).setAlpha(nr7.d4);
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), this.d ? paint : nocVar.b());
        if (!this.d) {
            paint = nocVar.b();
        }
        paint.setAlpha(alpha);
        if (nocVar.e) {
            int alpha2 = ((Paint) nocVar.d.a).getAlpha();
            ((Paint) nocVar.d.a).setAlpha(nr7.d4);
            canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), (Paint) nocVar.d.a);
            ((Paint) nocVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
