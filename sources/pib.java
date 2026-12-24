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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class pib extends FrameLayout {
    public final h8c a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final kp e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final io r;

    public pib(Context context, h8c h8cVar) {
        super(context);
        this.r = new io(this, 0L, 500L, m93.h);
        this.a = h8cVar;
        Drawable e = y50.e(context, R.drawable.star_small_outline);
        this.b = e;
        n9c.x(this, e, l8c.b5, h8cVar, PorterDuff.Mode.SRC_IN);
        this.c = y50.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        j19.w(textView, 1, 15.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        addView(textView, mgf.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        kp kpVar = new kp(context, false, false, false);
        this.e = kpVar;
        kpVar.setTextSize(cn.M(15.0f));
        n9c.U(kpVar, l8c.t6, h8cVar);
        kpVar.setGravity(xo6.a0 ? 3 : 5);
        addView(kpVar, mgf.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.r.f(false, this.n);
        float f2 = xo6.a0 ? -1.0f : 1.0f;
        float M = cn.M(24.0f);
        float M2 = cn.M(24.0f);
        float M3 = cn.M(2.5f);
        float width = xo6.a0 ? (getWidth() - cn.M(19.0f)) - M : cn.M(19.0f);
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
            h8c h8cVar = this.a;
            Paint c = h8cVar != null ? h8cVar.c("paintDivider") : null;
            if (c == null) {
                c = l8c.h0;
            }
            canvas.drawRect(xo6.a0 ? 0.0f : cn.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xo6.a0 ? cn.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), TLObject.FLAG_30));
    }
}
