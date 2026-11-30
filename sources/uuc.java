// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class uuc extends FrameLayout implements qrb {
    public final trb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final mm f;
    public final Paint h;

    public uuc(Context context, CharSequence[] charSequenceArr, hl9 hl9Var, trb trbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = trbVar;
        x0 x0Var = new x0(this, context, trbVar);
        this.b = x0Var;
        this.f = new mm(new tuc(this, (byte) 0), 420L, v43.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(6.0f));
            textView.setTypeface(hl.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new ae((Object) this, (Object) hl9Var, i, (byte) 20));
            c3f.a(textView);
            this.b.addView(textView, rwe.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, rwe.e(-2, -2, 17));
        updateColors();
    }

    public final void a() {
        int i = 0;
        float e = this.f.e(false, this.d);
        while (true) {
            TextView[] textViewArr = this.c;
            if (i >= textViewArr.length) {
                this.b.invalidate();
                return;
            }
            float l = Utilities.l(1.0f - Math.abs(e - i));
            TextView textView = textViewArr[i];
            int i2 = xrb.z6;
            trb trbVar = this.a;
            textView.setTextColor(fn2.f(l, xrb.v0(i2, trbVar), xrb.v0(xrb.Fi, trbVar)));
            i++;
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = hl.O(1.67f);
            float O2 = hl.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(xrb.v0(xrb.d6, this.a));
            RectF rectF = hl.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), paint);
        }
        return super.drawChild(canvas, view, j);
    }

    public void setSelected(int i) {
        if (this.d == i) {
            return;
        }
        this.d = i;
        a();
    }

    @Override // qrb
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : xrb.b0(hl.M(18.0f), xrb.v0(xrb.d6, this.a)));
    }
}
