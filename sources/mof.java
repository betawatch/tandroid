// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class mof extends so2 {
    public final /* synthetic */ oof P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mof(oof oofVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = oofVar;
    }

    @Override // so2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        oof oofVar = this.P;
        FrameLayout.LayoutParams layoutParams = oofVar.U;
        if (oofVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (oofVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, oofVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * oofVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = oofVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((oofVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                oofVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (oofVar.m0 == null) {
                    oofVar.m0 = new xof(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    oofVar.n();
                }
                Drawable drawable = this.c;
                oofVar.m0.setBounds(drawable.getBounds());
                xof xofVar = oofVar.m0;
                xofVar.i = oofVar.k0.c;
                this.c = xofVar;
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
