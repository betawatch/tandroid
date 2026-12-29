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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qrf extends FrameLayout implements rle {
    public final ule a;
    public final w0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final sn f;
    public final Paint h;

    public qrf(Context context, CharSequence[] charSequenceArr, nof nofVar, ule uleVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = uleVar;
        w0 w0Var = new w0(this, context, uleVar);
        this.b = w0Var;
        this.f = new sn(new prf(this, (byte) 0), 420L, i63.h);
        w0Var.setOrientation(0);
        w0Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(6.0f));
            textView.setTypeface(nm.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new yf((Object) this, (Object) nofVar, i, (byte) 21));
            u0i.a(textView);
            this.b.addView(textView, euh.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, euh.e(-2, -2, 17));
        updateColors();
    }

    public final void a() {
        int i = 0;
        float f = this.f.f(false, this.d);
        while (true) {
            TextView[] textViewArr = this.c;
            if (i >= textViewArr.length) {
                this.b.invalidate();
                return;
            }
            float l = Utilities.l(1.0f - Math.abs(f - i));
            TextView textView = textViewArr[i];
            int i2 = yle.t6;
            ule uleVar = this.a;
            textView.setTextColor(so2.f(l, yle.u0(i2, uleVar), yle.u0(yle.xi, uleVar)));
            i++;
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w0 w0Var;
        if (this.e && view == (w0Var = this.b)) {
            float O = nm.O(1.67f);
            float O2 = nm.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(yle.u0(yle.X5, this.a));
            RectF rectF = nm.P;
            rectF.set(w0Var.getX(), w0Var.getY(), w0Var.getX() + w0Var.getWidth(), w0Var.getY() + w0Var.getHeight());
            canvas.drawRoundRect(rectF, nm.M(18.0f), nm.M(18.0f), paint);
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

    @Override // rle
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : yle.Z(nm.M(18.0f), yle.u0(yle.X5, this.a)));
    }
}
