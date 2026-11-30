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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jtc extends FrameLayout implements hqb {
    public final kqb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final lm f;
    public final Paint h;

    public jtc(Context context, CharSequence[] charSequenceArr, ak9 ak9Var, kqb kqbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = kqbVar;
        x0 x0Var = new x0(this, context, kqbVar);
        this.b = x0Var;
        this.f = new lm(new itc(this, (byte) 0), 420L, t43.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(gl.M(3.0f), gl.M(3.0f), gl.M(3.0f), gl.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(gl.M(12.0f), gl.M(6.0f), gl.M(12.0f), gl.M(6.0f));
            textView.setTypeface(gl.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new zd((Object) this, (Object) ak9Var, i, (byte) 20));
            g1f.a(textView);
            this.b.addView(textView, que.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, que.e(-2, -2, 17));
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
            int i2 = pqb.z6;
            kqb kqbVar = this.a;
            textView.setTextColor(en2.f(l, pqb.v0(i2, kqbVar), pqb.v0(pqb.Fi, kqbVar)));
            i++;
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.z6));
        hashSet.add(Integer.valueOf(pqb.Fi));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = gl.O(1.67f);
            float O2 = gl.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(pqb.v0(pqb.d6, this.a));
            RectF rectF = gl.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), paint);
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

    @Override // hqb
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : pqb.b0(gl.M(18.0f), pqb.v0(pqb.d6, this.a)));
    }
}
