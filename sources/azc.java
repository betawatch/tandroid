// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class azc extends no2 {
    public final /* synthetic */ czc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public azc(czc czcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = czcVar;
    }

    @Override // no2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        czc czcVar = this.M;
        FrameLayout.LayoutParams layoutParams = czcVar.Q;
        if (czcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (czcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, czcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * czcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = czcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((czcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                czcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (czcVar.i0 == null) {
                    czcVar.i0 = new lzc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    czcVar.m();
                }
                Drawable drawable = this.c;
                czcVar.i0.setBounds(drawable.getBounds());
                lzc lzcVar = czcVar.i0;
                lzcVar.i = czcVar.g0.c;
                this.c = lzcVar;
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
