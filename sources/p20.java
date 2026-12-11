// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p20 implements av3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // av3
    public final void a(zxa zxaVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p30) obj).I1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                e41 e41Var = (e41) obj;
                e41Var.p = (int) f;
                e41Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((i31) obj).getWidth()) {
                    zxaVar.d();
                    break;
                }
                break;
            case 3:
                u52 u52Var = (u52) obj;
                u52Var.y0 = f;
                u52Var.A0();
                break;
            case 4:
                so4 so4Var = (so4) obj;
                float f3 = f / 1000.0f;
                f6a f6aVar = so4Var.a;
                f6aVar.setPivotX(am.M(28.0f));
                f6aVar.setPivotY(am.M(28.0f));
                f6aVar.setScaleX(f3);
                f6aVar.setScaleY(f3);
                f6aVar.setAlpha(i2f.a(f3, 0.0f, 1.0f));
                so4Var.invalidate();
                break;
            case 5:
                l46 l46Var = (l46) obj;
                float f4 = f / 1000.0f;
                l46Var.d1 = f4;
                e38 e38Var = l46Var.V0;
                e38Var.setAlpha(f4);
                e38Var.invalidate();
                l46Var.D0.invalidate();
                l46Var.U0.getTypefaceCell().setAlpha(1.0f - l46Var.d1);
                break;
            case 6:
                bn6 bn6Var = ((nn6) obj).c0;
                if (bn6Var != null) {
                    int i = bn6.G;
                    View view = bn6Var.c;
                    ViewGroup viewGroup = bn6Var.b;
                    PointF pointF = bn6Var.E;
                    frc.b(view, viewGroup, pointF);
                    gt4 gt4Var = bn6Var.h;
                    gt4Var.setTranslationX(pointF.x);
                    gt4Var.setTranslationY(pointF.y);
                    bn6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                js7 js7Var = (js7) obj;
                boolean z = js7Var.d;
                float f5 = js7Var.b;
                if (!z ? f > f5 : f < f5) {
                    js7Var.e = true;
                    js7Var.c.d();
                    break;
                } else {
                    js7Var.a = f;
                    js7Var.g.z1();
                    break;
                }
                break;
            case 8:
                m48 m48Var = (m48) obj;
                float f6 = f / 1000.0f;
                m48Var.T0 = f6;
                e38 e38Var2 = m48Var.M0;
                e38Var2.setAlpha(f6);
                e38Var2.invalidate();
                m48Var.u0.invalidate();
                m48Var.L0.getTypefaceCell().setAlpha(1.0f - m48Var.T0);
                break;
            case 9:
                ((xm7) obj).z();
                break;
            case 10:
                ia8 ia8Var = (ia8) obj;
                float f7 = f / 100.0f;
                ia8Var.b = f7;
                TextView textView = ia8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                ia8Var.invalidate();
                break;
            case 11:
                ik8 ik8Var = (ik8) obj;
                ik8Var.c0 = f;
                ik8Var.e0 = f2;
                ik8Var.G();
                break;
            case 12:
                al8 al8Var = (al8) obj;
                int M = al8Var.e > al8Var.f ? am.M(48.0f) : 0;
                boc bocVar = al8Var.s.q3;
                int measuredWidth = (int) (((al8Var.getMeasuredWidth() - am.M(16.0f)) - f) - M);
                int measuredHeight = al8Var.getMeasuredHeight();
                bocVar.h = measuredWidth;
                bocVar.i = measuredHeight;
                View view2 = bocVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                sk3 sk3Var = (sk3) obj;
                sk3Var.E = f / 1000.0f;
                sk3Var.invalidate();
                break;
            case 14:
                ((ty9) obj).k(f);
                break;
            case 15:
                t5a t5aVar = (t5a) obj;
                boc bocVar2 = t5aVar.r.P;
                int measuredWidth2 = (int) (((t5aVar.getMeasuredWidth() - am.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = t5aVar.getMeasuredHeight();
                bocVar2.h = measuredWidth2;
                bocVar2.i = measuredHeight2;
                View view3 = bocVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                jma jmaVar = (jma) obj;
                float f8 = f / 1000.0f;
                kua kuaVar = jmaVar.c;
                kuaVar.setAlpha(f8);
                a99 a99Var = jmaVar.b;
                float f9 = 1.0f - f8;
                a99Var.setAlpha(f9);
                kuaVar.setTranslationX(f9 * (-am.M(10.0f)));
                a99Var.setTranslationX(f8 * am.M(10.0f));
                break;
            case 17:
                pfb pfbVar = (pfb) obj;
                pfbVar.d0 = f;
                pfbVar.f0 = f2;
                break;
            case 18:
                rac racVar = (rac) obj;
                racVar.L = f;
                racVar.c();
                break;
            case 19:
                v1d v1dVar = (v1d) obj;
                v1dVar.e = f;
                v1dVar.setScaleX(f);
                v1dVar.setScaleY(f);
                break;
            case 20:
                p2d p2dVar = (p2d) obj;
                p2dVar.c0 = f;
                p2dVar.H0();
                break;
            default:
                ((o2d) obj).d.setConversionWobble(f);
                break;
        }
    }
}
