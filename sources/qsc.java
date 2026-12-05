// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qsc extends FrameLayout {
    public String a;
    public final ImageView b;
    public final TextView c;
    public boolean d;
    public final brc e;
    public final RectF f;

    public qsc(Context context, brc brcVar, int i) {
        super(context);
        this.f = new RectF();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.e = brcVar;
        brcVar.a(this);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, j0f.d(24, 24.0f, 16, 8.0f, 2.0f, 8.0f, 2.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 14.0f);
        addView(textView, j0f.d(-2, -2.0f, 16, i != 0 ? 36.0f : 14.0f, 2.0f, 14.0f, 2.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f;
        rectF.set(0.0f, 0.0f, width, height);
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) getParent()).getY() + getY();
        brc brcVar = this.e;
        brcVar.d(x, y);
        Paint paint = brcVar.l;
        int alpha = (this.d ? paint : brcVar.b()).getAlpha();
        canvas.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), alpha, 31);
        (this.d ? paint : brcVar.b()).setAlpha(rt7.d4);
        canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), this.d ? paint : brcVar.b());
        if (!this.d) {
            paint = brcVar.b();
        }
        paint.setAlpha(alpha);
        if (brcVar.e) {
            int alpha2 = ((Paint) brcVar.d.a).getAlpha();
            ((Paint) brcVar.d.a).setAlpha(rt7.d4);
            canvas.drawRoundRect(rectF, pl.M(16.0f), pl.M(16.0f), (Paint) brcVar.d.a);
            ((Paint) brcVar.d.a).setAlpha(alpha2);
        }
        canvas.restore();
        super.dispatchDraw(canvas);
    }
}
