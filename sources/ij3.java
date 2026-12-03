// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij3 implements sm5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ij3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // sm5
    public final void a(mkb mkbVar, RectF rectF) {
        byte b = this.a;
        mkbVar.b = true;
    }

    @Override // sm5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = (rl3) eVar;
                kl3 kl3Var = (kl3) frameLayout;
                PointF pointF = (PointF) obj;
                yk3 yk3Var = rl3Var.D0;
                int i = 0;
                int alpha = yk3Var != null ? (int) (yk3Var.getAlpha() * 255.0f) : 0;
                ql3[] ql3VarArr = rl3Var.f0;
                int length = ql3VarArr.length;
                while (i < length) {
                    ql3 ql3Var = ql3VarArr[i];
                    if (ql3Var != null && ql3Var.getVisibility() == 0 && ql3Var.getAlpha() > 0.0f) {
                        float t3 = rl3Var.t3();
                        if (ql3Var.G != null && t3 > 0.0f) {
                            if (!yoc.b(ql3Var.a, kl3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                ql3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            nl3 nl3Var = ql3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            rl0.b(nl3Var, canvas2, rectF2, nl3Var, kl3Var, 255 - alpha);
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
                yk3 yk3Var2 = rl3Var.D0;
                if (yk3Var2 != null && yk3Var2.getVisibility() == 0 && rl3Var.D0.getAlpha() > 0.0f) {
                    yk3 yk3Var3 = rl3Var.D0;
                    rl0.b(yk3Var3, canvas3, rectF3, yk3Var3, kl3Var, alpha);
                    break;
                }
                break;
            default:
                o7b o7bVar = (o7b) eVar;
                rd rdVar = (rd) obj;
                n6b n6bVar = o7bVar.T;
                if (n6bVar != null) {
                    rl0.a(n6bVar, canvas, rectF, n6bVar, frameLayout);
                }
                uh1 uh1Var = o7bVar.j0;
                if (uh1Var != null) {
                    lc9 lc9Var = uh1Var.G;
                    rl0.a(lc9Var, canvas, rectF, lc9Var, frameLayout);
                }
                jk1 jk1Var = o7bVar.k0;
                if (jk1Var != null && jk1Var.getParent() == o7bVar.i0 && o7bVar.k0.getVisibility() == 0) {
                    o7bVar.k0.d(canvas, rectF, rdVar);
                    break;
                }
                break;
        }
    }
}
