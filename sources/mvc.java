// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mvc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final wtc e;
    public final RectF f;

    public mvc(Context context, wtc wtcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = wtcVar;
        wtcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, l3f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, l3f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        wtc wtcVar = this.e;
        wtcVar.d(x, y);
        Paint paint = wtcVar.l;
        int alpha = (this.d ? paint : wtcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : wtcVar.b()).setAlpha(uv7.d4);
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), this.d ? paint : wtcVar.b());
        if (!this.d) {
            paint = wtcVar.b();
        }
        paint.setAlpha(alpha);
        if (wtcVar.e) {
            int alpha2 = ((Paint) wtcVar.d.a).getAlpha();
            ((Paint) wtcVar.d.a).setAlpha(uv7.d4);
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), (Paint) wtcVar.d.a);
            ((Paint) wtcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
