// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class c0g extends jm2 {
    public final /* synthetic */ e0g P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0g(e0g e0gVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.P = e0gVar;
    }

    @Override // jm2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        e0g e0gVar = this.P;
        FrameLayout.LayoutParams layoutParams = e0gVar.U;
        if (e0gVar.n0) {
            return;
        }
        this.x = 1.0f;
        if (e0gVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, e0gVar.b0));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * e0gVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = e0gVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((e0gVar.R.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                e0gVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (e0gVar.m0 == null) {
                    e0gVar.m0 = new n0g(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    e0gVar.n();
                }
                Drawable drawable = this.c;
                e0gVar.m0.setBounds(drawable.getBounds());
                n0g n0gVar = e0gVar.m0;
                n0gVar.i = e0gVar.k0.c;
                this.c = n0gVar;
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
