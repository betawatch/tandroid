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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class sqb {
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
    public z4c n;
    public z4c o;
    public boolean p;
    public boolean q;
    public View r;
    public Runnable s;
    public int x;
    public boolean f = true;
    public final io h = new io(0, 350, m93.h);
    public final v71 i = new v71((View) null);
    public final l4a j = l8c.W(553648127, 0, 0);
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
            pr2 pr2Var = new pr2(R.drawable.filled_widget_music, 0);
            pr2Var.c(cn.M(16.0f));
            pr2Var.K = 1.0f;
            float f = -cn.M(1.0f);
            float M = cn.M(1.0f);
            pr2Var.r = f;
            pr2Var.s = M;
            ((SpannableStringBuilder) y[0]).setSpan(pr2Var, 0, 1, 33);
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
                o = cn.o();
                f2 = 14.0f;
            }
            this.n = new z4c(charSequence, f2, o);
        }
        if (this.o == null || this.m) {
            String str = this.l;
            this.o = new z4c(str != null ? str : "", 14.0f, null);
        }
        float e = this.h.e(this.f);
        Paint paint = this.t;
        paint.setColor(TLObject.FLAG_30);
        int min = (int) Math.min(f, Math.max(this.n.c, this.o.c) + cn.Y1(e, cn.M(20.0f), cn.M(18.0f)));
        this.x = min;
        int Y1 = cn.Y1(e, cn.M(42.0f), cn.M(22.0f));
        float f3 = min;
        RectF rectF = this.w;
        rectF.set(0.0f, 0.0f, f3, Y1);
        canvas.save();
        float a = this.i.a(0.02f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        float Y12 = cn.Y1(e, cn.M(5.0f), cn.M(11.0f));
        canvas.drawRoundRect(rectF, Y12, Y12, paint);
        canvas.save();
        this.v.rewind();
        this.v.addRoundRect(rectF, Y12, Y12, Path.Direction.CW);
        canvas.clipPath(this.v);
        l4a l4aVar = this.j;
        l4aVar.setBounds(0, 0, min, Y1);
        l4aVar.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.clipRect(0, 0, cn.M(3.0f), cn.M(42.0f));
        RectF rectF2 = cn.P;
        rectF2.set(0.0f, 0.0f, cn.M(10.0f), cn.M(42.0f));
        Paint paint2 = this.u;
        paint2.setColor(-1);
        float f4 = 1.0f - e;
        paint2.setAlpha((int) (255.0f * f4));
        canvas.drawRoundRect(rectF2, cn.M(5.0f), cn.M(5.0f), paint2);
        canvas.restore();
        int M = min - cn.M(20.0f);
        if (f3 < f) {
            M = (int) Math.min(cn.M(12.0f) + M, f - cn.M(20.0f));
        }
        z4c z4cVar = this.n;
        float f5 = M;
        z4cVar.p = f5;
        z4cVar.c(cn.Y1(e, cn.M(10.0f), cn.M(7.0f)), cn.Y1(e, cn.M(12.0f), cn.M(11.0f)), 1.0f, -1, canvas);
        z4c z4cVar2 = this.o;
        z4cVar2.p = f5;
        z4cVar2.c(cn.M(10.0f), cn.M(30.0f), f4, -1, canvas);
        canvas.restore();
    }

    public final int b() {
        return cn.M(this.f ? 22.0f : 42.0f);
    }

    public final void c() {
        if (this.p || this.q || this.b == null || this.c == null || this.r == null) {
            return;
        }
        this.q = true;
        pq7.v1(this.a).R1().f0(this.c.intValue(), this.b.longValue(), new fz9(this, (byte) 18));
    }

    public final void e(float f, float f2, boolean z) {
        this.i.c(z);
        int[] iArr = z ? new int[]{android.R.attr.state_pressed, android.R.attr.state_enabled} : new int[0];
        l4a l4aVar = this.j;
        l4aVar.setState(iArr);
        if (z) {
            l4aVar.setHotspot(f, f2);
        }
    }
}
