// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hzc extends ro2 {
    public final /* synthetic */ jzc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hzc(jzc jzcVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = jzcVar;
    }

    @Override // ro2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        jzc jzcVar = this.M;
        FrameLayout.LayoutParams layoutParams = jzcVar.Q;
        if (jzcVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (jzcVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, jzcVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * jzcVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = jzcVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((jzcVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                jzcVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (jzcVar.i0 == null) {
                    jzcVar.i0 = new szc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    jzcVar.m();
                }
                Drawable drawable = this.c;
                jzcVar.i0.setBounds(drawable.getBounds());
                szc szcVar = jzcVar.i0;
                szcVar.i = jzcVar.g0.c;
                this.c = szcVar;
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
