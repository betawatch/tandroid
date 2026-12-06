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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ryc extends FrameLayout implements kvb {
    public final nvb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final zm f;
    public final Paint h;

    public ryc(Context context, CharSequence[] charSequenceArr, ax9 ax9Var, nvb nvbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = nvbVar;
        x0 x0Var = new x0(this, context, nvbVar);
        this.b = x0Var;
        this.f = new zm(new qyc(this, (byte) 0), 420L, n63.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(ul.M(3.0f), ul.M(3.0f), ul.M(3.0f), ul.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(ul.M(12.0f), ul.M(6.0f), ul.M(12.0f), ul.M(6.0f));
            textView.setTypeface(ul.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new oe((Object) this, (Object) ax9Var, i, (byte) 21));
            b7f.a(textView);
            this.b.addView(textView, n0f.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, n0f.e(-2, -2, 17));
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
            int i2 = svb.z6;
            nvb nvbVar = this.a;
            textView.setTextColor(qo2.f(l, svb.w0(i2, nvbVar), svb.w0(svb.Di, nvbVar)));
            i++;
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = ul.O(1.67f);
            float O2 = ul.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(svb.w0(svb.d6, this.a));
            RectF rectF = ul.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, ul.M(18.0f), ul.M(18.0f), paint);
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

    @Override // kvb
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : svb.b0(ul.M(18.0f), svb.w0(svb.d6, this.a)));
    }
}
