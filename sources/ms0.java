// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms0 implements sk5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ms0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sk5
    public final void a(rhb rhbVar, RectF rectF) {
        byte b = this.a;
        rhbVar.b = true;
    }

    @Override // sk5
    public final void g(Canvas canvas, RectF rectF) {
        g22 g22Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                rs0 rs0Var = (rs0) obj;
                RectF rectF2 = rs0Var.E;
                if (rs0Var.s != null) {
                    rs0Var.i0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    ss0 ss0Var = rs0Var.d;
                    ul0.b(ss0Var, canvas, rectF, ss0Var, rs0Var.c, (int) ((rs0Var.s != null ? Math.min(1.0f, rs0Var.x / 0.22f) : 1.0f) * 255.0f));
                    canvas.restore();
                    break;
                } else {
                    ss0 ss0Var2 = rs0Var.d;
                    ul0.a(ss0Var2, canvas, rectF, ss0Var2, rs0Var.c);
                    break;
                }
            case 1:
                my0 my0Var = (my0) obj;
                ViewGroup viewGroup = my0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == my0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 2:
                ((ug1) obj).X(canvas, rectF);
                break;
            case 3:
                o22 o22Var = (o22) obj;
                int i = 0;
                while (i < 2) {
                    g22 g22Var2 = i == 0 ? o22Var.v2 : o22Var.w2;
                    if (g22Var2 != null && g22Var2.c != null && g22Var2.getVisibility() == 0) {
                        ul0.b(g22Var2.c, canvas, rectF, g22Var2.d, o22Var.b, (int) (((i == 0 && (g22Var = o22Var.w2) != null && g22Var.getVisibility() == 0) ? (1.0f - o22Var.w2.getAlpha()) * g22Var2.getAlpha() : g22Var2.getAlpha()) * 255.0f));
                    }
                    i++;
                }
                break;
            case 4:
                t34 t34Var = (t34) obj;
                g24 g24Var = t34Var.Q;
                ul0.a(g24Var, canvas, rectF, g24Var, t34Var);
                w04 w04Var = t34Var.i0;
                ul0.a(w04Var, canvas, rectF, w04Var, t34Var);
                b14 b14Var = t34Var.E0;
                ul0.a(b14Var, canvas, rectF, b14Var, t34Var);
                break;
            case 5:
                ((te6) obj).e0(canvas, rectF);
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                u99 u99Var = premiumPreviewFragment.a;
                ul0.a(u99Var, canvas, rectF, u99Var, premiumPreviewFragment.e0);
                break;
            case 7:
                RectF rectF3 = ProfileActivity.e7;
                canvas.save();
                canvas.translate(-r0.getScrollX(), -r0.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                break;
            case 8:
                RectF rectF4 = ProfileActivity.e7;
                xu8 xu8Var = ((ProfileActivity) obj).d1;
                int i2 = xu8.R;
                xu8Var.P = true;
                xu8Var.draw(canvas);
                xu8Var.P = false;
                break;
            case 9:
                os8 os8Var = (os8) obj;
                zk0 zk0Var = os8Var.S2;
                if (zk0Var == null) {
                    g99 g99Var = os8Var.H2;
                    if (g99Var != null) {
                        g99Var.g(canvas, rectF);
                        break;
                    }
                } else {
                    zk0Var.g(canvas, rectF);
                    break;
                }
                break;
            case 10:
                k4a k4aVar = (k4a) obj;
                u99 u99Var2 = k4aVar.n1;
                ul0.b(u99Var2, canvas, rectF, u99Var2, k4aVar.b, op7.d4);
                break;
            case 11:
                dha dhaVar = (dha) obj;
                ega egaVar = dhaVar.A1;
                ul0.a(egaVar, canvas, rectF, egaVar, dhaVar.b);
                break;
            default:
                ytc ytcVar = (ytc) obj;
                wa waVar = ytcVar.a;
                ul0.a(waVar, canvas, rectF, waVar, (ViewGroup) ytcVar.fragmentView);
                mtc mtcVar = ytcVar.e;
                if (mtcVar != null && ytcVar.n != null && mtcVar.getVisibility() == 0 && ytcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(ytcVar.n.getX() + ytcVar.e.getLeft(), ytcVar.n.getY() + ytcVar.e.getTop());
                    canvas.concat(ytcVar.e.getMatrix());
                    if (ytcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, ytcVar.e.getWidth(), ytcVar.e.getHeight(), (int) (ytcVar.e.getAlpha() * 255.0f));
                    }
                    ytcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
