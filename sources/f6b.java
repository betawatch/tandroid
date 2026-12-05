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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f6b extends FrameLayout {
    public final hvb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final vn e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final um r;

    public f6b(Context context, hvb hvbVar) {
        super(context);
        this.r = new um(this, 0L, 500L, j63.h);
        this.a = hvbVar;
        Drawable e = a10.e(context, R.drawable.star_small_outline);
        this.b = e;
        jwb.x(this, e, lvb.h5, hvbVar, PorterDuff.Mode.SRC_IN);
        this.c = a10.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        xq8.v(textView, 1, 15.0f);
        jwb.X(textView, lvb.G6, hvbVar);
        addView(textView, j0f.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        vn vnVar = new vn(context, false, false, false);
        this.e = vnVar;
        vnVar.setTextSize(pl.M(15.0f));
        jwb.U(vnVar, lvb.z6, hvbVar);
        vnVar.setGravity(ag6.a0 ? 3 : 5);
        addView(vnVar, j0f.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        float f = ag6.a0 ? -1.0f : 1.0f;
        float M = pl.M(24.0f);
        float M2 = pl.M(24.0f);
        float M3 = pl.M(2.5f);
        float width = ag6.a0 ? (getWidth() - pl.M(19.0f)) - M : pl.M(19.0f);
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
            hvb hvbVar = this.a;
            Paint e2 = hvbVar != null ? hvbVar.e("paintDivider") : null;
            if (e2 == null) {
                e2 = lvb.j0;
            }
            canvas.drawRect(ag6.a0 ? 0.0f : pl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ag6.a0 ? pl.M(22.0f) : 0), getMeasuredHeight(), e2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), TLObject.FLAG_30));
    }
}
