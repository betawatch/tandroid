// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class sj9 extends ba4 {
    public final /* synthetic */ byte n;
    public RectF r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj9(d6a d6aVar, Context context) {
        super(d6aVar, context);
        this.n = (byte) 1;
        this.r = new RectF();
    }

    @Override // ba4
    public final int a(float f, float f2) {
        switch (this.n) {
            case 0:
                float M = cm.M(1.0f);
                float M2 = cm.M(19.5f);
                float f3 = M + M2;
                float f4 = f3 * 2.0f;
                float x = fr1.x(getMeasuredHeight(), f4, 2.0f, f3);
                if (f <= f3 - M2 || f2 <= x - M2 || f >= f3 + M2 || f2 >= x + M2) {
                    if (f <= ((getMeasuredWidth() - f4) + f3) - M2 || f2 <= x - M2 || f >= (getMeasuredWidth() - f4) + f3 + M2 || f2 >= x + M2) {
                        if (Math.pow(f2 - r6, 2.0d) + Math.pow(f - r6, 2.0d) < Math.pow(getMeasuredWidth() / 2.0f, 2.0d)) {
                        }
                    }
                }
                break;
            case 1:
                float M3 = cm.M(1.0f);
                float M4 = cm.M(19.5f);
                float f5 = M3 + M4;
                float f6 = f5 * 2.0f;
                float x2 = fr1.x(getMeasuredHeight(), f6, 2.0f, f5);
                if (f <= f5 - M4 || f2 <= x2 - M4 || f >= f5 + M4 || f2 >= x2 + M4) {
                    if (f <= ((getMeasuredWidth() - f6) + f5) - M4 || f2 <= x2 - M4 || f >= (getMeasuredWidth() - f6) + f5 + M4 || f2 >= x2 + M4) {
                        if (Math.pow(f2 - r6, 2.0d) + Math.pow(f - r6, 2.0d) < Math.pow(getMeasuredWidth() / 2.0f, 2.0d)) {
                        }
                    }
                }
                break;
            default:
                float M5 = cm.M(1.0f);
                float M6 = cm.M(19.5f);
                float f7 = M5 + M6;
                float f8 = f7 * 2.0f;
                float x3 = fr1.x(getMeasuredHeight(), f8, 2.0f, f7);
                if (f <= f7 - M6 || f2 <= x3 - M6 || f >= f7 + M6 || f2 >= x3 + M6) {
                    if (f <= ((getMeasuredWidth() - f8) + f7) - M6 || f2 <= x3 - M6 || f >= (getMeasuredWidth() - f8) + f7 + M6 || f2 >= x3 + M6) {
                        if (Math.pow(f2 - r6, 2.0d) + Math.pow(f - r6, 2.0d) < Math.pow(getMeasuredWidth() / 2.0f, 2.0d)) {
                        }
                    }
                }
                break;
        }
        return 0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.n;
        Paint paint = this.c;
        Paint paint2 = this.b;
        switch (b) {
            case 0:
                RectF rectF = this.r;
                super.onDraw(canvas);
                int saveCount = canvas.getSaveCount();
                float showAlpha = getShowAlpha();
                if (showAlpha > 0.0f) {
                    if (showAlpha < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (showAlpha * 255.0f), 31);
                    }
                    float M = cm.M(1.0f);
                    float O = cm.O(5.66f);
                    float M2 = M + O + cm.M(15.0f);
                    float measuredWidth = (getMeasuredWidth() / 2) - M2;
                    float f = (2.0f * measuredWidth) + M2;
                    rectF.set(M2, M2, f, f);
                    Paint paint3 = this.a;
                    canvas.drawArc(rectF, 0.0f, 180.0f, false, paint3);
                    canvas.drawArc(rectF, 180.0f, 180.0f, false, paint3);
                    float f2 = measuredWidth + M2;
                    canvas.drawCircle(M2, f2, O, paint);
                    canvas.drawCircle(M2, f2, O - cm.M(1.0f), paint2);
                    canvas.drawCircle(f, f2, O, paint);
                    canvas.drawCircle(f, f2, O - cm.M(1.0f), paint2);
                    canvas.restoreToCount(saveCount);
                    break;
                }
                break;
            case 1:
                RectF rectF2 = this.r;
                super.onDraw(canvas);
                int saveCount2 = canvas.getSaveCount();
                float showAlpha2 = getShowAlpha();
                if (showAlpha2 > 0.0f) {
                    if (showAlpha2 < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (showAlpha2 * 255.0f), 31);
                    }
                    float M3 = cm.M(1.0f);
                    float O2 = cm.O(5.66f);
                    float M4 = M3 + O2 + cm.M(15.0f);
                    float measuredWidth2 = (getMeasuredWidth() / 2.0f) - M4;
                    float f3 = (2.0f * measuredWidth2) + M4;
                    rectF2.set(M4, M4, f3, f3);
                    Paint paint4 = this.a;
                    canvas.drawArc(rectF2, 0.0f, 180.0f, false, paint4);
                    canvas.drawArc(rectF2, 180.0f, 180.0f, false, paint4);
                    float f4 = measuredWidth2 + M4;
                    canvas.drawCircle(M4, f4, O2, paint);
                    canvas.drawCircle(M4, f4, O2 - cm.M(1.0f), paint2);
                    canvas.drawCircle(f3, f4, O2, paint);
                    canvas.drawCircle(f3, f4, O2 - cm.M(1.0f), paint2);
                    canvas.restoreToCount(saveCount2);
                    break;
                }
                break;
            default:
                RectF rectF3 = this.r;
                super.onDraw(canvas);
                int saveCount3 = canvas.getSaveCount();
                float showAlpha3 = getShowAlpha();
                if (showAlpha3 > 0.0f) {
                    if (showAlpha3 < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (showAlpha3 * 255.0f), 31);
                    }
                    float M5 = cm.M(1.0f);
                    float O3 = cm.O(5.66f);
                    float M6 = M5 + O3 + cm.M(15.0f);
                    float measuredWidth3 = (getMeasuredWidth() / 2) - M6;
                    float f5 = (2.0f * measuredWidth3) + M6;
                    rectF3.set(M6, M6, f5, f5);
                    Paint paint5 = this.a;
                    canvas.drawArc(rectF3, 0.0f, 180.0f, false, paint5);
                    canvas.drawArc(rectF3, 180.0f, 180.0f, false, paint5);
                    float f6 = measuredWidth3 + M6;
                    canvas.drawCircle(M6, f6, O3, paint);
                    canvas.drawCircle(M6, f6, O3 - cm.M(1.0f), paint2);
                    canvas.drawCircle(f5, f6, O3, paint);
                    canvas.drawCircle(f5, f6, O3 - cm.M(1.0f), paint2);
                    canvas.restoreToCount(saveCount3);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sj9(ca4 ca4Var, Context context, byte b) {
        super(ca4Var, context);
        this.n = b;
    }
}
