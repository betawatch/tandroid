// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ez0 {
    private final Path A;
    public final gz0 a;
    public final View b;
    public int c;
    public int d;
    public final fn e;
    public final fn f;
    public final Paint g = new Paint(1);
    public final Paint h = new Paint(1);
    public final Paint i;
    public final Paint j;
    public int k;
    public final pg0 l;
    public int m;
    public final int n;
    public boolean o;
    public final boolean p;
    public final float q;
    public final Bitmap r;
    public final Drawable s;
    public int t;
    public final ysb u;
    public ysb v;
    public float w;
    public final float[] x;
    private final Path y;
    private final Path z;

    public ez0(View view, gz0 gz0Var) {
        TextPaint textPaint;
        TL_iv.Page page;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(3);
        pg0 f0 = jwb.f0(822083583, 1, -1);
        this.l = f0;
        this.t = -1;
        this.x = new float[8];
        this.y = new Path();
        Path path = new Path();
        this.z = path;
        Path path2 = new Path();
        this.A = path2;
        this.b = view;
        this.a = gz0Var;
        f0.setCallback(view);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        r63 r63Var = r63.h;
        this.e = new fn(320L, view, r63Var);
        this.f = new fn(320L, view, r63Var);
        this.r = gz0Var.F;
        String b = gz0Var.b();
        textPaint = hz0.getTextPaint();
        this.u = new ysb(ay3.m(b, textPaint.getFontMetricsInt(), false, null, 0), 17.0f, am.o());
        int i = gz0Var.q;
        this.n = i;
        this.p = am.B(i) < 0.721f;
        o oVar = gz0Var.J;
        if (oVar != null) {
            ArrayList arrayList = oVar.e0;
            if (!arrayList.isEmpty()) {
                Object g = j10.g(1, arrayList);
                if ((g instanceof TLRPC.WebPage) && ((page = ((TLRPC.WebPage) g).cached_page) == null || page.local == null)) {
                    this.s = view.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                }
            }
        }
        this.q = gz0Var.I;
        path.rewind();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(am.M(12.0f), am.M(12.0f));
        path.moveTo(am.M(12.0f), 0.0f);
        path.lineTo(0.0f, am.M(12.0f));
        path2.rewind();
        path2.moveTo(0.0f, am.M(6.33f) / 2.0f);
        path2.lineTo(am.M(12.66f) / 2.0f, (-am.M(6.33f)) / 2.0f);
        path2.lineTo(am.M(12.66f), am.M(6.33f) / 2.0f);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        int i;
        float f4;
        int f5 = vo2.f(this.w, this.m, this.n);
        Paint paint = this.g;
        paint.setColor(f5);
        float f6 = f2 * 255.0f;
        paint.setAlpha((int) f6);
        paint.setShadowLayer(am.M(2.33f), 0.0f, am.M(1.0f), jwb.r1(f2, TLObject.FLAG_28));
        float[] fArr = this.x;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        int i2 = 0;
        fArr[0] = f;
        float U1 = am.U1(f, 0.0f, this.w);
        fArr[7] = U1;
        fArr[6] = U1;
        fArr[5] = U1;
        fArr[4] = U1;
        this.y.rewind();
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
        float f7 = this.q;
        if (f7 <= 0.0f || this.w <= 0.0f || f2 <= 0.0f) {
            i = -16777216;
        } else {
            canvas.save();
            canvas.clipPath(this.y);
            int r1 = jwb.r1(0.07f * f2 * this.w, am.B(f5) > 0.721f ? -16777216 : -1);
            Paint paint2 = this.h;
            paint2.setColor(r1);
            float f8 = rectF.left;
            float f9 = rectF.top;
            float width = (rectF.width() * f7) + f8;
            i = -16777216;
            canvas.drawRect(f8, f9, width, rectF.bottom, paint2);
            canvas.restore();
        }
        float U12 = am.U1(this.o ? 1.0f : 0.0f, this.p ? 1.0f : 0.0f, this.w);
        int f10 = vo2.f(U12, i, -1);
        Paint paint3 = this.i;
        paint3.setColor(f10);
        paint3.setStrokeWidth(am.M(2.0f));
        canvas.save();
        canvas.translate(rectF.left, rectF.centerY());
        int f11 = vo2.f(U12, 553648127, 553648127);
        int M = am.M(25.0f) + (-am.M(25.0f));
        int i3 = -am.M(25.0f);
        int M2 = am.M(25.0f) + am.M(25.0f);
        int M3 = am.M(25.0f);
        pg0 pg0Var = this.l;
        pg0Var.setBounds(M, i3, M2, M3);
        if (this.k != f11) {
            this.k = f11;
            jwb.H1(pg0Var, f11, false);
        }
        pg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.left + am.M(18.0f), rectF.centerY() - am.M(6.0f));
        float f12 = f6 * f3;
        int i4 = (int) f12;
        paint3.setAlpha(i4);
        canvas.drawPath(this.z, paint3);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.right - am.M(30.66f), rectF.centerY());
        paint3.setAlpha((int) ((1.0f - this.w) * f12));
        canvas.drawPath(this.A, paint3);
        canvas.restore();
        Bitmap bitmap = this.r;
        if (bitmap != null) {
            int M4 = am.M(24.0f);
            canvas.save();
            Rect rect = am.Q;
            float f13 = M4;
            float f14 = f13 / 2.0f;
            rect.set((int) (rectF.left + am.M(56.0f)), (int) (rectF.centerY() - f14), (int) (rectF.left + am.M(56.0f) + f13), (int) (rectF.centerY() + f14));
            Paint paint4 = this.j;
            paint4.setAlpha(i4);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint4);
            canvas.restore();
            i2 = am.M(4.0f) + M4;
        } else {
            Drawable drawable = this.s;
            if (drawable != null) {
                float M5 = am.M(24.0f);
                int intrinsicHeight = (int) ((M5 / drawable.getIntrinsicHeight()) * drawable.getIntrinsicWidth());
                Rect rect2 = am.Q;
                float f15 = (M5 / 2.0f) * 0.7f;
                rect2.set((int) (rectF.left + am.M(56.0f)), (int) (rectF.centerY() - f15), (int) ((intrinsicHeight * 0.7f) + rectF.left + am.M(56.0f)), (int) (rectF.centerY() + f15));
                if (f10 != this.t) {
                    this.t = f10;
                    drawable.setColorFilter(new PorterDuffColorFilter(f10, PorterDuff.Mode.SRC_IN));
                }
                drawable.setAlpha(i4);
                drawable.setBounds(rect2);
                drawable.draw(canvas);
                i2 = intrinsicHeight - am.M(2.0f);
            }
        }
        ysb ysbVar = this.v;
        if (ysbVar != null) {
            ysbVar.p = (int) ((rectF.width() - am.M(100.0f)) - r6);
            f4 = 1.0f;
            ysbVar.c(rectF.left + am.M(60.0f) + i2, rectF.centerY(), ah4.z(1.0f, this.w, f2, f3), f10, canvas);
        } else {
            f4 = 1.0f;
        }
        float width2 = rectF.width() - am.M(100.0f);
        ysb ysbVar2 = this.u;
        ysbVar2.p = (int) (width2 - r6);
        float M6 = rectF.left + am.M(60.0f) + i2;
        float centerY = rectF.centerY();
        if (this.v != null) {
            f4 = this.w;
        }
        ysbVar2.c(M6, centerY, f3 * f4 * f2, f10, canvas);
    }

    public final float b() {
        float c = c();
        return this.f.d(this.d >= 0) * (c < 0.0f ? c + 1.0f : (c < 0.0f || c >= 1.0f) ? (1.0f - Math.min(1.0f, c - 1.0f)) * 0.87f : am.U1(1.0f, 0.87f, c));
    }

    public final float c() {
        if (this.d < 0) {
            return this.c;
        }
        return this.e.e(false, this.c);
    }
}
