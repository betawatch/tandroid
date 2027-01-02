// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class d30 implements gt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d30(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((d40) obj).L1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                w31 w31Var = (w31) obj;
                w31Var.p = (int) f;
                w31Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((c31) obj).getWidth()) {
                    eoaVar.d();
                    break;
                }
                break;
            case 3:
                w32 w32Var = (w32) obj;
                w32Var.B0 = f;
                w32Var.B0();
                break;
            case 4:
                xl4 xl4Var = (xl4) obj;
                float f3 = f / 1000.0f;
                ey9 ey9Var = xl4Var.a;
                ey9Var.setPivotX(pm.M(28.0f));
                ey9Var.setPivotY(pm.M(28.0f));
                ey9Var.setScaleX(f3);
                ey9Var.setScaleY(f3);
                ey9Var.setAlpha(s3i.a(f3, 0.0f, 1.0f));
                xl4Var.invalidate();
                break;
            case 5:
                g06 g06Var = (g06) obj;
                float f4 = f / 1000.0f;
                g06Var.i1 = f4;
                kz7 kz7Var = g06Var.Z0;
                kz7Var.setAlpha(f4);
                kz7Var.invalidate();
                g06Var.H0.invalidate();
                g06Var.Y0.getTypefaceCell().setAlpha(1.0f - g06Var.i1);
                break;
            case 6:
                ej6 ej6Var = ((pj6) obj).f0;
                if (ej6Var != null) {
                    int i = ej6.J;
                    View view = ej6Var.c;
                    ViewGroup viewGroup = ej6Var.b;
                    PointF pointF = ej6Var.H;
                    vrf.b(view, viewGroup, pointF);
                    jq4 jq4Var = ej6Var.h;
                    jq4Var.setTranslationX(pointF.x);
                    jq4Var.setTranslationY(pointF.y);
                    ej6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                bo7 bo7Var = (bo7) obj;
                boolean z = bo7Var.d;
                float f5 = bo7Var.b;
                if (!z ? f > f5 : f < f5) {
                    bo7Var.e = true;
                    bo7Var.c.d();
                    break;
                } else {
                    bo7Var.a = f;
                    bo7Var.g.D1();
                    break;
                }
                break;
            case 8:
                q08 q08Var = (q08) obj;
                float f6 = f / 1000.0f;
                q08Var.Z0 = f6;
                kz7 kz7Var2 = q08Var.Q0;
                kz7Var2.setAlpha(f6);
                kz7Var2.invalidate();
                q08Var.y0.invalidate();
                q08Var.P0.getTypefaceCell().setAlpha(1.0f - q08Var.Z0);
                break;
            case 9:
                ((gi7) obj).A();
                break;
            case 10:
                z58 z58Var = (z58) obj;
                float f7 = f / 100.0f;
                z58Var.b = f7;
                TextView textView = z58Var.d.Y;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                z58Var.invalidate();
                break;
            case 11:
                gf8 gf8Var = (gf8) obj;
                gf8Var.f0 = f;
                gf8Var.h0 = f2;
                gf8Var.G();
                break;
            case 12:
                wf8 wf8Var = (wf8) obj;
                int M = wf8Var.e > wf8Var.f ? pm.M(48.0f) : 0;
                jof jofVar = wf8Var.s.t3;
                int measuredWidth = (int) (((wf8Var.getMeasuredWidth() - pm.M(16.0f)) - f) - M);
                int measuredHeight = wf8Var.getMeasuredHeight();
                jofVar.h = measuredWidth;
                jofVar.i = measuredHeight;
                View view2 = jofVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                aj3 aj3Var = (aj3) obj;
                aj3Var.H = f / 1000.0f;
                aj3Var.invalidate();
                break;
            case 14:
                ((uq9) obj).k(f);
                break;
            case 15:
                rx9 rx9Var = (rx9) obj;
                jof jofVar2 = rx9Var.r.S;
                int measuredWidth2 = (int) (((rx9Var.getMeasuredWidth() - pm.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = rx9Var.getMeasuredHeight();
                jofVar2.h = measuredWidth2;
                jofVar2.i = measuredHeight2;
                View view3 = jofVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                oda odaVar = (oda) obj;
                float f8 = f / 1000.0f;
                nka nkaVar = odaVar.c;
                nkaVar.setAlpha(f8);
                k27 k27Var = odaVar.b;
                float f9 = 1.0f - f8;
                k27Var.setAlpha(f9);
                nkaVar.setTranslationX(f9 * (-pm.M(10.0f)));
                k27Var.setTranslationX(f8 * pm.M(10.0f));
                break;
            case 17:
                p4b p4bVar = (p4b) obj;
                p4bVar.g0 = f;
                p4bVar.i0 = f2;
                break;
            case 18:
                c9f c9fVar = (c9f) obj;
                c9fVar.O = f;
                c9fVar.c();
                break;
            case 19:
                h2g h2gVar = (h2g) obj;
                h2gVar.e = f;
                h2gVar.setScaleX(f);
                h2gVar.setScaleY(f);
                break;
            case 20:
                b3g b3gVar = (b3g) obj;
                b3gVar.f0 = f;
                b3gVar.O0();
                break;
            default:
                ((a3g) obj).d.setConversionWobble(f);
                break;
        }
    }
}
