// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class aye extends hr2 {
    public final /* synthetic */ cye P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aye(cye cyeVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = cyeVar;
    }

    @Override // hr2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        cye cyeVar = this.P;
        FrameLayout.LayoutParams layoutParams = cyeVar.U;
        if (cyeVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (cyeVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, cyeVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * cyeVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = cyeVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((cyeVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                cyeVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (cyeVar.m0 == null) {
                    cyeVar.m0 = new lye(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    cyeVar.n();
                }
                Drawable drawable = this.c;
                cyeVar.m0.setBounds(drawable.getBounds());
                lye lyeVar = cyeVar.m0;
                lyeVar.i = cyeVar.k0.c;
                this.c = lyeVar;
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
