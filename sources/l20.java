// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class l20 implements yu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((l30) obj).I1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                z31 z31Var = (z31) obj;
                z31Var.p = (int) f;
                z31Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((d31) obj).getWidth()) {
                    jxaVar.d();
                    break;
                }
                break;
            case 3:
                u52 u52Var = (u52) obj;
                u52Var.y0 = f;
                u52Var.A0();
                break;
            case 4:
                oo4 oo4Var = (oo4) obj;
                float f3 = f / 1000.0f;
                ku kuVar = oo4Var.a;
                kuVar.setPivotX(ul.M(28.0f));
                kuVar.setPivotY(ul.M(28.0f));
                kuVar.setScaleX(f3);
                kuVar.setScaleY(f3);
                kuVar.setAlpha(t1f.a(f3, 0.0f, 1.0f));
                oo4Var.invalidate();
                break;
            case 5:
                i36 i36Var = (i36) obj;
                float f4 = f / 1000.0f;
                i36Var.d1 = f4;
                k28 k28Var = i36Var.V0;
                k28Var.setAlpha(f4);
                k28Var.invalidate();
                i36Var.D0.invalidate();
                i36Var.U0.getTypefaceCell().setAlpha(1.0f - i36Var.d1);
                break;
            case 6:
                wl6 wl6Var = ((im6) obj).c0;
                if (wl6Var != null) {
                    int i = wl6.G;
                    View view = wl6Var.c;
                    ViewGroup viewGroup = wl6Var.b;
                    PointF pointF = wl6Var.E;
                    wqc.b(view, viewGroup, pointF);
                    ct4 ct4Var = wl6Var.h;
                    ct4Var.setTranslationX(pointF.x);
                    ct4Var.setTranslationY(pointF.y);
                    wl6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                or7 or7Var = (or7) obj;
                boolean z = or7Var.d;
                float f5 = or7Var.b;
                if (!z ? f > f5 : f < f5) {
                    or7Var.e = true;
                    or7Var.c.d();
                    break;
                } else {
                    or7Var.a = f;
                    or7Var.g.u1();
                    break;
                }
                break;
            case 8:
                q38 q38Var = (q38) obj;
                float f6 = f / 1000.0f;
                q38Var.T0 = f6;
                k28 k28Var2 = q38Var.M0;
                k28Var2.setAlpha(f6);
                k28Var2.invalidate();
                q38Var.u0.invalidate();
                q38Var.L0.getTypefaceCell().setAlpha(1.0f - q38Var.T0);
                break;
            case 9:
                ((em7) obj).z();
                break;
            case 10:
                m98 m98Var = (m98) obj;
                float f7 = f / 100.0f;
                m98Var.b = f7;
                TextView textView = m98Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                m98Var.invalidate();
                break;
            case 11:
                lj8 lj8Var = (lj8) obj;
                lj8Var.c0 = f;
                lj8Var.e0 = f2;
                lj8Var.G();
                break;
            case 12:
                ck8 ck8Var = (ck8) obj;
                int M = ck8Var.e > ck8Var.f ? ul.M(48.0f) : 0;
                qnc qncVar = ck8Var.s.q3;
                int measuredWidth = (int) (((ck8Var.getMeasuredWidth() - ul.M(16.0f)) - f) - M);
                int measuredHeight = ck8Var.getMeasuredHeight();
                qncVar.h = measuredWidth;
                qncVar.i = measuredHeight;
                View view2 = qncVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                pk3 pk3Var = (pk3) obj;
                pk3Var.E = f / 1000.0f;
                pk3Var.invalidate();
                break;
            case 14:
                ((gy9) obj).k(f);
                break;
            case 15:
                h5a h5aVar = (h5a) obj;
                qnc qncVar2 = h5aVar.r.P;
                int measuredWidth2 = (int) (((h5aVar.getMeasuredWidth() - ul.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = h5aVar.getMeasuredHeight();
                qncVar2.h = measuredWidth2;
                qncVar2.i = measuredHeight2;
                View view3 = qncVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                tla tlaVar = (tla) obj;
                float f8 = f / 1000.0f;
                tta ttaVar = tlaVar.c;
                ttaVar.setAlpha(f8);
                e89 e89Var = tlaVar.b;
                float f9 = 1.0f - f8;
                e89Var.setAlpha(f9);
                ttaVar.setTranslationX(f9 * (-ul.M(10.0f)));
                e89Var.setTranslationX(f8 * ul.M(10.0f));
                break;
            case 17:
                zeb zebVar = (zeb) obj;
                zebVar.d0 = f;
                zebVar.f0 = f2;
                break;
            case 18:
                dac dacVar = (dac) obj;
                dacVar.L = f;
                dacVar.c();
                break;
            case 19:
                l1d l1dVar = (l1d) obj;
                l1dVar.e = f;
                l1dVar.setScaleX(f);
                l1dVar.setScaleY(f);
                break;
            case 20:
                e2d e2dVar = (e2d) obj;
                e2dVar.c0 = f;
                e2dVar.G0();
                break;
            default:
                ((d2d) obj).d.setConversionWobble(f);
                break;
        }
    }
}
