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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class twc extends FrameLayout implements ptb {
    public final stb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final um f;
    public final Paint h;

    public twc(Context context, CharSequence[] charSequenceArr, bn9 bn9Var, stb stbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = stbVar;
        x0 x0Var = new x0(this, context, stbVar);
        this.b = x0Var;
        this.f = new um(new swc(this, (byte) 0), 420L, k63.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(pl.M(3.0f), pl.M(3.0f), pl.M(3.0f), pl.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(pl.M(12.0f), pl.M(6.0f), pl.M(12.0f), pl.M(6.0f));
            textView.setTypeface(pl.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new ie((Object) this, (Object) bn9Var, i, (byte) 21));
            d5f.a(textView);
            this.b.addView(textView, sye.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, sye.e(-2, -2, 17));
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
            int i2 = wtb.z6;
            stb stbVar = this.a;
            textView.setTextColor(mo2.f(l, wtb.v0(i2, stbVar), wtb.v0(wtb.Fi, stbVar)));
            i++;
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = pl.O(1.67f);
            float O2 = pl.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(wtb.v0(wtb.d6, this.a));
            RectF rectF = pl.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), paint);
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
        this.b.setBackground(this.e ? null : wtb.b0(pl.M(18.0f), wtb.v0(wtb.d6, this.a)));
    }
}
