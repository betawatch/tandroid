// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr0 implements bl5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bl5
    public final void a(oib oibVar, RectF rectF) {
        byte b = this.a;
        oibVar.b = true;
    }

    @Override // bl5
    public final void f(Canvas canvas, RectF rectF) {
        k12 k12Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rr0 rr0Var = (rr0) obj;
                RectF rectF2 = rr0Var.E;
                if (rr0Var.s != null) {
                    rr0Var.h0(rectF2);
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
                a34 a34Var = (a34) obj;
                n14 n14Var = a34Var.Q;
                uk0.a(n14Var, canvas, rectF, n14Var, a34Var);
                d04 d04Var = a34Var.i0;
                uk0.a(d04Var, canvas, rectF, d04Var, a34Var);
                i04 i04Var = a34Var.E0;
                uk0.a(i04Var, canvas, rectF, i04Var, a34Var);
                break;
            case 5:
                ((df6) obj).d0(canvas, rectF);
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ra9 ra9Var = premiumPreviewFragment.a;
                uk0.a(ra9Var, canvas, rectF, ra9Var, premiumPreviewFragment.e0);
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
                xv8 xv8Var = ((ProfileActivity) obj).d1;
                int i2 = xv8.R;
                xv8Var.P = true;
                xv8Var.draw(canvas);
                xv8Var.P = false;
                break;
            case 9:
                nt8 nt8Var = (nt8) obj;
                zj0 zj0Var = nt8Var.S2;
                if (zj0Var == null) {
                    da9 da9Var = nt8Var.H2;
                    if (da9Var != null) {
                        da9Var.f(canvas, rectF);
                        break;
                    }
                } else {
                    zj0Var.f(canvas, rectF);
                    break;
                }
                break;
            case 10:
                j5a j5aVar = (j5a) obj;
                ra9 ra9Var2 = j5aVar.n1;
                uk0.b(ra9Var2, canvas, rectF, ra9Var2, j5aVar.b, lq7.d4);
                break;
            case 11:
                dia diaVar = (dia) obj;
                eha ehaVar = diaVar.A1;
                uk0.a(ehaVar, canvas, rectF, ehaVar, diaVar.b);
                break;
            default:
                zuc zucVar = (zuc) obj;
                wa waVar = zucVar.a;
                uk0.a(waVar, canvas, rectF, waVar, (ViewGroup) zucVar.fragmentView);
                nuc nucVar = zucVar.e;
                if (nucVar != null && zucVar.n != null && nucVar.getVisibility() == 0 && zucVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(zucVar.n.getX() + zucVar.e.getLeft(), zucVar.n.getY() + zucVar.e.getTop());
                    canvas.concat(zucVar.e.getMatrix());
                    if (zucVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, zucVar.e.getWidth(), zucVar.e.getHeight(), (int) (zucVar.e.getAlpha() * 255.0f));
                    }
                    zucVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
