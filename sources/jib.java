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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jib extends FrameLayout {
    public final krd a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final ip e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final go r;

    public jib(Context context, krd krdVar) {
        super(context);
        this.r = new go(this, 0L, 500L, d93.h);
        this.a = krdVar;
        Drawable e = w50.e(context, R.drawable.star_small_outline);
        this.b = e;
        qsd.x(this, e, ord.b5, krdVar, PorterDuff.Mode.SRC_IN);
        this.c = w50.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        g19.w(textView, 1, 15.0f);
        qsd.X(textView, ord.A6, krdVar);
        addView(textView, tzg.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.e = ipVar;
        ipVar.setTextSize(an.M(15.0f));
        qsd.U(ipVar, ord.t6, krdVar);
        ipVar.setGravity(qo6.a0 ? 3 : 5);
        addView(ipVar, tzg.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.r.f(false, this.n);
        float f2 = qo6.a0 ? -1.0f : 1.0f;
        float M = an.M(24.0f);
        float M2 = an.M(24.0f);
        float M3 = an.M(2.5f);
        float width = qo6.a0 ? (getWidth() - an.M(19.0f)) - M : an.M(19.0f);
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
            krd krdVar = this.a;
            Paint c = krdVar != null ? krdVar.c("paintDivider") : null;
            if (c == null) {
                c = ord.h0;
            }
            canvas.drawRect(qo6.a0 ? 0.0f : an.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (qo6.a0 ? an.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), TLObject.FLAG_30));
    }
}
