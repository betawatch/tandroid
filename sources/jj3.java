// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj3 implements um5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ jj3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // um5
    public final void a(nkb nkbVar, RectF rectF) {
        byte b = this.a;
        nkbVar.b = true;
    }

    @Override // um5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                sl3 sl3Var = (sl3) eVar;
                ll3 ll3Var = (ll3) frameLayout;
                PointF pointF = (PointF) obj;
                zk3 zk3Var = sl3Var.D0;
                int i = 0;
                int alpha = zk3Var != null ? (int) (zk3Var.getAlpha() * 255.0f) : 0;
                rl3[] rl3VarArr = sl3Var.f0;
                int length = rl3VarArr.length;
                while (i < length) {
                    rl3 rl3Var = rl3VarArr[i];
                    if (rl3Var != null && rl3Var.getVisibility() == 0 && rl3Var.getAlpha() > 0.0f) {
                        float t3 = sl3Var.t3();
                        if (rl3Var.G != null && t3 > 0.0f) {
                            if (!zoc.b(rl3Var.a, ll3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                rl3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            ol3 ol3Var = rl3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            sl0.b(ol3Var, canvas2, rectF2, ol3Var, ll3Var, 255 - alpha);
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
                zk3 zk3Var2 = sl3Var.D0;
                if (zk3Var2 != null && zk3Var2.getVisibility() == 0 && sl3Var.D0.getAlpha() > 0.0f) {
                    zk3 zk3Var3 = sl3Var.D0;
                    sl0.b(zk3Var3, canvas3, rectF3, zk3Var3, ll3Var, alpha);
                    break;
                }
                break;
            default:
                p7b p7bVar = (p7b) eVar;
                sd sdVar = (sd) obj;
                o6b o6bVar = p7bVar.T;
                if (o6bVar != null) {
                    sl0.a(o6bVar, canvas, rectF, o6bVar, frameLayout);
                }
                vh1 vh1Var = p7bVar.j0;
                if (vh1Var != null) {
                    mc9 mc9Var = vh1Var.G;
                    sl0.a(mc9Var, canvas, rectF, mc9Var, frameLayout);
                }
                kk1 kk1Var = p7bVar.k0;
                if (kk1Var != null && kk1Var.getParent() == p7bVar.i0 && p7bVar.k0.getVisibility() == 0) {
                    p7bVar.k0.d(canvas, rectF, sdVar);
                    break;
                }
                break;
        }
    }
}
