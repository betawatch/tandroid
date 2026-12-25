// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class a06 extends ReplacementSpan {
    public final Paint a;
    public final ImageReceiver b;
    public final float c;
    public float d;
    public final View e;
    public boolean f;
    public float h;
    public int n;

    public a06(float f, int i, View view) {
        ke keVar = new ke(this, (byte) 11);
        this.f = true;
        this.n = v28.d4;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.b = imageReceiver;
        imageReceiver.d = i;
        this.c = f;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(0.66f), 855638016);
        View view2 = this.e;
        if (view2 != view) {
            if (view2 != null) {
                view2.removeOnAttachStateChangeListener(keVar);
                if (this.e.isAttachedToWindow() && !view.isAttachedToWindow()) {
                    imageReceiver.J();
                }
            }
            View view3 = this.e;
            if ((view3 == null || !view3.isAttachedToWindow()) && view != null && view.isAttachedToWindow()) {
                imageReceiver.H();
            }
            this.e = view;
            imageReceiver.o0(view);
            if (view != null) {
                view.addOnAttachStateChangeListener(keVar);
            }
        }
    }

    public final void a(float f) {
        float M = cn.M(f);
        this.d = M;
        this.b.p0((int) M);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        boolean z = this.f;
        Paint paint2 = this.a;
        if (z && this.n != paint.getAlpha()) {
            int alpha = paint.getAlpha();
            this.n = alpha;
            paint2.setAlpha(alpha);
            paint2.setShadowLayer(cn.M(1.0f), 0.0f, cn.M(0.66f), d7c.q1(this.n / 255.0f, 855638016));
        }
        float f2 = this.h + f;
        float f3 = this.c;
        float M = (((i3 + i5) / 2.0f) + 0.0f) - (cn.M(f3) / 2.0f);
        if (this.f) {
            RectF rectF = cn.P;
            rectF.set(f2, M, cn.M(f3) + f2, cn.M(f3) + M);
            float f4 = this.d;
            canvas.drawRoundRect(rectF, f4, f4, paint2);
        }
        float M2 = cn.M(f3);
        float M3 = cn.M(f3);
        ImageReceiver imageReceiver = this.b;
        imageReceiver.h0(f2, M, M2, M3);
        imageReceiver.setAlpha(paint.getAlpha() / 255.0f);
        imageReceiver.g(canvas);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return cn.M(this.c);
    }
}
