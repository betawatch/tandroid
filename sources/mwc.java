// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class mwc extends zn2 {
    public final /* synthetic */ owc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mwc(owc owcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = owcVar;
    }

    @Override // zn2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        owc owcVar = this.M;
        FrameLayout.LayoutParams layoutParams = owcVar.Q;
        if (owcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (owcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, owcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * owcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = owcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((owcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                owcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (owcVar.i0 == null) {
                    owcVar.i0 = new xwc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    owcVar.m();
                }
                Drawable drawable = this.c;
                owcVar.i0.setBounds(drawable.getBounds());
                xwc xwcVar = owcVar.i0;
                xwcVar.i = owcVar.g0.c;
                this.c = xwcVar;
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
