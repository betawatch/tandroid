// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class cuc extends View {
    public boolean a;
    public final /* synthetic */ euc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cuc(euc eucVar, Context context) {
        super(context);
        this.b = eucVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        float f = 336.0f;
        float f2 = 205.0f;
        canvas.scale(getWidth() / 336.0f, getHeight() / 205.0f);
        euc eucVar = this.b;
        auc aucVar = eucVar.b;
        int i = 0;
        if (aucVar != null) {
            aucVar.g(canvas, !eucVar.a && this.a);
        }
        auc aucVar2 = eucVar.b;
        if (aucVar2 != null && !eucVar.a) {
            aucVar2.f(canvas);
        }
        auc aucVar3 = eucVar.b;
        if (aucVar3 != null) {
            RectF rectF = aucVar3.g;
            Paint paint = aucVar3.d;
            double radians = Math.toRadians((aucVar3.T * 3.6d) - (aucVar3.S * 3.2d)) - 2.0420352248333655d;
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
                int rgb = Color.rgb(Math.round(Color.red(aucVar3.g0) * f3), Math.round(Color.green(aucVar3.g0) * f3), Math.round(Color.blue(aucVar3.g0) * f3));
                int f7 = co2.f(0.45f, aucVar3.g0, aucVar3.h0);
                int f8 = co2.f(f4, aucVar3.h0, -1);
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
            float c = auc.c(((float) Math.sin(Math.toRadians(aucVar3.T))) * 1.7f);
            float c2 = auc.c((-((float) Math.sin(Math.toRadians(aucVar3.T)))) * 1.7f);
            int f13 = co2.f(0.38f, aucVar3.h0, -1);
            paint.setShader(new LinearGradient(0.0f, 102.5f, 336.0f, 102.5f, new int[]{auc.a(c2 * 0.8f, f13), auc.a(c2 * 0.38f, f13), auc.a(0.0f, f13), auc.a(0.0f, f13), auc.a(0.38f * c, f13), auc.a(c * 0.8f, f13)}, new float[]{0.0f, 0.15f, 0.34f, 0.66f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setStrokeWidth(1.05f);
            rectF.set(0.95f, 0.95f, 335.05f, 204.05f);
            canvas.drawRoundRect(rectF, 24.25f, 24.25f, paint);
            paint.setShader(null);
        }
        canvas.restoreToCount(save);
    }
}
