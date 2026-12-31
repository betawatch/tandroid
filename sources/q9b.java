// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class q9b {
    public static CharSequence[] y;
    public int a;
    public Long b;
    public Integer c;
    public Integer d;
    public boolean e;
    public TLRPC.Document g;
    public SpannableStringBuilder k;
    public String l;
    public boolean m;
    public ore n;
    public ore o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final un h = new un(0, 350, t43.h);
    public final a61 i = new a61((View) null);
    public final rq9 j = ave.W(553648127, 0, 0);
    public final Paint t = new Paint(1);
    public final Paint u = new Paint(1);
    private final Path v = new Path();
    public final RectF w = new RectF();

    public static CharSequence d() {
        CharSequence[] charSequenceArr = y;
        if (charSequenceArr == null) {
            charSequenceArr = new CharSequence[2];
            y = charSequenceArr;
        }
        if (charSequenceArr[0] == null) {
            charSequenceArr[0] = new SpannableStringBuilder("u");
            fn2 fn2Var = new fn2(R.drawable.filled_widget_music, 0);
            fn2Var.c(pm.M(16.0f));
            fn2Var.K = 1.0f;
            float f = -pm.M(1.0f);
            float M = pm.M(1.0f);
            fn2Var.r = f;
            fn2Var.s = M;
            ((SpannableStringBuilder) y[0]).setSpan(fn2Var, 0, 1, 33);
        }
        return y[0];
    }

    public final void a(Canvas canvas, float f) {
        Typeface o;
        float f2;
        if (this.n == null) {
            CharSequence charSequence = this.k;
            if (charSequence == null) {
                charSequence = "";
            }
            if (this.g != null) {
                o = null;
                f2 = 12.0f;
            } else {
                o = pm.o();
                f2 = 14.0f;
            }
            this.n = new ore(charSequence, f2, o);
        }
        if (this.o == null || this.m) {
            String str = this.l;
            this.o = new ore(str != null ? str : "", 14.0f, null);
        }
        float e = this.h.e(this.f);
        Paint paint = this.t;
        paint.setColor(TLObject.FLAG_30);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + pm.Y1(e, pm.M(20.0f), pm.M(18.0f)));
        this.x = min;
        int Y1 = pm.Y1(e, pm.M(42.0f), pm.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, Y1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float Y12 = pm.Y1(e, pm.M(5.0f), pm.M(11.0f));
        canvas.drawRoundRect(rectF, Y12, Y12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, Y12, Y12, Path.Direction.CW);
        canvas.clipPath(this.v);
        rq9 rq9Var = this.j;
        rq9Var.setBounds(0, 0, min, Y1);
        rq9Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, pm.M(3.0f), pm.M(42.0f));
        RectF rectF2 = pm.P;
        rectF2.set(0.0f, 0.0f, pm.M(10.0f), pm.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - e;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, pm.M(5.0f), pm.M(5.0f), paint2);
        canvas.restore();
        int M = min - pm.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(pm.M(12.0f) + M, f - pm.M(20.0f));
        }
        ore oreVar = this.n;
        float f5 = M;
        oreVar.p = f5;
        oreVar.c(pm.Y1(e, pm.M(10.0f), pm.M(7.0f)), pm.Y1(e, pm.M(12.0f), pm.M(11.0f)), 1.0f, -1, canvas);
        ore oreVar2 = this.o;
        oreVar2.p = f5;
        oreVar2.c(pm.M(10.0f), pm.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        return pm.M(this.f ? 22.0f : 42.0f);
    }

    public final void c() {
        if (this.p || this.q || this.b == null || this.c == null || this.r == null) {
            return;
        }
        this.q = true;
        gg7.w1(this.a).S1().f0(this.c.intValue(), this.b.longValue(), new pk9(this, (byte) 18));
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0];
        rq9 rq9Var = this.j;
        rq9Var.setState(iArr);
        if (z) {
            rq9Var.setHotspot(f, f2);
        }
    }
}
