// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class sab extends FrameLayout {
    public final k0c a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final jo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final gn r;

    public sab(Context context, k0c k0cVar) {
        super(context);
        this.r = new gn(this, 0L, 500L, a73.h);
        this.a = k0cVar;
        Drawable e = o40.e(context, R.drawable.star_small_outline);
        this.b = e;
        r1c.x(this, e, p0c.b5, k0cVar, PorterDuff.Mode.SRC_IN);
        this.c = o40.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        vu8.w(textView, 1, 15.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        addView(textView, o6f.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.e = joVar;
        joVar.setTextSize(bm.M(15.0f));
        r1c.U(joVar, p0c.t6, k0cVar);
        joVar.setGravity(wi6.a0 ? 3 : 5);
        addView(joVar, o6f.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.r.f(false, this.n);
        float f2 = wi6.a0 ? -1.0f : 1.0f;
        float M = bm.M(24.0f);
        float M2 = bm.M(24.0f);
        float M3 = bm.M(2.5f);
        float width = wi6.a0 ? (getWidth() - bm.M(19.0f)) - M : bm.M(19.0f);
        int ceil = (int) Math.ceil(f);
        while (true) {
            ceil--;
            if (ceil < 0) {
                break;
            }
            float i = Utilities.i(f - ceil, 1.0f, 0.0f);
            float f3 = (((ceil - 1) - (1.0f - i)) * M3 * f2) + width;
            float measuredHeight = (getMeasuredHeight() - M2) / 2.0f;
            int i2 = (int) f3;
            int i3 = (int) measuredHeight;
            int i4 = (int) (f3 + M);
            int i5 = (int) (measuredHeight + M2);
            Drawable drawable = this.b;
            drawable.setBounds(i2, i3, i4, i5);
            int i6 = (int) (i * 255.0f);
            drawable.setAlpha(i6);
            drawable.draw(canvas);
            Drawable drawable2 = this.c;
            drawable2.setBounds(i2, i3, i4, i5);
            drawable2.setAlpha(i6);
            drawable2.draw(canvas);
        }
        if (this.h) {
            k0c k0cVar = this.a;
            Paint c = k0cVar != null ? k0cVar.c("paintDivider") : null;
            if (c == null) {
                c = p0c.h0;
            }
            canvas.drawRect(wi6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (wi6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }
}
