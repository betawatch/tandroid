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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class v2b extends FrameLayout {
    public final trb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final in e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final mm r;

    public v2b(Context context, trb trbVar) {
        super(context);
        this.r = new mm(this, 0L, 500L, v43.h);
        this.a = trbVar;
        Drawable e = b00.e(context, R.drawable.star_small_outline);
        this.b = e;
        vsb.x(this, e, xrb.h5, trbVar, PorterDuff.Mode.SRC_IN);
        this.c = b00.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        tn8.v(textView, 1, 15.0f);
        vsb.X(textView, xrb.G6, trbVar);
        addView(textView, rwe.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        in inVar = new in(context, false, false, false);
        this.e = inVar;
        inVar.setTextSize(hl.M(15.0f));
        vsb.U(inVar, xrb.z6, trbVar);
        inVar.setGravity(xd6.a0 ? 3 : 5);
        addView(inVar, rwe.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        float f = xd6.a0 ? -1.0f : 1.0f;
        float M = hl.M(24.0f);
        float M2 = hl.M(24.0f);
        float M3 = hl.M(2.5f);
        float width = xd6.a0 ? (getWidth() - hl.M(19.0f)) - M : hl.M(19.0f);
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
            trb trbVar = this.a;
            Paint d = trbVar != null ? trbVar.d("paintDivider") : null;
            if (d == null) {
                d = xrb.j0;
            }
            canvas.drawRect(xd6.a0 ? 0.0f : hl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (xd6.a0 ? hl.M(22.0f) : 0), getMeasuredHeight(), d);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), TLObject.FLAG_30));
    }
}
