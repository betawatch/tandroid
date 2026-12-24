// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u99 extends lc9 {
    public final Drawable U;
    public final Drawable V;
    public final z4c W;
    public z4c a0;
    public final Paint b0;
    private final Path c0;
    public float d0;
    public final DecimalFormat e0;

    public u99(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b0 = paint;
        Path path = new Path();
        this.c0 = path;
        this.e0 = new DecimalFormat("#,##0.#########", new DecimalFormatSymbols(Locale.US));
        this.U = y50.e(context, R.drawable.profile_balance_gram);
        this.V = y50.e(context, R.drawable.profile_balance_gram_color);
        this.W = new z4c(xo6.M0(2131744605, null).concat(":"), 11.0f, null);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(cn.O(1.16f));
        path.moveTo(0.0f, -cn.O(3.33f));
        path.lineTo(cn.O(3.16f), 0.0f);
        path.lineTo(0.0f, cn.O(3.33f));
        setBalance(0L);
    }

    @Override // lc9
    public final void b(Canvas canvas, float f) {
        float height = getHeight() / 2.0f;
        canvas.translate(0.0f, (-cn.M(20.0f)) * this.d0);
        float f2 = f * 0.85f;
        this.W.c(0.0f, height, f2, this.I, canvas);
        canvas.translate(this.W.j() + cn.M(4.0f), 0.0f);
        Drawable drawable = (this.J || this.K >= 0.8f) ? this.V : this.U;
        int M = cn.M(13.0f);
        int i = ((int) height) - (M / 2);
        drawable.setBounds(0, i, M, i + M);
        drawable.setAlpha((int) (255.0f * f));
        drawable.draw(canvas);
        canvas.translate(cn.M(2.0f) + M, 0.0f);
        this.a0.c(0.0f, height, f, this.I, canvas);
        canvas.translate(cn.O(4.8f) + this.a0.j(), height);
        int q1 = l8c.q1(f2, this.I);
        Paint paint = this.b0;
        paint.setColor(q1);
        canvas.drawPath(this.c0, paint);
    }

    @Override // lc9
    public final float c(float f) {
        z4c z4cVar = this.W;
        z4cVar.p = -1.0f;
        this.a0.p = -1.0f;
        float max = Math.max(0.0f, f - cn.M(43.0f));
        z4cVar.p = Math.max(0.0f, max - this.a0.j());
        this.a0.p = Math.max(0.0f, max - z4cVar.j());
        return this.a0.j() + z4cVar.j() + cn.M(27.0f);
    }

    public void setBalance(long j) {
        String format = this.e0.format(new BigDecimal(c.v(j, false)));
        this.a0 = new z4c(format, 11.0f, cn.o());
        setContentDescription(xo6.M0(2131744605, null) + ": " + format);
        invalidate();
    }

    public void setEjectProgress(float f) {
        if (this.d0 == f) {
            return;
        }
        this.d0 = f;
        invalidate();
    }
}
