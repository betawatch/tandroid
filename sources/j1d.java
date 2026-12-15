// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class j1d extends ip2 {
    public final /* synthetic */ l1d M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1d(l1d l1dVar) {
        super(R.drawable.wallet_gram_large, 0);
        this.M = l1dVar;
    }

    @Override // ip2, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        l1d l1dVar = this.M;
        FrameLayout.LayoutParams layoutParams = l1dVar.Q;
        if (l1dVar.j0) {
            return;
        }
        this.x = 1.0f;
        if (l1dVar.a) {
            float max = Math.max(0.0f, Math.min(1.0f, l1dVar.U));
            if (max == 0.0f) {
                float intrinsicWidth = this.c.getIntrinsicWidth() * l1dVar.b;
                float intrinsicHeight = this.c.getIntrinsicHeight();
                float f2 = l1dVar.b;
                float f3 = intrinsicHeight * f2;
                float f4 = (f2 * f) + layoutParams.leftMargin;
                float height = ((l1dVar.O.getHeight() / 2.0f) - (f3 / 2.0f)) + layoutParams.topMargin;
                l1dVar.f.set(f4, height, intrinsicWidth + f4, f3 + height);
            }
            if (max < 1.0f) {
                if (l1dVar.i0 == null) {
                    l1dVar.i0 = new u1d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                    l1dVar.m();
                }
                Drawable drawable = this.c;
                l1dVar.i0.setBounds(drawable.getBounds());
                u1d u1dVar = l1dVar.i0;
                u1dVar.i = l1dVar.g0.c;
                this.c = u1dVar;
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
