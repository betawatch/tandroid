// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class fcd extends mq2 {
    public final /* synthetic */ hcd P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fcd(hcd hcdVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = hcdVar;
    }

    @Override // mq2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        hcd hcdVar = this.P;
        FrameLayout.LayoutParams layoutParams = hcdVar.U;
        if (hcdVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (hcdVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, hcdVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * hcdVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = hcdVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((hcdVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                hcdVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (hcdVar.m0 == null) {
                    hcdVar.m0 = new qcd(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    hcdVar.m();
                }
                Drawable drawable = this.c;
                hcdVar.m0.setBounds(drawable.getBounds());
                qcd qcdVar = hcdVar.m0;
                qcdVar.i = hcdVar.k0.c;
                this.c = qcdVar;
                this.d = false;
                this.x = 1.0f - max;
                super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                this.c = drawable;
                this.d = true;
            }
            this.x = max;
            if (max == 0.0f) {
                return;
            }
        }
        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
    }
}
