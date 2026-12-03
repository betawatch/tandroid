// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ixc extends mo2 {
    public final /* synthetic */ kxc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ixc(kxc kxcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = kxcVar;
    }

    @Override // mo2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        kxc kxcVar = this.M;
        FrameLayout.LayoutParams layoutParams = kxcVar.Q;
        if (kxcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (kxcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, kxcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * kxcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = kxcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((kxcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                kxcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (kxcVar.i0 == null) {
                    kxcVar.i0 = new txc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    kxcVar.m();
                }
                Drawable drawable = this.c;
                kxcVar.i0.setBounds(drawable.getBounds());
                txc txcVar = kxcVar.i0;
                txcVar.i = kxcVar.g0.c;
                this.c = txcVar;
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
