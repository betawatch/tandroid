// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s10 implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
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
                    tuaVar.d();
                    break;
                }
                break;
            case 3:
                c52 c52Var = (c52) obj;
                c52Var.y0 = f;
                c52Var.A0();
                break;
            case 4:
                kn4 kn4Var = (kn4) obj;
                float f3 = f / 1000.0f;
                rt rtVar = kn4Var.a;
                rtVar.setPivotX(gl.M(28.0f));
                rtVar.setPivotY(gl.M(28.0f));
                rtVar.setScaleX(f3);
                rtVar.setScaleY(f3);
                rtVar.setAlpha(aze.a(f3, 0.0f, 1.0f));
                kn4Var.invalidate();
                break;
            case 5:
                z16 z16Var = (z16) obj;
                float f4 = f / 1000.0f;
                z16Var.t1 = f4;
                f08 f08Var = z16Var.l1;
                f08Var.setAlpha(f4);
                f08Var.invalidate();
                z16Var.T0.invalidate();
                z16Var.k1.getTypefaceCell().setAlpha(1.0f - z16Var.t1);
                break;
            case 6:
                lk6 lk6Var = ((yk6) obj).c0;
                if (lk6Var != null) {
                    int i = lk6.G;
                    View view = lk6Var.c;
                    ViewGroup viewGroup = lk6Var.b;
                    PointF pointF = lk6Var.E;
                    aoc.b(view, viewGroup, pointF);
                    yr4 yr4Var = lk6Var.h;
                    yr4Var.setTranslationX(pointF.x);
                    yr4Var.setTranslationY(pointF.y);
                    lk6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                eq7 eq7Var = (eq7) obj;
                boolean z = eq7Var.d;
                float f5 = eq7Var.b;
                if (!z ? f > f5 : f < f5) {
                    eq7Var.e = true;
                    eq7Var.c.d();
                    break;
                } else {
                    eq7Var.a = f;
                    eq7Var.f.M0();
                    break;
                }
                break;
            case 8:
                l18 l18Var = (l18) obj;
                float f6 = f / 1000.0f;
                l18Var.j1 = f6;
                f08 f08Var2 = l18Var.c1;
                f08Var2.setAlpha(f6);
                f08Var2.invalidate();
                l18Var.K0.invalidate();
                l18Var.b1.getTypefaceCell().setAlpha(1.0f - l18Var.j1);
                break;
            case 9:
                ((tk7) obj).x();
                break;
            case 10:
                g78 g78Var = (g78) obj;
                float f7 = f / 100.0f;
                g78Var.b = f7;
                TextView textView = g78Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                g78Var.invalidate();
                break;
            case 11:
                fh8 fh8Var = (fh8) obj;
                fh8Var.c0 = f;
                fh8Var.e0 = f2;
                fh8Var.G();
                break;
            case 12:
                wh8 wh8Var = (wh8) obj;
                int M = wh8Var.e > wh8Var.f ? gl.M(48.0f) : 0;
                wkc wkcVar = wh8Var.s.q3;
                int measuredWidth = (int) (((wh8Var.getMeasuredWidth() - gl.M(16.0f)) - f) - M);
                int measuredHeight = wh8Var.getMeasuredHeight();
                wkcVar.h = measuredWidth;
                wkcVar.i = measuredHeight;
                View view2 = wkcVar.v;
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
                ((wv9) obj).k(f);
                break;
            case 15:
                y2a y2aVar = (y2a) obj;
                wkc wkcVar2 = y2aVar.r.P;
                int measuredWidth2 = (int) (((y2aVar.getMeasuredWidth() - gl.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = y2aVar.getMeasuredHeight();
                wkcVar2.h = measuredWidth2;
                wkcVar2.i = measuredHeight2;
                View view3 = wkcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                lja ljaVar = (lja) obj;
                float f8 = f / 1000.0f;
                dra draVar = ljaVar.c;
                draVar.setAlpha(f8);
                s59 s59Var = ljaVar.b;
                float f9 = 1.0f - f8;
                s59Var.setAlpha(f9);
                draVar.setTranslationX(f9 * (-gl.M(10.0f)));
                s59Var.setTranslationX(f8 * gl.M(10.0f));
                break;
            case 17:
                hcb hcbVar = (hcb) obj;
                hcbVar.d0 = f;
                hcbVar.f0 = f2;
                break;
            case 18:
                o7c o7cVar = (o7c) obj;
                o7cVar.L = f;
                o7cVar.c();
                break;
            case 19:
                tyc tycVar = (tyc) obj;
                tycVar.e = f;
                tycVar.setScaleX(f);
                tycVar.setScaleY(f);
                break;
            case 20:
                nzc nzcVar = (nzc) obj;
                nzcVar.c0 = f;
                nzcVar.F0();
                break;
            default:
                ((mzc) obj).d.setConversionWobble(f);
                break;
        }
    }
}
