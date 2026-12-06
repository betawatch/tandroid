// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj3 implements hn5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oj3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // hn5
    public final void a(imb imbVar, RectF rectF) {
        byte b = this.a;
        imbVar.b = true;
    }

    @Override // hn5
    public final void f(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var = (xl3) eVar;
                ql3 ql3Var = (ql3) frameLayout;
                PointF pointF = (PointF) obj;
                el3 el3Var = xl3Var.D0;
                int i = 0;
                int alpha = el3Var != null ? (int) (el3Var.getAlpha() * 255.0f) : 0;
                wl3[] wl3VarArr = xl3Var.f0;
                int length = wl3VarArr.length;
                while (i < length) {
                    wl3 wl3Var = wl3VarArr[i];
                    if (wl3Var != null && wl3Var.getVisibility() == 0 && wl3Var.getAlpha() > 0.0f) {
                        float s3 = xl3Var.s3();
                        if (wl3Var.G != null && s3 > 0.0f) {
                            if (!wqc.b(wl3Var.a, ql3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                wl3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            tl3 tl3Var = wl3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            yl0.b(tl3Var, canvas2, rectF2, tl3Var, ql3Var, 255 - alpha);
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
                el3 el3Var2 = xl3Var.D0;
                if (el3Var2 != null && el3Var2.getVisibility() == 0 && xl3Var.D0.getAlpha() > 0.0f) {
                    el3 el3Var3 = xl3Var.D0;
                    yl0.b(el3Var3, canvas3, rectF3, el3Var3, ql3Var, alpha);
                    break;
                }
                break;
            default:
                l9b l9bVar = (l9b) eVar;
                yd ydVar = (yd) obj;
                l8b l8bVar = l9bVar.T;
                if (l8bVar != null) {
                    yl0.a(l8bVar, canvas, rectF, l8bVar, frameLayout);
                }
                ai1 ai1Var = l9bVar.j0;
                if (ai1Var != null) {
                    ce9 ce9Var = ai1Var.G;
                    yl0.a(ce9Var, canvas, rectF, ce9Var, frameLayout);
                }
                pk1 pk1Var = l9bVar.k0;
                if (pk1Var != null && pk1Var.getParent() == l9bVar.i0 && l9bVar.k0.getVisibility() == 0) {
                    l9bVar.k0.d(canvas, rectF, ydVar);
                    break;
                }
                break;
        }
    }
}
