// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class idd extends nr2 {
    public final /* synthetic */ kdd P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public idd(kdd kddVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = kddVar;
    }

    @Override // nr2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        kdd kddVar = this.P;
        FrameLayout.LayoutParams layoutParams = kddVar.U;
        if (kddVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (kddVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, kddVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * kddVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = kddVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((kddVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                kddVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (kddVar.m0 == null) {
                    kddVar.m0 = new tdd(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    kddVar.n();
                }
                Drawable drawable = this.c;
                kddVar.m0.setBounds(drawable.getBounds());
                tdd tddVar = kddVar.m0;
                tddVar.i = kddVar.k0.c;
                this.c = tddVar;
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
