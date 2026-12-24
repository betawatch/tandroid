// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class d5d extends gp2 {
    public final /* synthetic */ f5d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5d(f5d f5dVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = f5dVar;
    }

    @Override // gp2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        f5d f5dVar = this.M;
        FrameLayout.LayoutParams layoutParams = f5dVar.R;
        if (f5dVar.k0) {
            return;
        }
        this.x = 1.0f;
        if (f5dVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, f5dVar.V));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * f5dVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = f5dVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((f5dVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                f5dVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (f5dVar.j0 == null) {
                    f5dVar.j0 = new o5d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    f5dVar.n();
                }
                Drawable drawable = this.c;
                f5dVar.j0.setBounds(drawable.getBounds());
                o5d o5dVar = f5dVar.j0;
                o5dVar.i = f5dVar.h0.c;
                this.c = o5dVar;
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
