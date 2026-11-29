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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v1b extends FrameLayout {
    public final wqb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final jo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final mn r;

    public v1b(Context context, wqb wqbVar) {
        super(context);
        this.r = new mn(this, 0L, 500L, r53.h);
        this.a = wqbVar;
        Drawable e = b10.e(context, R.drawable.star_small_outline);
        this.b = e;
        asb.x(this, e, brb.h5, wqbVar, PorterDuff.Mode.SRC_IN);
        this.c = b10.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        um8.v(textView, 1, 15.0f);
        asb.X(textView, brb.G6, wqbVar);
        addView(textView, dve.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.e = joVar;
        joVar.setTextSize(hm.L(15.0f));
        asb.U(joVar, brb.z6, wqbVar);
        joVar.setGravity(nd6.a0 ? 3 : 5);
        addView(joVar, dve.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        float f = nd6.a0 ? -1.0f : 1.0f;
        float L = hm.L(24.0f);
        float L2 = hm.L(24.0f);
        float L3 = hm.L(2.5f);
        float width = nd6.a0 ? (getWidth() - hm.L(19.0f)) - L : hm.L(19.0f);
        int ceil = (int) Math.ceil(e);
        while (true) {
            ceil--;
            if (ceil < 0) {
                break;
            }
            float i = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f2 = (((ceil - 1) - (1.0f - i)) * L3 * f) + width;
            float measuredHeight = (getMeasuredHeight() - L2) / 2.0f;
            int i2 = (int) f2;
            int i3 = (int) measuredHeight;
            int i4 = (int) (f2 + L);
            int i5 = (int) (measuredHeight + L2);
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
            wqb wqbVar = this.a;
            Paint d = wqbVar != null ? wqbVar.d("paintDivider") : null;
            if (d == null) {
                d = brb.j0;
            }
            canvas.drawRect(nd6.a0 ? 0.0f : hm.L(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(22.0f) : 0), getMeasuredHeight(), d);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), TLObject.FLAG_30));
    }
}
