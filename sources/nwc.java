// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class nwc extends zn2 {
    public final /* synthetic */ pwc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nwc(pwc pwcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = pwcVar;
    }

    @Override // zn2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        pwc pwcVar = this.M;
        FrameLayout.LayoutParams layoutParams = pwcVar.Q;
        if (pwcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (pwcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, pwcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * pwcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = pwcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((pwcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                pwcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (pwcVar.i0 == null) {
                    pwcVar.i0 = new ywc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    pwcVar.m();
                }
                Drawable drawable = this.c;
                pwcVar.i0.setBounds(drawable.getBounds());
                ywc ywcVar = pwcVar.i0;
                ywcVar.i = pwcVar.g0.c;
                this.c = ywcVar;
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
