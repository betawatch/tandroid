// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l12 extends pr5 {
    public final RectF o1;
    private final Path p1;
    private final Path q1;
    public float r1;
    public float s1;
    public float t1;
    public float u1;
    public int v1;
    public float w1;
    public final Paint x1;

    public l12(Context context) {
        super(context, 2);
        this.o1 = new RectF();
        this.p1 = new Path();
        this.q1 = new Path();
        this.r1 = -1.0f;
        this.s1 = -1.0f;
        this.t1 = -1.0f;
        this.v1 = -1;
        this.w1 = cm.O(7.0f);
        this.x1 = new Paint(1);
        this.H = cm.O(8.0f);
        this.I = cm.O(7.0f);
    }

    public static void B(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        double acos = Math.acos(Utilities.i((f4 * f6) + (f3 * f5), 1.0f, -1.0f));
        float tan = (float) (Math.tan(acos / 2.0d) * f7);
        float tan2 = ((float) (Math.tan(acos / 4.0d) * 1.3333333333333333d)) * f7;
        float f8 = f - (f3 * tan);
        float f9 = f2 - (f4 * tan);
        float f10 = (f5 * tan) + f;
        float f11 = (tan * f6) + f2;
        path.lineTo(f8, f9);
        path.cubicTo((f3 * tan2) + f8, (f4 * tan2) + f9, f10 - (f5 * tan2), f11 - (f6 * tan2), f10, f11);
    }

    @Override // pr5
    public final void c(Canvas canvas, float f) {
        if (-1 != this.v1) {
            this.v1 = -1;
            this.L.u(-1);
            this.N.setColor(-1);
        }
        Path path = this.I0;
        RectF rectF = this.o1;
        path.computeBounds(rectF, true);
        rectF.right -= this.w1;
        float round = rectF.height() < cm.O(44.0f) ? Math.round(rectF.height() * 0.36f) : cm.O(7.0f);
        if (Math.abs(round - this.w1) > 0.5f) {
            this.w1 = round;
            float f2 = round / cm.p;
            this.H = cm.O(8.0f);
            this.I = cm.O(f2);
            q(0.0f, this.u1 + 0.01f);
            this.r1 = -1.0f;
            invalidate();
            return;
        }
        float i = Utilities.i(this.u1, rectF.bottom - cm.O(8.0f), cm.O(8.0f) + rectF.top) - rectF.top;
        if (Math.abs(rectF.width() - this.r1) > 0.5f || Math.abs(rectF.height() - this.s1) > 0.5f || Math.abs(i - this.t1) > 0.5f) {
            float width = rectF.width();
            float height = rectF.height();
            this.r1 = width;
            this.s1 = height;
            this.t1 = i;
            if (height < cm.O(44.0f)) {
                float f3 = height / 2.0f;
                float f4 = this.w1;
                float O = cm.O(7.0f);
                float O2 = cm.O(4.0f);
                double d = f3;
                double d2 = O2;
                float O3 = ((f4 + width) - cm.O(2.0f)) + ((float) ((d2 / Math.sin(Math.atan2(f4, d))) - d2));
                float f5 = O3 - width;
                float hypot = (float) Math.hypot(f5, d);
                float f6 = f5 / hypot;
                float f7 = f3 / hypot;
                Path path2 = this.p1;
                path2.rewind();
                path2.moveTo(f3, 0.0f);
                B(path2, width, 0.0f, 1.0f, 0.0f, f6, f7, O);
                float f8 = -f6;
                B(path2, O3, f3, f6, f7, f8, f7, O2);
                B(path2, width, height, f8, f7, -1.0f, 0.0f, O);
                path2.lineTo(f3, height);
                path2.arcTo(0.0f, 0.0f, f3 * 2.0f, height, 90.0f, 180.0f, false);
                path2.close();
            } else {
                float O4 = cm.O(8.0f);
                float O5 = cm.O(7.0f);
                float min = Math.min(height / 2.0f, cm.O(18.0f));
                float f9 = i - O4;
                float max = Math.max(cm.O(4.0f), Math.min(min, Math.min(f9, (height - i) - O4)));
                Path path3 = this.p1;
                path3.rewind();
                path3.moveTo(min, 0.0f);
                float f10 = width - max;
                path3.lineTo(f10, 0.0f);
                path3.quadTo(width, 0.0f, width, max);
                float max2 = Math.max(max, f9);
                float f11 = height - max;
                float min2 = Math.min(f11, i + O4);
                path3.lineTo(width, max2);
                float O6 = cm.O(2.0f);
                float O7 = cm.O(1.5f);
                double d3 = O6;
                float O8 = ((O5 + width) - cm.O(2.0f)) + ((float) ((d3 / Math.sin(Math.atan2(O4, O5))) - d3));
                float f12 = O8 - width;
                double d4 = f12;
                float f13 = i - max2;
                float hypot2 = (float) Math.hypot(d4, f13);
                float f14 = f12 / hypot2;
                float f15 = f13 / hypot2;
                float f16 = min2 - i;
                float hypot3 = (float) Math.hypot(d4, f16);
                float f17 = (-f12) / hypot3;
                float f18 = f16 / hypot3;
                B(path3, width, max2, 0.0f, 1.0f, f14, f15, O7);
                B(path3, O8, i, f14, f15, f17, f18, O6);
                B(path3, width, min2, f17, f18, 0.0f, 1.0f, O7);
                path3.lineTo(width, f11);
                path3.quadTo(width, height, f10, height);
                path3.lineTo(min, height);
                float f19 = min * 2.0f;
                path3.arcTo(0.0f, height - f19, f19, height, 90.0f, 90.0f, false);
                path3.lineTo(0.0f, min);
                path3.arcTo(0.0f, 0.0f, f19, f19, 180.0f, 90.0f, false);
                path3.close();
            }
        }
        this.p1.offset(rectF.left, rectF.top, this.q1);
        int color = this.J.getColor();
        Paint paint = this.x1;
        paint.setColor(color);
        paint.setAlpha((int) (Color.alpha(r1.getColor()) * f));
        canvas.drawPath(this.q1, paint);
    }

    @Override // pr5
    public final void q(float f, float f2) {
        this.u1 = f2;
        super.q(f, f2);
    }
}
