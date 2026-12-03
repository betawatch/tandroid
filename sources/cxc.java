// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class cxc extends View {
    public boolean a;
    public final /* synthetic */ exc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxc(exc excVar, Context context) {
        super(context);
        this.b = excVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        float f = 336.0f;
        float f2 = 205.0f;
        canvas.scale(getWidth() / 336.0f, getHeight() / 205.0f);
        exc excVar = this.b;
        axc axcVar = excVar.b;
        int i = 0;
        if (axcVar != null) {
            axcVar.g(canvas, !excVar.a && this.a);
        }
        axc axcVar2 = excVar.b;
        if (axcVar2 != null && !excVar.a) {
            axcVar2.f(canvas);
        }
        axc axcVar3 = excVar.b;
        if (axcVar3 != null) {
            RectF rectF = axcVar3.g;
            Paint paint = axcVar3.d;
            double radians = Math.toRadians((axcVar3.T * 3.6d) - (axcVar3.S * 3.2d)) - 2.0420352248333655d;
            float cos = (float) Math.cos(radians);
            float sin = (float) Math.sin(radians);
            float abs = ((Math.abs(sin) * 205.0f) + (Math.abs(cos) * 336.0f)) * 0.5f;
            while (true) {
                float f3 = 0.8f;
                if (i >= 3) {
                    break;
                }
                if (i == 0) {
                    f3 = 0.66f;
                } else if (i != 1) {
                    f3 = 0.92f;
                }
                float f4 = i == 0 ? 0.4f : i == 1 ? 0.24f : 0.1f;
                float f5 = f;
                float f6 = f2;
                int rgb = Color.rgb(Math.round(Color.red(axcVar3.g0) * f3), Math.round(Color.green(axcVar3.g0) * f3), Math.round(Color.blue(axcVar3.g0) * f3));
                int f7 = lo2.f(0.45f, axcVar3.g0, axcVar3.h0);
                int f8 = lo2.f(f4, axcVar3.h0, -1);
                float f9 = cos * abs;
                float f10 = sin * abs;
                paint.setShader(new LinearGradient(168.0f - f9, 102.5f - f10, f9 + 168.0f, f10 + 102.5f, new int[]{rgb, rgb, f7, f8, f8}, new float[]{0.0f, 0.32f, 0.53f, 0.76f, 1.0f}, Shader.TileMode.CLAMP));
                float f11 = i == 0 ? 0.3f : i == 1 ? 0.88f : 1.47f;
                paint.setStrokeWidth(i == 0 ? 0.6f : i == 1 ? 1.0f : 0.43f);
                rectF.set(f11, f11, f5 - f11, f6 - f11);
                float f12 = 25.2f - f11;
                canvas.drawRoundRect(rectF, f12, f12, paint);
                i++;
                f = f5;
                f2 = f6;
            }
            float c = axc.c(((float) Math.sin(Math.toRadians(axcVar3.T))) * 1.7f);
            float c2 = axc.c((-((float) Math.sin(Math.toRadians(axcVar3.T)))) * 1.7f);
            int f13 = lo2.f(0.38f, axcVar3.h0, -1);
            paint.setShader(new LinearGradient(0.0f, 102.5f, 336.0f, 102.5f, new int[]{axc.a(c2 * 0.8f, f13), axc.a(c2 * 0.38f, f13), axc.a(0.0f, f13), axc.a(0.0f, f13), axc.a(0.38f * c, f13), axc.a(c * 0.8f, f13)}, new float[]{0.0f, 0.15f, 0.34f, 0.66f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setStrokeWidth(1.05f);
            rectF.set(0.95f, 0.95f, 335.05f, 204.05f);
            canvas.drawRoundRect(rectF, 24.25f, 24.25f, paint);
            paint.setShader(null);
        }
        canvas.restoreToCount(save);
    }
}
