// default package

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p20 implements sv3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sv3
    public final void a(l1b l1bVar, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((p30) obj).I1.setBufferedProgress(f / 1000.0f);
                break;
            case 1:
                b41 b41Var = (b41) obj;
                b41Var.p = (int) f;
                b41Var.l();
                break;
            case 2:
                if (Math.abs(f) > ((f31) obj).getWidth()) {
                    l1bVar.d();
                    break;
                }
                break;
            case 3:
                o52 o52Var = (o52) obj;
                o52Var.y0 = f;
                o52Var.B0();
                break;
            case 4:
                hp4 hp4Var = (hp4) obj;
                float f3 = f / 1000.0f;
                k9a k9aVar = hp4Var.a;
                k9aVar.setPivotX(bm.M(28.0f));
                k9aVar.setPivotY(bm.M(28.0f));
                k9aVar.setScaleX(f3);
                k9aVar.setScaleY(f3);
                k9aVar.setAlpha(u7f.a(f3, 0.0f, 1.0f));
                hp4Var.invalidate();
                break;
            case 5:
                y56 y56Var = (y56) obj;
                float f4 = f / 1000.0f;
                y56Var.f1 = f4;
                d68 d68Var = y56Var.W0;
                d68Var.setAlpha(f4);
                d68Var.invalidate();
                y56Var.E0.invalidate();
                y56Var.V0.getTypefaceCell().setAlpha(1.0f - y56Var.f1);
                break;
            case 6:
                po6 po6Var = ((cp6) obj).c0;
                if (po6Var != null) {
                    int i = po6.G;
                    View view = po6Var.c;
                    ViewGroup viewGroup = po6Var.b;
                    PointF pointF = po6Var.E;
                    rwc.b(view, viewGroup, pointF);
                    wt4 wt4Var = po6Var.h;
                    wt4Var.setTranslationX(pointF.x);
                    wt4Var.setTranslationY(pointF.y);
                    po6Var.requestLayout();
                    break;
                }
                break;
            case 7:
                pu7 pu7Var = (pu7) obj;
                boolean z = pu7Var.d;
                float f5 = pu7Var.b;
                if (!z ? f > f5 : f < f5) {
                    pu7Var.e = true;
                    pu7Var.c.d();
                    break;
                } else {
                    pu7Var.a = f;
                    pu7Var.g.w1();
                    break;
                }
                break;
            case 8:
                l78 l78Var = (l78) obj;
                float f6 = f / 1000.0f;
                l78Var.W0 = f6;
                d68 d68Var2 = l78Var.N0;
                d68Var2.setAlpha(f6);
                d68Var2.invalidate();
                l78Var.v0.invalidate();
                l78Var.M0.getTypefaceCell().setAlpha(1.0f - l78Var.W0);
                break;
            case 9:
                ((cp7) obj).A();
                break;
            case 10:
                fd8 fd8Var = (fd8) obj;
                float f7 = f / 100.0f;
                fd8Var.b = f7;
                TextView textView = fd8Var.d.V;
                if (textView != null) {
                    textView.setAlpha((f7 * 0.2f) + 0.8f);
                }
                fd8Var.invalidate();
                break;
            case 11:
                fn8 fn8Var = (fn8) obj;
                fn8Var.c0 = f;
                fn8Var.e0 = f2;
                fn8Var.G();
                break;
            case 12:
                wn8 wn8Var = (wn8) obj;
                int M = wn8Var.e > wn8Var.f ? bm.M(48.0f) : 0;
                mtc mtcVar = wn8Var.s.q3;
                int measuredWidth = (int) (((wn8Var.getMeasuredWidth() - bm.M(16.0f)) - f) - M);
                int measuredHeight = wn8Var.getMeasuredHeight();
                mtcVar.h = measuredWidth;
                mtcVar.i = measuredHeight;
                View view2 = mtcVar.v;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 13:
                fl3 fl3Var = (fl3) obj;
                fl3Var.E = f / 1000.0f;
                fl3Var.invalidate();
                break;
            case 14:
                ((x1a) obj).k(f);
                break;
            case 15:
                y8a y8aVar = (y8a) obj;
                mtc mtcVar2 = y8aVar.r.P;
                int measuredWidth2 = (int) (((y8aVar.getMeasuredWidth() - bm.M(16.0f)) - f) - 0.0f);
                int measuredHeight2 = y8aVar.getMeasuredHeight();
                mtcVar2.h = measuredWidth2;
                mtcVar2.i = measuredHeight2;
                View view3 = mtcVar2.v;
                if (view3 != null) {
                    view3.invalidate();
                    break;
                }
                break;
            case 16:
                wpa wpaVar = (wpa) obj;
                float f8 = f / 1000.0f;
                xxa xxaVar = wpaVar.c;
                xxaVar.setAlpha(f8);
                cc9 cc9Var = wpaVar.b;
                float f9 = 1.0f - f8;
                cc9Var.setAlpha(f9);
                xxaVar.setTranslationX(f9 * (-bm.M(10.0f)));
                cc9Var.setTranslationX(f8 * bm.M(10.0f));
                break;
            case 17:
                bjb bjbVar = (bjb) obj;
                bjbVar.d0 = f;
                bjbVar.f0 = f2;
                break;
            case 18:
                jfc jfcVar = (jfc) obj;
                jfcVar.L = f;
                jfcVar.c();
                break;
            case 19:
                j7d j7dVar = (j7d) obj;
                j7dVar.e = f;
                j7dVar.setScaleX(f);
                j7dVar.setScaleY(f);
                break;
            case 20:
                e8d e8dVar = (e8d) obj;
                e8dVar.c0 = f;
                e8dVar.H0();
                break;
            default:
                ((d8d) obj).d.setConversionWobble(f);
                break;
        }
    }
}
