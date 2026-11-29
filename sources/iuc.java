// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class iuc extends do2 {
    public final /* synthetic */ kuc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iuc(kuc kucVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = kucVar;
    }

    @Override // do2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        kuc kucVar = this.M;
        FrameLayout.LayoutParams layoutParams = kucVar.Q;
        if (kucVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (kucVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, kucVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * kucVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = kucVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((kucVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                kucVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (kucVar.i0 == null) {
                    kucVar.i0 = new tuc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    kucVar.m();
                }
                Drawable drawable = this.c;
                kucVar.i0.setBounds(drawable.getBounds());
                tuc tucVar = kucVar.i0;
                tucVar.i = kucVar.g0.c;
                this.c = tucVar;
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
