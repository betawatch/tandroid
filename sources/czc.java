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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class czc extends FrameLayout implements bwb {
    public final ewb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final fn f;
    public final Paint h;

    public czc(Context context, CharSequence[] charSequenceArr, ox9 ox9Var, ewb ewbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = ewbVar;
        x0 x0Var = new x0(this, context, ewbVar);
        this.b = x0Var;
        this.f = new fn(new bzc(this, (byte) 0), 420L, r63.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(am.M(3.0f), am.M(3.0f), am.M(3.0f), am.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(am.M(12.0f), am.M(6.0f), am.M(12.0f), am.M(6.0f));
            textView.setTypeface(am.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new te((Object) this, (Object) ox9Var, i, (byte) 21));
            n7f.a(textView);
            this.b.addView(textView, b1f.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, b1f.e(-2, -2, 17));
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
            int i2 = jwb.z6;
            ewb ewbVar = this.a;
            textView.setTextColor(vo2.f(l, jwb.w0(i2, ewbVar), jwb.w0(jwb.Di, ewbVar)));
            i++;
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.z6));
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = am.O(1.67f);
            float O2 = am.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(jwb.w0(jwb.d6, this.a));
            RectF rectF = am.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, am.M(18.0f), am.M(18.0f), paint);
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

    @Override // bwb
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : jwb.b0(am.M(18.0f), jwb.w0(jwb.d6, this.a)));
    }
}
