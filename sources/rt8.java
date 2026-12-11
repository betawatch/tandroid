// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class rt8 extends FrameLayout implements bwb {
    public static final /* synthetic */ int f = 0;
    public final lf0 a;
    public final qt8 b;
    public final Paint c;
    public boolean d;
    public final zc0 e;

    public rt8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new zc0((ewb) null);
        lf0 lf0Var = new lf0(getContext());
        this.a = lf0Var;
        lf0Var.setRoundRadius(am.M(f2));
        qt8 qt8Var = new qt8(context);
        TextPaint textPaint = new TextPaint(1);
        qt8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = jwb.a7;
        textPaint.setColor(jwb.x0(null, i, false));
        gp9.p(textPaint, am.M(11.5f));
        this.b = qt8Var;
        qt8Var.setAlpha(0.0f);
        addView(lf0Var, b1f.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(qt8Var, b1f.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(jwb.x0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - am.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            this.c.setColor(jwb.x0(null, jwb.a7, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
