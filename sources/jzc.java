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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jzc extends FrameLayout implements fwb {
    public final iwb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final gn f;
    public final Paint h;

    public jzc(Context context, CharSequence[] charSequenceArr, xx9 xx9Var, iwb iwbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = iwbVar;
        x0 x0Var = new x0(this, context, iwbVar);
        this.b = x0Var;
        this.f = new gn(new izc(this, (byte) 0), 420L, t63.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new ue((Object) this, (Object) xx9Var, i, (byte) 21));
            w7f.a(textView);
            this.b.addView(textView, k1f.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, k1f.e(-2, -2, 17));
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
            int i2 = nwb.z6;
            iwb iwbVar = this.a;
            textView.setTextColor(vo2.f(l, nwb.w0(i2, iwbVar), nwb.w0(nwb.Di, iwbVar)));
            i++;
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = bm.O(1.67f);
            float O2 = bm.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(nwb.w0(nwb.d6, this.a));
            RectF rectF = bm.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), paint);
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

    @Override // fwb
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : nwb.b0(bm.M(18.0f), nwb.w0(nwb.d6, this.a)));
    }
}
