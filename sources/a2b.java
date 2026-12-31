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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a2b extends FrameLayout {
    public final wue a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final xo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final un r;

    public a2b(Context context, wue wueVar) {
        super(context);
        this.r = new un(this, 0L, 500L, t43.h);
        this.a = wueVar;
        Drawable e = c50.e(context, R.drawable.star_small_outline);
        this.b = e;
        bwe.x(this, e, ave.b5, wueVar, PorterDuff.Mode.SRC_IN);
        this.c = c50.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        qp8.w(textView, 1, 15.0f);
        bwe.X(textView, ave.A6, wueVar);
        addView(textView, g2i.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        xo xoVar = new xo(context, false, false, false);
        this.e = xoVar;
        xoVar.setTextSize(pm.M(15.0f));
        bwe.U(xoVar, ave.t6, wueVar);
        xoVar.setGravity(rf6.a0 ? 3 : 5);
        addView(xoVar, g2i.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.r.f(false, this.n);
        float f2 = rf6.a0 ? -1.0f : 1.0f;
        float M = pm.M(24.0f);
        float M2 = pm.M(24.0f);
        float M3 = pm.M(2.5f);
        float width = rf6.a0 ? (getWidth() - pm.M(19.0f)) - M : pm.M(19.0f);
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
            wue wueVar = this.a;
            Paint c = wueVar != null ? wueVar.c("paintDivider") : null;
            if (c == null) {
                c = ave.h0;
            }
            canvas.drawRect(rf6.a0 ? 0.0f : pm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (rf6.a0 ? pm.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(48.0f), TLObject.FLAG_30));
    }
}
