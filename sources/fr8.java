// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.widget.FrameLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class fr8 extends FrameLayout implements ptb {
    public static final /* synthetic */ int f = 0;
    public final af0 a;
    public final er8 b;
    public final Paint c;
    public boolean d;
    public final oc0 e;

    public fr8(Context context, float f2) {
        super(context);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = true;
        this.e = new oc0((stb) null);
        af0 af0Var = new af0(getContext());
        this.a = af0Var;
        af0Var.setRoundRadius(ol.M(f2));
        er8 er8Var = new er8(context);
        TextPaint textPaint = new TextPaint(1);
        er8Var.a = textPaint;
        textPaint.setTextAlign(Paint.Align.CENTER);
        int i = xtb.a7;
        textPaint.setColor(xtb.w0(null, i, false));
        dn9.p(textPaint, ol.M(11.5f));
        this.b = er8Var;
        er8Var.setAlpha(0.0f);
        addView(af0Var, tye.d(-1, -1.0f, 0, 5.0f, 5.0f, 5.0f, 5.0f));
        addView(er8Var, tye.d(26, 26.0f, 85, 0.0f, 0.0f, 1.0f, 3.0f));
        paint.setColor(xtb.w0(null, i, false));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, (getMeasuredHeight() / 2.0f) - ol.M(2.0f), this.c);
        }
        super.dispatchDraw(canvas);
    }

    @Override // ptb
    public final void updateColors() {
        try {
            this.c.setColor(xtb.w0(null, xtb.a7, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
