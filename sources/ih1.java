// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ih1 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Canvas b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ Paint f;
    public final /* synthetic */ Bitmap h;
    public final /* synthetic */ Paint n;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ e w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ih1(e eVar, Activity activity, Canvas canvas, float f, float f2, float f3, Paint paint, Bitmap bitmap, Paint paint2, float f4, float f5, byte b) {
        super(activity);
        this.a = b;
        this.w = eVar;
        this.b = canvas;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = paint;
        this.h = bitmap;
        this.n = paint2;
        this.r = f4;
        this.s = f5;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        float f = this.s;
        float f2 = this.r;
        Bitmap bitmap = this.h;
        Paint paint = this.f;
        Canvas canvas2 = this.b;
        e eVar = this.w;
        float f3 = this.c;
        float f4 = this.d;
        float f5 = this.e;
        Paint paint2 = this.n;
        switch (b) {
            case 0:
                super.onDraw(canvas);
                yh1 yh1Var = (yh1) eVar;
                boolean z = yh1Var.K;
                float f6 = yh1Var.o0;
                if (z) {
                    if (f6 > 0.0f) {
                        canvas2.drawCircle(f3, f4, f5 * f6, paint);
                    }
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                } else {
                    canvas.drawCircle(f3, f4, (1.0f - f6) * f5, paint2);
                }
                canvas.save();
                canvas.translate(f2, f);
                yh1Var.M.draw(canvas);
                canvas.restore();
                break;
            case 1:
                super.onDraw(canvas);
                n78 n78Var = (n78) eVar;
                boolean z2 = n78Var.T;
                float f7 = n78Var.Z;
                if (z2) {
                    if (f7 > 0.0f) {
                        canvas2.drawCircle(f3, f4, f5 * f7, paint);
                    }
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                } else {
                    canvas.drawCircle(f3, f4, (1.0f - f7) * f5, paint2);
                }
                canvas.save();
                canvas.translate(f2, f);
                n78Var.L.draw(canvas);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                nub nubVar = (nub) eVar;
                boolean a = nubVar.a.a();
                float f8 = nubVar.k2;
                if (a) {
                    if (f8 > 0.0f) {
                        canvas2.drawCircle(f3, f4, f5 * f8, paint);
                    }
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
                } else {
                    canvas.drawCircle(f3, f4, (1.0f - f8) * f5, paint2);
                }
                canvas.save();
                canvas.translate(f2, f);
                nubVar.Q1.draw(canvas);
                canvas.restore();
                break;
        }
    }
}
