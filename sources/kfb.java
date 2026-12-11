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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class kfb {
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
    public ysb n;
    public ysb o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final fn h = new fn(0, 350, r63.h);
    public final e61 i = new e61((View) null);
    public final pg0 j = jwb.Y(553648127, 0, 0);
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
            wo2 wo2Var = new wo2(R.drawable.filled_widget_music, 0);
            wo2Var.c(am.M(16.0f));
            wo2Var.H = 1.0f;
            float f = -am.M(1.0f);
            float M = am.M(1.0f);
            wo2Var.r = f;
            wo2Var.s = M;
            ((SpannableStringBuilder) y[0]).setSpan(wo2Var, 0, 1, 33);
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
                o = am.o();
                f2 = 14.0f;
            }
            this.n = new ysb(charSequence, f2, o);
        }
        if (this.o == null || this.m) {
            String str = this.l;
            this.o = new ysb(str != null ? str : "", 14.0f, null);
        }
        float d = this.h.d(this.f);
        Paint paint = this.t;
        paint.setColor(TLObject.FLAG_30);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + am.X1(d, am.M(20.0f), am.M(18.0f)));
        this.x = min;
        int X1 = am.X1(d, am.M(42.0f), am.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, X1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float X12 = am.X1(d, am.M(5.0f), am.M(11.0f));
        canvas.drawRoundRect(rectF, X12, X12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, X12, X12, Path.Direction.CW);
        canvas.clipPath(this.v);
        pg0 pg0Var = this.j;
        pg0Var.setBounds(0, 0, min, X1);
        pg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, am.M(3.0f), am.M(42.0f));
        RectF rectF2 = am.P;
        rectF2.set(0.0f, 0.0f, am.M(10.0f), am.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - d;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, am.M(5.0f), am.M(5.0f), paint2);
        canvas.restore();
        int M = min - am.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(am.M(12.0f) + M, f - am.M(20.0f));
        }
        ysb ysbVar = this.n;
        float f5 = M;
        ysbVar.p = f5;
        ysbVar.c(am.X1(d, am.M(10.0f), am.M(7.0f)), am.X1(d, am.M(12.0f), am.M(11.0f)), 1.0f, -1, canvas);
        ysb ysbVar2 = this.o;
        ysbVar2.p = f5;
        ysbVar2.c(am.M(10.0f), am.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        return am.M(this.f ? 22.0f : 42.0f);
    }

    public final void c() {
        if (this.p || this.q || this.b == null || this.c == null || this.r == null) {
            return;
        }
        this.q = true;
        li7.s1(this.a).O1().f0(this.c.intValue(), this.b.longValue(), new ox9(this, (byte) 14));
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0];
        pg0 pg0Var = this.j;
        pg0Var.setState(iArr);
        if (z) {
            pg0Var.setHotspot(f, f2);
        }
    }
}
