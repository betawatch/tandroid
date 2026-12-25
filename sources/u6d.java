// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u6d extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final d5d e;
    public final RectF f;

    public u6d(Context context, d5d d5dVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = d5dVar;
        d5dVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, eff.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, eff.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        d5d d5dVar = this.e;
        d5dVar.d(x, y);
        Paint paint = d5dVar.l;
        int alpha = (this.d ? paint : d5dVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : d5dVar.b()).setAlpha(v28.d4);
        canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), this.d ? paint : d5dVar.b());
        if (!this.d) {
            paint = d5dVar.b();
        }
        paint.setAlpha(alpha);
        if (d5dVar.e) {
            int alpha2 = ((Paint) d5dVar.d.a).getAlpha();
            ((Paint) d5dVar.d.a).setAlpha(v28.d4);
            canvas.drawRoundRect(rectF, cn.M(16.0f), cn.M(16.0f), (Paint) d5dVar.d.a);
            ((Paint) d5dVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
