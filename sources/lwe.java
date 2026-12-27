// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lwe extends gr2 {
    public final /* synthetic */ nwe P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lwe(nwe nweVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = nweVar;
    }

    @Override // gr2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        nwe nweVar = this.P;
        FrameLayout.LayoutParams layoutParams = nweVar.U;
        if (nweVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (nweVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, nweVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * nweVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = nweVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((nweVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                nweVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (nweVar.m0 == null) {
                    nweVar.m0 = new wwe(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    nweVar.n();
                }
                Drawable drawable = this.c;
                nweVar.m0.setBounds(drawable.getBounds());
                wwe wweVar = nweVar.m0;
                wweVar.i = nweVar.k0.c;
                this.c = wweVar;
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
