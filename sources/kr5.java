// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kr5 extends ReplacementSpan {
    public final Paint a;
    public final ImageReceiver b;
    public final float c;
    public float d;
    public final View e;
    public boolean f;
    public float h;
    public int n;

    public kr5(float f, int i, View view) {
        ed edVar = new ed(this, (byte) 11);
        this.f = true;
        this.n = ds7.d4;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.b = imageReceiver;
        imageReceiver.d = i;
        this.c = f;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setShadowLayer(ol.M(1.0f), 0.0f, ol.M(0.66f), 855638016);
        View view2 = this.e;
        if (view2 != view) {
            if (view2 != null) {
                view2.removeOnAttachStateChangeListener(edVar);
                if (this.e.isAttachedToWindow() && !view.isAttachedToWindow()) {
                    imageReceiver.K();
                }
            }
            View view3 = this.e;
            if ((view3 == null || !view3.isAttachedToWindow()) && view != null && view.isAttachedToWindow()) {
                imageReceiver.I();
            }
            this.e = view;
            imageReceiver.p0(view);
            if (view != null) {
                view.addOnAttachStateChangeListener(edVar);
            }
        }
    }

    public final void a(float f) {
        float M = ol.M(f);
        this.d = M;
        this.b.q0((int) M);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        boolean z = this.f;
        Paint paint2 = this.a;
        if (z && this.n != paint.getAlpha()) {
            int alpha = paint.getAlpha();
            this.n = alpha;
            paint2.setAlpha(alpha);
            paint2.setShadowLayer(ol.M(1.0f), 0.0f, ol.M(0.66f), wtb.p1(this.n / 255.0f, 855638016));
        }
        float f2 = this.h + f;
        float f3 = this.c;
        float M = (((i3 + i5) / 2.0f) + 0.0f) - (ol.M(f3) / 2.0f);
        if (this.f) {
            RectF rectF = ol.P;
            rectF.set(f2, M, ol.M(f3) + f2, ol.M(f3) + M);
            float f4 = this.d;
            canvas.drawRoundRect(rectF, f4, f4, paint2);
        }
        float M2 = ol.M(f3);
        float M3 = ol.M(f3);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.i0(f2, M, M2, M3);
        imageReceiver.setAlpha(paint.getAlpha() / 255.0f);
        imageReceiver.h(canvas, null);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return ol.M(this.c);
    }
}
