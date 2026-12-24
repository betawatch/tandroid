// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class tyc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final dxc e;
    public final RectF f;

    public tyc(Context context, dxc dxcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = dxcVar;
        dxcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, o6f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, o6f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        dxc dxcVar = this.e;
        dxcVar.d(x, y);
        Paint paint = dxcVar.l;
        int alpha = (this.d ? paint : dxcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : dxcVar.b()).setAlpha(xw7.d4);
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), this.d ? paint : dxcVar.b());
        if (!this.d) {
            paint = dxcVar.b();
        }
        paint.setAlpha(alpha);
        if (dxcVar.e) {
            int alpha2 = ((Paint) dxcVar.d.a).getAlpha();
            ((Paint) dxcVar.d.a).setAlpha(xw7.d4);
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), (Paint) dxcVar.d.a);
            ((Paint) dxcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
