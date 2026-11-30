// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class dvc extends View {
    public boolean a;
    public final /* synthetic */ fvc b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dvc(fvc fvcVar, Context context) {
        super(context);
        this.b = fvcVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        float f = 336.0f;
        float f2 = 205.0f;
        canvas.scale(getWidth() / 336.0f, getHeight() / 205.0f);
        fvc fvcVar = this.b;
        bvc bvcVar = fvcVar.b;
        int i = 0;
        if (bvcVar != null) {
            bvcVar.g(canvas, !fvcVar.a && this.a);
        }
        bvc bvcVar2 = fvcVar.b;
        if (bvcVar2 != null && !fvcVar.a) {
            bvcVar2.f(canvas);
        }
        bvc bvcVar3 = fvcVar.b;
        if (bvcVar3 != null) {
            RectF rectF = bvcVar3.g;
            Paint paint = bvcVar3.d;
            double radians = Math.toRadians((bvcVar3.T * 3.6d) - (bvcVar3.S * 3.2d)) - 2.0420352248333655d;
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
                int rgb = Color.rgb(Math.round(Color.red(bvcVar3.g0) * f3), Math.round(Color.green(bvcVar3.g0) * f3), Math.round(Color.blue(bvcVar3.g0) * f3));
                int f7 = fn2.f(0.45f, bvcVar3.g0, bvcVar3.h0);
                int f8 = fn2.f(f4, bvcVar3.h0, -1);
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
            float c = bvc.c(((float) Math.sin(Math.toRadians(bvcVar3.T))) * 1.7f);
            float c2 = bvc.c((-((float) Math.sin(Math.toRadians(bvcVar3.T)))) * 1.7f);
            int f13 = fn2.f(0.38f, bvcVar3.h0, -1);
            paint.setShader(new LinearGradient(0.0f, 102.5f, 336.0f, 102.5f, new int[]{bvc.a(c2 * 0.8f, f13), bvc.a(c2 * 0.38f, f13), bvc.a(0.0f, f13), bvc.a(0.0f, f13), bvc.a(0.38f * c, f13), bvc.a(c * 0.8f, f13)}, new float[]{0.0f, 0.15f, 0.34f, 0.66f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setStrokeWidth(1.05f);
            rectF.set(0.95f, 0.95f, 335.05f, 204.05f);
            canvas.drawRoundRect(rectF, 24.25f, 24.25f, paint);
            paint.setShader(null);
        }
        canvas.restoreToCount(save);
    }
}
