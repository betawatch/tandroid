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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ty0 {
    private final Path A;
    public final vy0 a;
    public final View b;
    public int c;
    public int d;
    public final tm e;
    public final tm f;
    public final Paint g = new Paint(1);
    public final Paint h = new Paint(1);
    public final Paint i;
    public final Paint j;
    public int k;
    public final eg0 l;
    public int m;
    public final int n;
    public boolean o;
    public final boolean p;
    public final float q;
    public final Bitmap r;
    public final Drawable s;
    public int t;
    public final nqb u;
    public nqb v;
    public float w;
    public final float[] x;
    private final Path y;
    private final Path z;

    public ty0(View view, vy0 vy0Var) {
        TextPaint textPaint;
        TL_iv.Page page;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new Paint(3);
        eg0 f0 = xtb.f0(822083583, 1, -1);
        this.l = f0;
        this.t = -1;
        this.x = new float[8];
        this.y = new Path();
        Path path = new Path();
        this.z = path;
        Path path2 = new Path();
        this.A = path2;
        this.b = view;
        this.a = vy0Var;
        f0.setCallback(view);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        j63 j63Var = j63.h;
        this.e = new tm(320L, view, j63Var);
        this.f = new tm(320L, view, j63Var);
        this.r = vy0Var.F;
        String b = vy0Var.b();
        textPaint = wy0.getTextPaint();
        this.u = new nqb(sx3.m(b, textPaint.getFontMetricsInt(), false, null, 0), 17.0f, ol.o());
        int i = vy0Var.q;
        this.n = i;
        this.p = ol.B(i) < 0.721f;
        o oVar = vy0Var.J;
        if (oVar != null) {
            ArrayList arrayList = oVar.e0;
            if (!arrayList.isEmpty()) {
                Object g = z00.g(1, arrayList);
                if ((g instanceof TLRPC.WebPage) && ((page = ((TLRPC.WebPage) g).cached_page) == null || page.local == null)) {
                    this.s = view.getContext().getResources().getDrawable(R.drawable.msg_instant).mutate();
                }
            }
        }
        this.q = vy0Var.I;
        path.rewind();
        path.moveTo(0.0f, 0.0f);
        path.lineTo(ol.M(12.0f), ol.M(12.0f));
        path.moveTo(ol.M(12.0f), 0.0f);
        path.lineTo(0.0f, ol.M(12.0f));
        path2.rewind();
        path2.moveTo(0.0f, ol.M(6.33f) / 2.0f);
        path2.lineTo(ol.M(12.66f) / 2.0f, (-ol.M(6.33f)) / 2.0f);
        path2.lineTo(ol.M(12.66f), ol.M(6.33f) / 2.0f);
    }

    public final void a(float f, float f2, float f3, Canvas canvas, RectF rectF) {
        int i;
        float f4;
        int f5 = lo2.f(this.w, this.m, this.n);
        Paint paint = this.g;
        paint.setColor(f5);
        float f6 = f2 * 255.0f;
        paint.setAlpha((int) f6);
        paint.setShadowLayer(ol.M(2.33f), 0.0f, ol.M(1.0f), xtb.p1(f2, TLObject.FLAG_28));
        float[] fArr = this.x;
        fArr[3] = f;
        fArr[2] = f;
        fArr[1] = f;
        int i2 = 0;
        fArr[0] = f;
        float S1 = ol.S1(f, 0.0f, this.w);
        fArr[7] = S1;
        fArr[6] = S1;
        fArr[5] = S1;
        fArr[4] = S1;
        this.y.rewind();
        this.y.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(this.y, paint);
        float f7 = this.q;
        if (f7 <= 0.0f || this.w <= 0.0f || f2 <= 0.0f) {
            i = -16777216;
        } else {
            canvas.save();
            canvas.clipPath(this.y);
            int p1 = xtb.p1(0.07f * f2 * this.w, ol.B(f5) > 0.721f ? -16777216 : -1);
            Paint paint2 = this.h;
            paint2.setColor(p1);
            float f8 = rectF.left;
            float f9 = rectF.top;
            float width = (rectF.width() * f7) + f8;
            i = -16777216;
            canvas.drawRect(f8, f9, width, rectF.bottom, paint2);
            canvas.restore();
        }
        float S12 = ol.S1(this.o ? 1.0f : 0.0f, this.p ? 1.0f : 0.0f, this.w);
        int f10 = lo2.f(S12, i, -1);
        Paint paint3 = this.i;
        paint3.setColor(f10);
        paint3.setStrokeWidth(ol.M(2.0f));
        canvas.save();
        canvas.translate(rectF.left, rectF.centerY());
        int f11 = lo2.f(S12, 553648127, 553648127);
        int M = ol.M(25.0f) + (-ol.M(25.0f));
        int i3 = -ol.M(25.0f);
        int M2 = ol.M(25.0f) + ol.M(25.0f);
        int M3 = ol.M(25.0f);
        eg0 eg0Var = this.l;
        eg0Var.setBounds(M, i3, M2, M3);
        if (this.k != f11) {
            this.k = f11;
            xtb.F1(eg0Var, f11, false);
        }
        eg0Var.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.left + ol.M(18.0f), rectF.centerY() - ol.M(6.0f));
        float f12 = f6 * f3;
        int i4 = (int) f12;
        paint3.setAlpha(i4);
        canvas.drawPath(this.z, paint3);
        canvas.restore();
        canvas.save();
        canvas.translate(rectF.right - ol.M(30.66f), rectF.centerY());
        paint3.setAlpha((int) ((1.0f - this.w) * f12));
        canvas.drawPath(this.A, paint3);
        canvas.restore();
        Bitmap bitmap = this.r;
        if (bitmap != null) {
            int M4 = ol.M(24.0f);
            canvas.save();
            Rect rect = ol.Q;
            float f13 = M4;
            float f14 = f13 / 2.0f;
            rect.set((int) (rectF.left + ol.M(56.0f)), (int) (rectF.centerY() - f14), (int) (rectF.left + ol.M(56.0f) + f13), (int) (rectF.centerY() + f14));
            Paint paint4 = this.j;
            paint4.setAlpha(i4);
            canvas.drawBitmap(bitmap, (Rect) null, rect, paint4);
            canvas.restore();
            i2 = ol.M(4.0f) + M4;
        } else {
            Drawable drawable = this.s;
            if (drawable != null) {
                float M5 = ol.M(24.0f);
                int intrinsicHeight = (int) ((M5 / drawable.getIntrinsicHeight()) * drawable.getIntrinsicWidth());
                Rect rect2 = ol.Q;
                float f15 = (M5 / 2.0f) * 0.7f;
                rect2.set((int) (rectF.left + ol.M(56.0f)), (int) (rectF.centerY() - f15), (int) ((intrinsicHeight * 0.7f) + rectF.left + ol.M(56.0f)), (int) (rectF.centerY() + f15));
                if (f10 != this.t) {
                    this.t = f10;
                    drawable.setColorFilter(new PorterDuffColorFilter(f10, PorterDuff.Mode.SRC_IN));
                }
                drawable.setAlpha(i4);
                drawable.setBounds(rect2);
                drawable.draw(canvas);
                i2 = intrinsicHeight - ol.M(2.0f);
            }
        }
        nqb nqbVar = this.v;
        if (nqbVar != null) {
            nqbVar.p = (int) ((rectF.width() - ol.M(100.0f)) - r6);
            f4 = 1.0f;
            nqbVar.c(rectF.left + ol.M(60.0f) + i2, rectF.centerY(), jg4.z(1.0f, this.w, f2, f3), f10, canvas);
        } else {
            f4 = 1.0f;
        }
        float width2 = rectF.width() - ol.M(100.0f);
        nqb nqbVar2 = this.u;
        nqbVar2.p = (int) (width2 - r6);
        float M6 = rectF.left + ol.M(60.0f) + i2;
        float centerY = rectF.centerY();
        if (this.v != null) {
            f4 = this.w;
        }
        nqbVar2.c(M6, centerY, f3 * f4 * f2, f10, canvas);
    }

    public final float b() {
        float c = c();
        return this.f.d(this.d >= 0) * (c < 0.0f ? c + 1.0f : (c < 0.0f || c >= 1.0f) ? (1.0f - Math.min(1.0f, c - 1.0f)) * 0.87f : ol.S1(1.0f, 0.87f, c));
    }

    public final float c() {
        if (this.d < 0) {
            return this.c;
        }
        return this.e.e(false, this.c);
    }
}
