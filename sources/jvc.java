// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class jvc extends gn2 {
    public final /* synthetic */ lvc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jvc(lvc lvcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = lvcVar;
    }

    @Override // gn2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        lvc lvcVar = this.M;
        FrameLayout.LayoutParams layoutParams = lvcVar.Q;
        if (lvcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (lvcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, lvcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * lvcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = lvcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((lvcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                lvcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (lvcVar.i0 == null) {
                    lvcVar.i0 = new uvc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    lvcVar.m();
                }
                Drawable drawable = this.c;
                lvcVar.i0.setBounds(drawable.getBounds());
                uvc uvcVar = lvcVar.i0;
                uvcVar.i = lvcVar.g0.c;
                this.c = uvcVar;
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
