// default package

import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class oz4 extends xq2 {
    public qnb c;
    public qnb d;
    public final mn e;
    private Path f;
    private final Path h;
    public final Paint n;
    public final Paint r;
    public final float s;
    public s2b w;
    public boolean x;
    public int y;

    public oz4(View view, float f) {
        super(view);
        this.e = new mn(new qi4(this, (byte) 21), 320L, r53.h, 0);
        this.f = new Path();
        this.h = new Path();
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.y = -1;
        Path path = this.f;
        this.s = f;
        d(path, f, false);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        ((Paint) this.b).setColor(-698031);
        ((Paint) this.b).setPathEffect(new CornerPathEffect(hm.L(2.33f)));
        paint2.setColor(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        paint2.setStrokeCap(Paint.Cap.ROUND);
    }

    public static void d(Path path, float f, final boolean z) {
        sfc sfcVar = new sfc() { // from class: nz4
            @Override // sfc
            public final Object a(Object obj) {
                Float f2 = (Float) obj;
                return Float.valueOf(z ? 48.0f - f2.floatValue() : f2.floatValue());
            }
        };
        path.rewind();
        float f2 = f * 24.5f;
        path.moveTo(te4.i((Float) sfcVar.a(Float.valueOf(46.83f)), f), hm.L(f2));
        path.lineTo(te4.i((Float) sfcVar.a(Float.valueOf(23.5f)), f), hm.L(1.17f * f));
        path.cubicTo(te4.i((Float) sfcVar.a(Float.valueOf(22.75f)), f), hm.L(0.42f * f), te4.i((Float) sfcVar.a(Float.valueOf(21.73f)), f), 0.0f, te4.i((Float) sfcVar.a(Float.valueOf(20.68f)), f), 0.0f);
        float f3 = f * 0.05f;
        path.cubicTo(te4.i((Float) sfcVar.a(Float.valueOf(19.62f)), f), 0.0f, te4.i((Float) sfcVar.a(Float.valueOf(2.73f)), f), hm.L(f3), te4.i((Float) sfcVar.a(Float.valueOf(1.55f)), f), hm.L(f3));
        path.cubicTo(te4.i((Float) sfcVar.a(Float.valueOf(0.36f)), f), hm.L(f3), te4.i((Float) sfcVar.a(Float.valueOf(-0.23f)), f), hm.L(1.4885f * f), te4.i((Float) sfcVar.a(Float.valueOf(0.6f)), f), hm.L(2.32f * f));
        path.lineTo(te4.i((Float) sfcVar.a(Float.valueOf(45.72f)), f), hm.L(47.44f * f));
        float i = te4.i((Float) sfcVar.a(Float.valueOf(46.56f)), f);
        float L = hm.L(48.28f * f);
        Float valueOf = Float.valueOf(48.0f);
        path.cubicTo(i, L, te4.i((Float) sfcVar.a(valueOf), f), hm.L(47.68f * f), te4.i((Float) sfcVar.a(valueOf), f), hm.L(46.5f * f));
        path.cubicTo(te4.i((Float) sfcVar.a(valueOf), f), hm.L(45.31f * f), te4.i((Float) sfcVar.a(valueOf), f), hm.L(28.38f * f), te4.i((Float) sfcVar.a(valueOf), f), hm.L(27.32f * f));
        path.cubicTo(te4.i((Float) sfcVar.a(valueOf), f), hm.L(26.26f * f), te4.i((Float) sfcVar.a(Float.valueOf(47.5f)), f), hm.L(25.24f * f), te4.i((Float) sfcVar.a(Float.valueOf(46.82f)), f), hm.L(f2));
        path.close();
    }

    public final void c(Canvas canvas, qnb qnbVar, float f) {
        canvas.save();
        canvas.translate(f, f);
        float width = (getBounds().width() / 2.0f) + hm.L(this.x ? -7.0f : 6.0f);
        float height = (getBounds().height() / 2.0f) - hm.L(this.x ? 5.0f : 6.0f);
        canvas.rotate(this.x ? -45.0f : 45.0f, width, height);
        float min = Math.min(1.0f, hm.L(40.0f) / qnbVar.c);
        canvas.scale(min, min, width, height);
        qnbVar.c(width - (qnbVar.j() / 2.0f), height + hm.L(1.0f), 1.0f, this.y, canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(getBounds().right - hm.L(48.0f), getBounds().top);
        Paint paint = this.r;
        if (paint.getAlpha() > 0) {
            paint.setStrokeWidth(hm.L(1.33f) << 1);
            canvas.drawPath(this.f, paint);
        }
        canvas.drawPath(this.f, (Paint) this.b);
        s2b s2bVar = this.w;
        float f = this.s;
        if (s2bVar != null) {
            float f2 = f * 48.0f;
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, hm.L(f2), hm.L(f2), null);
            this.w.f(0, 0, hm.L(48.0f), hm.L(48.0f));
            this.w.d();
            this.w.a(canvas2, -1);
            this.h.set(this.f);
            this.h.toggleInverseFillType();
            canvas2.drawPath(this.h, this.n);
            canvas2.restore();
            invalidateSelf();
        } else {
            canvas2 = canvas;
        }
        if (this.c != null) {
            mn mnVar = this.e;
            float e = mnVar.e(false, 1.0f);
            if (!mnVar.i) {
                this.d = null;
            }
            canvas2.save();
            if (this.d == null || !mnVar.i) {
                c(canvas2, this.c, 0.0f);
            } else {
                canvas2.clipPath(this.f);
                float L = hm.L(f * 64.0f);
                c(canvas2, this.d, L * e);
                c(canvas2, this.c, (1.0f - e) * (-L));
            }
            canvas2.restore();
        }
        canvas2.restore();
    }

    public final void e(TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop, boolean z, boolean z2) {
        float f;
        float f2;
        Paint paint = (Paint) this.b;
        if (stargiftattributebackdrop == null) {
            paint.setShader(null);
            return;
        }
        boolean z3 = this.x ? !z : z;
        float L = hm.L(48.0f);
        float L2 = hm.L(48.0f);
        int i = stargiftattributebackdrop.center_color | (-16777216);
        float f3 = -0.1f;
        float f4 = 0.05f;
        if (z3) {
            f = -0.15f;
            f2 = 0.07f;
        } else {
            f = -0.1f;
            f2 = 0.05f;
        }
        float f5 = 0.0f;
        int a = brb.a(f2, f - (z2 ? 0.125f : 0.0f), i);
        int i2 = stargiftattributebackdrop.edge_color | (-16777216);
        if (z3) {
            f3 = -0.15f;
            f4 = 0.07f;
        }
        int[] iArr = {a, brb.a(f4, f3 - (z2 ? 0.125f : 0.0f), i2)};
        float f6 = 1.0f;
        if (!z3) {
            f5 = 1.0f;
            f6 = 0.0f;
        }
        paint.setShader(new LinearGradient(0.0f, 0.0f, L, L2, iArr, new float[]{f6, f5}, Shader.TileMode.CLAMP));
    }

    public final void f(int i) {
        Paint paint = (Paint) this.b;
        paint.setShader(null);
        paint.setColor(i);
    }

    public final void g() {
        Path path = this.f;
        this.x = true;
        d(path, this.s, true);
    }

    public final void h(int i, String str, boolean z) {
        this.d = null;
        this.e.e(true, 1.0f);
        this.c = new qnb(str, i, z ? hm.o() : null);
        invalidateSelf();
    }

    public final void i(int i, String str) {
        qnb qnbVar = this.c;
        if (qnbVar == null) {
            h(i, str, true);
        } else {
            if (TextUtils.equals(qnbVar.i(), str)) {
                return;
            }
            this.d = this.c;
            this.c = new qnb(str, i, hm.o());
            this.e.e(true, 0.0f);
            invalidateSelf();
        }
    }
}
