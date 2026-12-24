// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e8d extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final o6d e;
    public final RectF f;

    public e8d(Context context, o6d o6dVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = o6dVar;
        o6dVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, mgf.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, mgf.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        o6d o6dVar = this.e;
        o6dVar.d(x, y);
        Paint paint = o6dVar.l;
        int alpha = (this.d ? paint : o6dVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : o6dVar.b()).setAlpha(j38.d4);
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), this.d ? paint : o6dVar.b());
        if (!this.d) {
            paint = o6dVar.b();
        }
        paint.setAlpha(alpha);
        if (o6dVar.e) {
            int alpha2 = ((Paint) o6dVar.d.a).getAlpha();
            ((Paint) o6dVar.d.a).setAlpha(j38.d4);
            canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), (Paint) o6dVar.d.a);
            ((Paint) o6dVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
