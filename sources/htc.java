// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class htc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final rrc e;
    public final RectF f;

    public htc(Context context, rrc rrcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = rrcVar;
        rrcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, b1f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, b1f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        rrc rrcVar = this.e;
        rrcVar.d(x, y);
        Paint paint = rrcVar.l;
        int alpha = (this.d ? paint : rrcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : rrcVar.b()).setAlpha(ru7.d4);
        canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), this.d ? paint : rrcVar.b());
        if (!this.d) {
            paint = rrcVar.b();
        }
        paint.setAlpha(alpha);
        if (rrcVar.e) {
            int alpha2 = ((Paint) rrcVar.d.a).getAlpha();
            ((Paint) rrcVar.d.a).setAlpha(ru7.d4);
            canvas.drawRoundRect(rectF, am.M(16.0f), am.M(16.0f), (Paint) rrcVar.d.a);
            ((Paint) rrcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
