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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class o6b extends FrameLayout {
    public final nvb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final ao e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final zm r;

    public o6b(Context context, nvb nvbVar) {
        super(context);
        this.r = new zm(this, 0L, 500L, n63.h);
        this.a = nvbVar;
        Drawable e = f10.e(context, R.drawable.star_small_outline);
        this.b = e;
        qwb.x(this, e, svb.h5, nvbVar, PorterDuff.Mode.SRC_IN);
        this.c = f10.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        er8.v(textView, 1, 15.0f);
        qwb.X(textView, svb.G6, nvbVar);
        addView(textView, n0f.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        ao aoVar = new ao(context, false, false, false);
        this.e = aoVar;
        aoVar.setTextSize(ul.M(15.0f));
        qwb.U(aoVar, svb.z6, nvbVar);
        aoVar.setGravity(fg6.a0 ? 3 : 5);
        addView(aoVar, n0f.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        float f = fg6.a0 ? -1.0f : 1.0f;
        float M = ul.M(24.0f);
        float M2 = ul.M(24.0f);
        float M3 = ul.M(2.5f);
        float width = fg6.a0 ? (getWidth() - ul.M(19.0f)) - M : ul.M(19.0f);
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
            nvb nvbVar = this.a;
            Paint e2 = nvbVar != null ? nvbVar.e("paintDivider") : null;
            if (e2 == null) {
                e2 = svb.j0;
            }
            canvas.drawRect(fg6.a0 ? 0.0f : ul.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(22.0f) : 0), getMeasuredHeight(), e2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), TLObject.FLAG_30));
    }
}
