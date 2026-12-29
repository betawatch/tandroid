// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class gsf extends to2 {
    public final /* synthetic */ isf P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gsf(isf isfVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = isfVar;
    }

    @Override // to2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        isf isfVar = this.P;
        FrameLayout.LayoutParams layoutParams = isfVar.U;
        if (isfVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (isfVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, isfVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * isfVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = isfVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((isfVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                isfVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (isfVar.m0 == null) {
                    isfVar.m0 = new rsf(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    isfVar.n();
                }
                Drawable drawable = this.c;
                isfVar.m0.setBounds(drawable.getBounds());
                rsf rsfVar = isfVar.m0;
                rsfVar.i = isfVar.k0.c;
                this.c = rsfVar;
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
