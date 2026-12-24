// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk3 implements vp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ FrameLayout c;
    public final /* synthetic */ Object d;

    public /* synthetic */ fk3(e eVar, FrameLayout frameLayout, Object obj, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = frameLayout;
        this.d = obj;
    }

    @Override // vp5
    public final void a(erb erbVar, RectF rectF) {
        byte b = this.a;
        erbVar.b = true;
    }

    @Override // vp5
    public final void e(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        RectF rectF2;
        byte b = this.a;
        Object obj = this.d;
        FrameLayout frameLayout = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                om3 om3Var = (om3) eVar;
                hm3 hm3Var = (hm3) frameLayout;
                PointF pointF = (PointF) obj;
                ul3 ul3Var = om3Var.D0;
                int i = 0;
                int alpha = ul3Var != null ? (int) (ul3Var.getAlpha() * 255.0f) : 0;
                nm3[] nm3VarArr = om3Var.f0;
                int length = nm3VarArr.length;
                while (i < length) {
                    nm3 nm3Var = nm3VarArr[i];
                    if (nm3Var != null && nm3Var.getVisibility() == 0 && nm3Var.getAlpha() > 0.0f) {
                        float t3 = om3Var.t3();
                        if (nm3Var.G != null && t3 > 0.0f) {
                            if (!rwc.b(nm3Var.a, hm3Var, pointF)) {
                                break;
                            } else {
                                canvas.save();
                                canvas.clipRect(rectF);
                                canvas.translate(pointF.x, pointF.y);
                                nm3Var.a.dispatchDraw(canvas);
                                canvas.restore();
                            }
                        } else {
                            km3 km3Var = nm3Var.a;
                            canvas2 = canvas;
                            rectF2 = rectF;
                            dm0.b(km3Var, canvas2, rectF2, km3Var, hm3Var, 255 - alpha);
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
                ul3 ul3Var2 = om3Var.D0;
                if (ul3Var2 != null && ul3Var2.getVisibility() == 0 && om3Var.D0.getAlpha() > 0.0f) {
                    ul3 ul3Var3 = om3Var.D0;
                    dm0.b(ul3Var3, canvas3, rectF3, ul3Var3, hm3Var, alpha);
                    break;
                }
                break;
            default:
                pdb pdbVar = (pdb) eVar;
                fe feVar = (fe) obj;
                pcb pcbVar = pdbVar.T;
                if (pcbVar != null) {
                    dm0.a(pcbVar, canvas, rectF, pcbVar, frameLayout);
                }
                ci1 ci1Var = pdbVar.j0;
                if (ci1Var != null) {
                    bi9 bi9Var = ci1Var.G;
                    dm0.a(bi9Var, canvas, rectF, bi9Var, frameLayout);
                }
                sk1 sk1Var = pdbVar.k0;
                if (sk1Var != null && sk1Var.getParent() == pdbVar.i0 && pdbVar.k0.getVisibility() == 0) {
                    pdbVar.k0.d(canvas, rectF, feVar);
                    break;
                }
                break;
        }
    }
}
