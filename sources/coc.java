// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class coc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final mmc e;
    public final RectF f;

    public coc(Context context, mmc mmcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = mmcVar;
        mmcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, dve.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, dve.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        mmc mmcVar = this.e;
        mmcVar.d(x, y);
        Paint paint = mmcVar.l;
        int alpha = (this.d ? paint : mmcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : mmcVar.b()).setAlpha(op7.d4);
        canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), this.d ? paint : mmcVar.b());
        if (!this.d) {
            paint = mmcVar.b();
        }
        paint.setAlpha(alpha);
        if (mmcVar.e) {
            int alpha2 = ((Paint) mmcVar.d.a).getAlpha();
            ((Paint) mmcVar.d.a).setAlpha(op7.d4);
            canvas.drawRoundRect(rectF, hm.L(16.0f), hm.L(16.0f), (Paint) mmcVar.d.a);
            ((Paint) mmcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
