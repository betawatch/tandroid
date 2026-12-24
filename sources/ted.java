// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ted extends pr2 {
    public final /* synthetic */ ved P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ted(ved vedVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = vedVar;
    }

    @Override // pr2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        ved vedVar = this.P;
        FrameLayout.LayoutParams layoutParams = vedVar.U;
        if (vedVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (vedVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, vedVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * vedVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = vedVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((vedVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                vedVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (vedVar.m0 == null) {
                    vedVar.m0 = new efd(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    vedVar.n();
                }
                Drawable drawable = this.c;
                vedVar.m0.setBounds(drawable.getBounds());
                efd efdVar = vedVar.m0;
                efdVar.i = vedVar.k0.c;
                this.c = efdVar;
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
