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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sgb extends FrameLayout {
    public final f6c a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final ko e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final hn r;

    public sgb(Context context, f6c f6cVar) {
        super(context);
        this.r = new hn(this, 0L, 500L, i83.h);
        this.a = f6cVar;
        Drawable e = y40.e(context, R.drawable.star_small_outline);
        this.b = e;
        m7c.x(this, e, j6c.b5, f6cVar, PorterDuff.Mode.SRC_IN);
        this.c = y40.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        wz8.w(textView, 1, 15.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        addView(textView, zdf.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        ko koVar = new ko(context, false, false, false);
        this.e = koVar;
        koVar.setTextSize(cm.M(15.0f));
        m7c.U(koVar, j6c.t6, f6cVar);
        koVar.setGravity(on6.a0 ? 3 : 5);
        addView(koVar, zdf.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        float f = on6.a0 ? -1.0f : 1.0f;
        float M = cm.M(24.0f);
        float M2 = cm.M(24.0f);
        float M3 = cm.M(2.5f);
        float width = on6.a0 ? (getWidth() - cm.M(19.0f)) - M : cm.M(19.0f);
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
            f6c f6cVar = this.a;
            Paint c = f6cVar != null ? f6cVar.c("paintDivider") : null;
            if (c == null) {
                c = j6c.h0;
            }
            canvas.drawRect(on6.a0 ? 0.0f : cm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? cm.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), TLObject.FLAG_30));
    }
}
