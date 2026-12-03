// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class jxc extends no2 {
    public final /* synthetic */ lxc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jxc(lxc lxcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = lxcVar;
    }

    @Override // no2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        lxc lxcVar = this.M;
        FrameLayout.LayoutParams layoutParams = lxcVar.Q;
        if (lxcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (lxcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, lxcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * lxcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = lxcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((lxcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                lxcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (lxcVar.i0 == null) {
                    lxcVar.i0 = new uxc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    lxcVar.m();
                }
                Drawable drawable = this.c;
                lxcVar.i0.setBounds(drawable.getBounds());
                uxc uxcVar = lxcVar.i0;
                uxcVar.i = lxcVar.g0.c;
                this.c = uxcVar;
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
