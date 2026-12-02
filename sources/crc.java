// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class crc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final mpc e;
    public final RectF f;

    public crc(Context context, mpc mpcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = mpcVar;
        mpcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, tye.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, tye.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        mpc mpcVar = this.e;
        mpcVar.d(x, y);
        Paint paint = mpcVar.l;
        int alpha = (this.d ? paint : mpcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : mpcVar.b()).setAlpha(es7.d4);
        canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), this.d ? paint : mpcVar.b());
        if (!this.d) {
            paint = mpcVar.b();
        }
        paint.setAlpha(alpha);
        if (mpcVar.e) {
            int alpha2 = ((Paint) mpcVar.d.a).getAlpha();
            ((Paint) mpcVar.d.a).setAlpha(es7.d4);
            canvas.drawRoundRect(rectF, ol.M(16.0f), ol.M(16.0f), (Paint) mpcVar.d.a);
            ((Paint) mpcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
