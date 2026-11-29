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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ttc extends FrameLayout implements tqb {
    public final wqb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final mn f;
    public final Paint h;

    public ttc(Context context, CharSequence[] charSequenceArr, kk9 kk9Var, wqb wqbVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = wqbVar;
        x0 x0Var = new x0(this, context, wqbVar);
        this.b = x0Var;
        this.f = new mn(new stc(this, (byte) 0), 420L, r53.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(hm.L(3.0f), hm.L(3.0f), hm.L(3.0f), hm.L(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(hm.L(12.0f), hm.L(6.0f), hm.L(12.0f), hm.L(6.0f));
            textView.setTypeface(hm.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new af((Object) this, (Object) kk9Var, i, (byte) 20));
            s1f.a(textView);
            this.b.addView(textView, dve.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, dve.e(-2, -2, 17));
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
            int i2 = brb.z6;
            wqb wqbVar = this.a;
            textView.setTextColor(co2.f(l, brb.v0(i2, wqbVar), brb.v0(brb.Fi, wqbVar)));
            i++;
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.d6));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float N = hm.N(1.67f);
            float N2 = hm.N(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(N, 0.0f, N2, 520093696);
            paint.setColor(brb.v0(brb.d6, this.a));
            RectF rectF = hm.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), paint);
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

    @Override // tqb
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : brb.b0(hm.L(18.0f), brb.v0(brb.d6, this.a)));
    }
}
