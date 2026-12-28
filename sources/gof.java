// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class gof extends View {
    public boolean a;
    public final /* synthetic */ iof b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gof(iof iofVar, Context context) {
        super(context);
        this.b = iofVar;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int save = canvas.save();
        float f = 336.0f;
        float f2 = 205.0f;
        canvas.scale(getWidth() / 336.0f, getHeight() / 205.0f);
        iof iofVar = this.b;
        eof eofVar = iofVar.b;
        int i = 0;
        if (eofVar != null) {
            eofVar.g(canvas, !iofVar.a && this.a);
        }
        eof eofVar2 = iofVar.b;
        if (eofVar2 != null && !iofVar.a) {
            eofVar2.f(canvas);
        }
        eof eofVar3 = iofVar.b;
        if (eofVar3 != null) {
            RectF rectF = eofVar3.g;
            Paint paint = eofVar3.d;
            double radians = Math.toRadians((eofVar3.T * 3.6d) - (eofVar3.S * 3.2d)) - 2.0420352248333655d;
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
                int rgb = Color.rgb(Math.round(Color.red(eofVar3.g0) * f3), Math.round(Color.green(eofVar3.g0) * f3), Math.round(Color.blue(eofVar3.g0) * f3));
                int f7 = ro2.f(0.45f, eofVar3.g0, eofVar3.h0);
                int f8 = ro2.f(f4, eofVar3.h0, -1);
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
            float c = eof.c(((float) Math.sin(Math.toRadians(eofVar3.T))) * 1.7f);
            float c2 = eof.c((-((float) Math.sin(Math.toRadians(eofVar3.T)))) * 1.7f);
            int f13 = ro2.f(0.38f, eofVar3.h0, -1);
            paint.setShader(new LinearGradient(0.0f, 102.5f, 336.0f, 102.5f, new int[]{eof.a(c2 * 0.8f, f13), eof.a(c2 * 0.38f, f13), eof.a(0.0f, f13), eof.a(0.0f, f13), eof.a(0.38f * c, f13), eof.a(c * 0.8f, f13)}, new float[]{0.0f, 0.15f, 0.34f, 0.66f, 0.85f, 1.0f}, Shader.TileMode.CLAMP));
            paint.setStrokeWidth(1.05f);
            rectF.set(0.95f, 0.95f, 335.05f, 204.05f);
            canvas.drawRoundRect(rectF, 24.25f, 24.25f, paint);
            paint.setShader(null);
        }
        canvas.restoreToCount(save);
    }
}
