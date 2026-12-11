// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class rzc extends wo2 {
    public final /* synthetic */ tzc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzc(tzc tzcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = tzcVar;
    }

    @Override // wo2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        tzc tzcVar = this.M;
        FrameLayout.LayoutParams layoutParams = tzcVar.Q;
        if (tzcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (tzcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, tzcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * tzcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = tzcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((tzcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                tzcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (tzcVar.i0 == null) {
                    tzcVar.i0 = new c0d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    tzcVar.m();
                }
                Drawable drawable = this.c;
                tzcVar.i0.setBounds(drawable.getBounds());
                c0d c0dVar = tzcVar.i0;
                c0dVar.i = tzcVar.g0.c;
                this.c = c0dVar;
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
