// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class s1d extends ip2 {
    public final /* synthetic */ u1d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1d(u1d u1dVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = u1dVar;
    }

    @Override // ip2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        u1d u1dVar = this.M;
        FrameLayout.LayoutParams layoutParams = u1dVar.Q;
        if (u1dVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (u1dVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, u1dVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * u1dVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = u1dVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((u1dVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                u1dVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (u1dVar.i0 == null) {
                    u1dVar.i0 = new d2d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    u1dVar.m();
                }
                Drawable drawable = this.c;
                u1dVar.i0.setBounds(drawable.getBounds());
                d2d d2dVar = u1dVar.i0;
                d2dVar.i = u1dVar.g0.c;
                this.c = d2dVar;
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
