// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr0 implements xj5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xj5
    public final void a(hhb hhbVar, RectF rectF) {
        byte b = this.a;
        hhbVar.b = true;
    }

    @Override // xj5
    public final void g(Canvas canvas, RectF rectF) {
        k12 k12Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rr0 rr0Var = (rr0) obj;
                RectF rectF2 = rr0Var.E;
                if (rr0Var.s != null) {
                    rr0Var.g0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    sr0 sr0Var = rr0Var.d;
                    uk0.b(sr0Var, canvas, rectF, sr0Var, rr0Var.c, (int) ((rr0Var.s != null ? Math.min(1.0f, rr0Var.x / 0.22f) : 1.0f) * 255.0f));
                    canvas.restore();
                    break;
                } else {
                    sr0 sr0Var2 = rr0Var.d;
                    uk0.a(sr0Var2, canvas, rectF, sr0Var2, rr0Var.c);
                    break;
                }
            case 1:
                nx0 nx0Var = (nx0) obj;
                ViewGroup viewGroup = nx0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == nx0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 2:
                ((wf1) obj).X(canvas, rectF);
                break;
            case 3:
                s12 s12Var = (s12) obj;
                int i = 0;
                while (i < 2) {
                    k12 k12Var2 = i == 0 ? s12Var.v2 : s12Var.w2;
                    if (k12Var2 != null && k12Var2.c != null && k12Var2.getVisibility() == 0) {
                        uk0.b(k12Var2.c, canvas, rectF, k12Var2.d, s12Var.b, (int) (((i == 0 && (k12Var = s12Var.w2) != null && k12Var.getVisibility() == 0) ? (1.0f - s12Var.w2.getAlpha()) * k12Var2.getAlpha() : k12Var2.getAlpha()) * 255.0f));
                    }
                    i++;
                }
                break;
            case 4:
                x24 x24Var = (x24) obj;
                k14 k14Var = x24Var.Q;
                uk0.a(k14Var, canvas, rectF, k14Var, x24Var);
                a04 a04Var = x24Var.i0;
                uk0.a(a04Var, canvas, rectF, a04Var, x24Var);
                f04 f04Var = x24Var.E0;
                uk0.a(f04Var, canvas, rectF, f04Var, x24Var);
                break;
            case 5:
                ((yd6) obj).c0(canvas, rectF);
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                l99 l99Var = premiumPreviewFragment.a;
                uk0.a(l99Var, canvas, rectF, l99Var, premiumPreviewFragment.e0);
                break;
            case 7:
                RectF rectF3 = ProfileActivity.Z6;
                canvas.save();
                canvas.translate(-r0.getScrollX(), -r0.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                break;
            case 8:
                RectF rectF4 = ProfileActivity.Z6;
                ou8 ou8Var = ((ProfileActivity) obj).d1;
                int i2 = ou8.R;
                ou8Var.P = true;
                ou8Var.draw(canvas);
                ou8Var.P = false;
                break;
            case 9:
                es8 es8Var = (es8) obj;
                zj0 zj0Var = es8Var.S2;
                if (zj0Var == null) {
                    x89 x89Var = es8Var.H2;
                    if (x89Var != null) {
                        x89Var.g(canvas, rectF);
                        break;
                    }
                } else {
                    zj0Var.g(canvas, rectF);
                    break;
                }
                break;
            case 10:
                c4a c4aVar = (c4a) obj;
                l99 l99Var2 = c4aVar.n1;
                uk0.b(l99Var2, canvas, rectF, l99Var2, c4aVar.b, ep7.d4);
                break;
            case 11:
                xga xgaVar = (xga) obj;
                yfa yfaVar = xgaVar.A1;
                uk0.a(yfaVar, canvas, rectF, yfaVar, xgaVar.b);
                break;
            default:
                otc otcVar = (otc) obj;
                va vaVar = otcVar.a;
                uk0.a(vaVar, canvas, rectF, vaVar, (ViewGroup) otcVar.fragmentView);
                ctc ctcVar = otcVar.e;
                if (ctcVar != null && otcVar.n != null && ctcVar.getVisibility() == 0 && otcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(otcVar.n.getX() + otcVar.e.getLeft(), otcVar.n.getY() + otcVar.e.getTop());
                    canvas.concat(otcVar.e.getMatrix());
                    if (otcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, otcVar.e.getWidth(), otcVar.e.getHeight(), (int) (otcVar.e.getAlpha() * 255.0f));
                    }
                    otcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
