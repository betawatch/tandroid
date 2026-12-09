// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class tzc extends View {
    public boolean a;
    public final /* synthetic */ vzc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tzc(vzc vzcVar, Context context) {
        super(context);
        this.b = vzcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        float f = 336.0f;
        float f2 = 205.0f;
        canvas.scale(getWidth() / 336.0f, getHeight() / 205.0f);
        vzc vzcVar = this.b;
        qzc qzcVar = vzcVar.b;
        int i = 0;
        if (qzcVar != null) {
            qzcVar.g(canvas, !vzcVar.a && this.a);
        }
        qzc qzcVar2 = vzcVar.b;
        if (qzcVar2 != null && !vzcVar.a) {
            qzcVar2.f(canvas);
        }
        qzc qzcVar3 = vzcVar.b;
        if (qzcVar3 != null) {
            RectF rectF = qzcVar3.g;
            Paint paint = qzcVar3.d;
            double radians = Math.toRadians((qzcVar3.T * 3.6d) - (qzcVar3.S * 3.2d)) - 2.0420352248333655d;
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
                int rgb = Color.rgb(Math.round(Color.red(qzcVar3.g0) * f3), Math.round(Color.green(qzcVar3.g0) * f3), Math.round(Color.blue(qzcVar3.g0) * f3));
                int f7 = vo2.f(0.45f, qzcVar3.g0, qzcVar3.h0);
                int f8 = vo2.f(f4, qzcVar3.h0, -1);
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
            float c = qzc.c(((float) Math.sin(Math.toRadians(qzcVar3.T))) * 1.7f);
            float c2 = qzc.c((-((float) Math.sin(Math.toRadians(qzcVar3.T)))) * 1.7f);
            int f13 = vo2.f(0.38f, qzcVar3.h0, -1);
            paint.setShader(new LinearGradient(0.0f, 102.5f, 336.0f, 102.5f, new int[]{qzc.a(c2 * 0.8f, f13), qzc.a(c2 * 0.38f, f13), qzc.a(0.0f, f13), qzc.a(0.0f, f13), qzc.a(0.38f * c, f13), qzc.a(c * 0.8f, f13)}, new float[]{0.0f, 0.15f, 0.34f, 0.66f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setStrokeWidth(1.05f);
            rectF.set(0.95f, 0.95f, 335.05f, 204.05f);
            canvas.drawRoundRect(rectF, 24.25f, 24.25f, paint);
            paint.setShader(null);
        }
        canvas.restoreToCount(save);
    }
}
