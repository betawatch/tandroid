// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ai3 implements jk5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ai3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // jk5
    public final void b(lcb lcbVar, RectF rectF) {
        byte b = this.a;
        lcbVar.b = true;
    }

    @Override // jk5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = (dk3) eVar;
                wj3 wj3Var = (wj3) frameLayout;
                PointF pointF = (PointF) obj;
                mj3 mj3Var = dk3Var.G0;
                int i = 0;
                int alpha = mj3Var != null ? (int) (mj3Var.getAlpha() * 255.0f) : 0;
                ck3[] ck3VarArr = dk3Var.i0;
                int length = ck3VarArr.length;
                while (i < length) {
                    ck3 ck3Var = ck3VarArr[i];
                    if (ck3Var != null && ck3Var.getVisibility() == 0 && ck3Var.getAlpha() > 0.0f) {
                        float A3 = dk3Var.A3();
                        if (ck3Var.J != null && A3 > 0.0f) {
                            if (!vrf.b(ck3Var.a, wj3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                ck3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            zj3 zj3Var = ck3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            mm0.b(zj3Var, canvas2, rectF2, zj3Var, wj3Var, 255 - alpha);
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
                mj3 mj3Var2 = dk3Var.G0;
                if (mj3Var2 != null && mj3Var2.getVisibility() == 0 && dk3Var.G0.getAlpha() > 0.0f) {
                    mj3 mj3Var3 = dk3Var.G0;
                    mm0.b(mj3Var3, canvas3, rectF3, mj3Var3, wj3Var, alpha);
                    break;
                }
                break;
            default:
                tza tzaVar = (tza) eVar;
                df dfVar = (df) obj;
                eu5 eu5Var = tzaVar.W;
                if (eu5Var != null) {
                    mm0.a(eu5Var, canvas, rectF, eu5Var, frameLayout);
                }
                mh1 mh1Var = tzaVar.m0;
                if (mh1Var != null) {
                    a89 a89Var = mh1Var.J;
                    mm0.a(a89Var, canvas, rectF, a89Var, frameLayout);
                }
                zj1 zj1Var = tzaVar.n0;
                if (zj1Var != null && zj1Var.getParent() == tzaVar.l0 && tzaVar.n0.getVisibility() == 0) {
                    tzaVar.n0.d(canvas, rectF, dfVar);
                    break;
                }
                break;
        }
    }
}
