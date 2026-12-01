// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hqc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final roc e;
    public final RectF f;

    public hqc(Context context, roc rocVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = rocVar;
        rocVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, vxe.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, vxe.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        roc rocVar = this.e;
        rocVar.d(x, y);
        Paint paint = rocVar.l;
        int alpha = (this.d ? paint : rocVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : rocVar.b()).setAlpha(or7.d4);
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), this.d ? paint : rocVar.b());
        if (!this.d) {
            paint = rocVar.b();
        }
        paint.setAlpha(alpha);
        if (rocVar.e) {
            int alpha2 = ((Paint) rocVar.d.a).getAlpha();
            ((Paint) rocVar.d.a).setAlpha(or7.d4);
            canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), (Paint) rocVar.d.a);
            ((Paint) rocVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
