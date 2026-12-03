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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s4b extends FrameLayout {
    public final rtb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final un e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final tm r;

    public s4b(Context context, rtb rtbVar) {
        super(context);
        this.r = new tm(this, 0L, 500L, j63.h);
        this.a = rtbVar;
        Drawable e = z00.e(context, R.drawable.star_small_outline);
        this.b = e;
        uub.x(this, e, wtb.h5, rtbVar, PorterDuff.Mode.SRC_IN);
        this.c = z00.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        np8.v(textView, 1, 15.0f);
        uub.X(textView, wtb.G6, rtbVar);
        addView(textView, sye.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        un unVar = new un(context, false, false, false);
        this.e = unVar;
        unVar.setTextSize(ol.M(15.0f));
        uub.U(unVar, wtb.z6, rtbVar);
        unVar.setGravity(of6.a0 ? 3 : 5);
        addView(unVar, sye.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        float f = of6.a0 ? -1.0f : 1.0f;
        float M = ol.M(24.0f);
        float M2 = ol.M(24.0f);
        float M3 = ol.M(2.5f);
        float width = of6.a0 ? (getWidth() - ol.M(19.0f)) - M : ol.M(19.0f);
        int ceil = (int) Math.ceil(e);
        while (true) {
            ceil--;
            if (ceil < 0) {
                break;
            }
            float i = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f2 = (((ceil - 1) - (1.0f - i)) * M3 * f) + width;
            float measuredHeight = (getMeasuredHeight() - M2) / 2.0f;
            int i2 = (int) f2;
            int i3 = (int) measuredHeight;
            int i4 = (int) (f2 + M);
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
            rtb rtbVar = this.a;
            Paint e2 = rtbVar != null ? rtbVar.e("paintDivider") : null;
            if (e2 == null) {
                e2 = wtb.j0;
            }
            canvas.drawRect(of6.a0 ? 0.0f : ol.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (of6.a0 ? ol.M(22.0f) : 0), getMeasuredHeight(), e2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
    }
}
