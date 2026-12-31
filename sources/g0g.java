// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class g0g extends fn2 {
    public final /* synthetic */ i0g P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0g(i0g i0gVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = i0gVar;
    }

    @Override // fn2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        i0g i0gVar = this.P;
        FrameLayout.LayoutParams layoutParams = i0gVar.U;
        if (i0gVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (i0gVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, i0gVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * i0gVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = i0gVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((i0gVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                i0gVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (i0gVar.m0 == null) {
                    i0gVar.m0 = new r0g(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    i0gVar.n();
                }
                Drawable drawable = this.c;
                i0gVar.m0.setBounds(drawable.getBounds());
                r0g r0gVar = i0gVar.m0;
                r0gVar.i = i0gVar.k0.c;
                this.c = r0gVar;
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
