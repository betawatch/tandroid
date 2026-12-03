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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class twc extends FrameLayout implements ptb {
    public final stb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final tm f;
    public final Paint h;

    public twc(Context context, CharSequence[] charSequenceArr, bn9 bn9Var, stb stbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = stbVar;
        x0 x0Var = new x0(this, context, stbVar);
        this.b = x0Var;
        this.f = new tm(new swc(this, (byte) 0), 420L, j63.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(ol.M(3.0f), ol.M(3.0f), ol.M(3.0f), ol.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(ol.M(12.0f), ol.M(6.0f), ol.M(12.0f), ol.M(6.0f));
            textView.setTypeface(ol.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new he((Object) this, (Object) bn9Var, i, (byte) 21));
            e5f.a(textView);
            this.b.addView(textView, tye.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, tye.e(-2, -2, 17));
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
            int i2 = xtb.z6;
            stb stbVar = this.a;
            textView.setTextColor(lo2.f(l, xtb.v0(i2, stbVar), xtb.v0(xtb.Fi, stbVar)));
            i++;
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.z6));
        hashSet.add(Integer.valueOf(xtb.Fi));
        hashSet.add(Integer.valueOf(xtb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = ol.O(1.67f);
            float O2 = ol.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(xtb.v0(xtb.d6, this.a));
            RectF rectF = ol.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, ol.M(18.0f), ol.M(18.0f), paint);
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

    @Override // ptb
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : xtb.b0(ol.M(18.0f), xtb.v0(xtb.d6, this.a)));
    }
}
