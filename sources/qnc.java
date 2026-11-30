// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class qnc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final bmc e;
    public final RectF f;

    public qnc(Context context, bmc bmcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = bmcVar;
        bmcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, que.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, que.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        bmc bmcVar = this.e;
        bmcVar.d(x, y);
        Paint paint = bmcVar.l;
        int alpha = (this.d ? paint : bmcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : bmcVar.b()).setAlpha(ep7.d4);
        canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), this.d ? paint : bmcVar.b());
        if (!this.d) {
            paint = bmcVar.b();
        }
        paint.setAlpha(alpha);
        if (bmcVar.e) {
            int alpha2 = ((Paint) bmcVar.d.a).getAlpha();
            ((Paint) bmcVar.d.a).setAlpha(ep7.d4);
            canvas.drawRoundRect(rectF, gl.M(16.0f), gl.M(16.0f), (Paint) bmcVar.d.a);
            ((Paint) bmcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
