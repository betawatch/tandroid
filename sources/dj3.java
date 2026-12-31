// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj3 implements hm5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dj3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // hm5
    public final void a(thb thbVar, RectF rectF) {
        byte b = this.a;
        thbVar.b = true;
    }

    @Override // hm5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var = (jl3) eVar;
                cl3 cl3Var = (cl3) frameLayout;
                PointF pointF = (PointF) obj;
                sk3 sk3Var = jl3Var.G0;
                int i = 0;
                int alpha = sk3Var != null ? (int) (sk3Var.getAlpha() * 255.0f) : 0;
                il3[] il3VarArr = jl3Var.i0;
                int length = il3VarArr.length;
                while (i < length) {
                    il3 il3Var = il3VarArr[i];
                    if (il3Var != null && il3Var.getVisibility() == 0 && il3Var.getAlpha() > 0.0f) {
                        float A3 = jl3Var.A3();
                        if (il3Var.J != null && A3 > 0.0f) {
                            if (!xrf.b(il3Var.a, cl3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                il3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            fl3 fl3Var = il3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            pm0.b(fl3Var, canvas2, rectF2, fl3Var, cl3Var, 255 - alpha);
                            i++;
                            canvas = canvas2;
                            rectF = rectF2;
                        }
                    }
                    canvas2 = canvas;
                    rectF2 = rectF;
                    i++;
                    canvas = canvas2;
                    rectF = rectF2;
                }
                Canvas canvas3 = canvas;
                RectF rectF3 = rectF;
                sk3 sk3Var2 = jl3Var.G0;
                if (sk3Var2 != null && sk3Var2.getVisibility() == 0 && jl3Var.G0.getAlpha() > 0.0f) {
                    sk3 sk3Var3 = jl3Var.G0;
                    pm0.b(sk3Var3, canvas3, rectF3, sk3Var3, cl3Var, alpha);
                    break;
                }
                break;
            default:
                t4b t4bVar = (t4b) eVar;
                df dfVar = (df) obj;
                gw5 gw5Var = t4bVar.W;
                if (gw5Var != null) {
                    pm0.a(gw5Var, canvas, rectF, gw5Var, frameLayout);
                }
                sh1 sh1Var = t4bVar.m0;
                if (sh1Var != null) {
                    rb9 rb9Var = sh1Var.J;
                    pm0.a(rb9Var, canvas, rectF, rb9Var, frameLayout);
                }
                gk1 gk1Var = t4bVar.n0;
                if (gk1Var != null && gk1Var.getParent() == t4bVar.l0 && t4bVar.n0.getVisibility() == 0) {
                    t4bVar.n0.d(canvas, rectF, dfVar);
                    break;
                }
                break;
        }
    }
}
