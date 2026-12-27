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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class khb extends FrameLayout {
    public final bqd a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final ip e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final go r;

    public khb(Context context, bqd bqdVar) {
        super(context);
        this.r = new go(this, 0L, 500L, c93.h);
        this.a = bqdVar;
        Drawable e = w50.e(context, R.drawable.star_small_outline);
        this.b = e;
        hrd.x(this, e, fqd.b5, bqdVar, PorterDuff.Mode.SRC_IN);
        this.c = w50.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        g09.w(textView, 1, 15.0f);
        hrd.X(textView, fqd.A6, bqdVar);
        addView(textView, hyg.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.e = ipVar;
        ipVar.setTextSize(an.M(15.0f));
        hrd.U(ipVar, fqd.t6, bqdVar);
        ipVar.setGravity(oo6.a0 ? 3 : 5);
        addView(ipVar, hyg.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.r.f(false, this.n);
        float f2 = oo6.a0 ? -1.0f : 1.0f;
        float M = an.M(24.0f);
        float M2 = an.M(24.0f);
        float M3 = an.M(2.5f);
        float width = oo6.a0 ? (getWidth() - an.M(19.0f)) - M : an.M(19.0f);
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
            bqd bqdVar = this.a;
            Paint c = bqdVar != null ? bqdVar.c("paintDivider") : null;
            if (c == null) {
                c = fqd.h0;
            }
            canvas.drawRect(oo6.a0 ? 0.0f : an.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? an.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }
}
