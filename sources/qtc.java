// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qtc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final bsc e;
    public final RectF f;

    public qtc(Context context, bsc bscVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = bscVar;
        bscVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, k1f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, k1f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        bsc bscVar = this.e;
        bscVar.d(x, y);
        Paint paint = bscVar.l;
        int alpha = (this.d ? paint : bscVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : bscVar.b()).setAlpha(dv7.d4);
        canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), this.d ? paint : bscVar.b());
        if (!this.d) {
            paint = bscVar.b();
        }
        paint.setAlpha(alpha);
        if (bscVar.e) {
            int alpha2 = ((Paint) bscVar.d.a).getAlpha();
            ((Paint) bscVar.d.a).setAlpha(dv7.d4);
            canvas.drawRoundRect(rectF, bm.M(16.0f), bm.M(16.0f), (Paint) bscVar.d.a);
            ((Paint) bscVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
