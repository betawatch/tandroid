// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s10 implements yt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yt3
    public final void a(uua uuaVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((s20) obj).I1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                h31 h31Var = (h31) obj;
                h31Var.p = (int) f;
                h31Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((l21) obj).getWidth()) {
                    uuaVar.d();
                    break;
                }
                break;
            case 3:
                c52 c52Var = (c52) obj;
                c52Var.y0 = f;
                c52Var.A0();
                break;
            case 4:
                jn4 jn4Var = (jn4) obj;
                float f3 = f / 1000.0f;
                rt rtVar = jn4Var.a;
                rtVar.setPivotX(gl.M(28.0f));
                rtVar.setPivotY(gl.M(28.0f));
                rtVar.setScaleX(f3);
                rtVar.setScaleY(f3);
                rtVar.setAlpha(bze.a(f3, 0.0f, 1.0f));
                jn4Var.invalidate();
                break;
            case 5:
                y16 y16Var = (y16) obj;
                float f4 = f / 1000.0f;
                y16Var.t1 = f4;
                g08 g08Var = y16Var.l1;
                g08Var.setAlpha(f4);
                g08Var.invalidate();
                y16Var.T0.invalidate();
                y16Var.k1.getTypefaceCell().setAlpha(1.0f - y16Var.t1);
                break;
            case 6:
                kk6 kk6Var = ((xk6) obj).c0;
                if (kk6Var != null) {
                    int i = kk6.G;
                    View view = kk6Var.c;
                    ViewGroup viewGroup = kk6Var.b;
                    PointF pointF = kk6Var.E;
                    eoc.b(view, viewGroup, pointF);
                    xr4 xr4Var = kk6Var.h;
                    xr4Var.setTranslationX(pointF.x);
                    xr4Var.setTranslationY(pointF.y);
                    kk6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                fq7 fq7Var = (fq7) obj;
                boolean z = fq7Var.d;
                float f5 = fq7Var.b;
                if (!z ? f > f5 : f < f5) {
                    fq7Var.e = true;
                    fq7Var.c.d();
                    break;
                } else {
                    fq7Var.a = f;
                    fq7Var.f.T0();
                    break;
                }
                break;
            case 8:
                m18 m18Var = (m18) obj;
                float f6 = f / 1000.0f;
                m18Var.j1 = f6;
                g08 g08Var2 = m18Var.c1;
                g08Var2.setAlpha(f6);
                g08Var2.invalidate();
                m18Var.K0.invalidate();
                m18Var.b1.getTypefaceCell().setAlpha(1.0f - m18Var.j1);
                break;
            case 9:
                ((tk7) obj).x();
                break;
            case 10:
                h78 h78Var = (h78) obj;
                float f7 = f / 100.0f;
                h78Var.b = f7;
                TextView textView = h78Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                h78Var.invalidate();
                break;
            case 11:
                gh8 gh8Var = (gh8) obj;
                gh8Var.c0 = f;
                gh8Var.e0 = f2;
                gh8Var.G();
                break;
            case 12:
                xh8 xh8Var = (xh8) obj;
                int M = xh8Var.e > xh8Var.f ? gl.M(48.0f) : 0;
                zkc zkcVar = xh8Var.s.q3;
                int measuredWidth = (int) (((xh8Var.getMeasuredWidth() - gl.M(16.0f)) - f) - M);
                int measuredHeight = xh8Var.getMeasuredHeight();
                zkcVar.h = measuredWidth;
                zkcVar.i = measuredHeight;
                View view2 = zkcVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                qj3 qj3Var = (qj3) obj;
                qj3Var.E = f / 1000.0f;
                qj3Var.invalidate();
                break;
            case 14:
                ((xv9) obj).k(f);
                break;
            case 15:
                z2a z2aVar = (z2a) obj;
                zkc zkcVar2 = z2aVar.r.P;
                int measuredWidth2 = (int) (((z2aVar.getMeasuredWidth() - gl.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = z2aVar.getMeasuredHeight();
                zkcVar2.h = measuredWidth2;
                zkcVar2.i = measuredHeight2;
                View view3 = zkcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                mja mjaVar = (mja) obj;
                float f8 = f / 1000.0f;
                era eraVar = mjaVar.c;
                eraVar.setAlpha(f8);
                u59 u59Var = mjaVar.b;
                float f9 = 1.0f - f8;
                u59Var.setAlpha(f9);
                eraVar.setTranslationX(f9 * (-gl.M(10.0f)));
                u59Var.setTranslationX(f8 * gl.M(10.0f));
                break;
            case 17:
                icb icbVar = (icb) obj;
                icbVar.d0 = f;
                icbVar.f0 = f2;
                break;
            case 18:
                q7c q7cVar = (q7c) obj;
                q7cVar.L = f;
                q7cVar.c();
                break;
            case 19:
                uyc uycVar = (uyc) obj;
                uycVar.e = f;
                uycVar.setScaleX(f);
                uycVar.setScaleY(f);
                break;
            case 20:
                pzc pzcVar = (pzc) obj;
                pzcVar.c0 = f;
                pzcVar.G0();
                break;
            default:
                ((ozc) obj).d.setConversionWobble(f);
                break;
        }
    }
}
