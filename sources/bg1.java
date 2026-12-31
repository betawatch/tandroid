// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg1 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pi7
    public final void a(int i) {
        gi8 gi8Var;
        byte b = this.a;
        xk xkVar = xk.b;
        xk xkVar2 = xk.a;
        Object obj = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ((vg1) obj).f1(true);
                break;
            case 1:
                x42 x42Var = (x42) obj;
                s12 s12Var = x42Var.d;
                sk.X(s12Var.Q2, s12Var.j0(), s12Var.e0() + 1, new xr0(x42Var, i, b2));
                break;
            case 2:
                x05 x05Var = (x05) obj;
                if (i == 0) {
                    xkVar = xkVar2;
                }
                x05Var.z0(wk.j(0L, xkVar), true, false, true);
                x05Var.q1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).x0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.H != null && (gi8Var = photoViewer.i0) != null && i > 0) {
                    j41.F(gi8Var, true).j();
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.o7;
                if (i != 1) {
                    profileActivity.getNotificationCenter().k(82, Long.valueOf(profileActivity.h1));
                    break;
                } else {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.M1 = (byte) 0;
                    profileActivity.finishFragment();
                    break;
                }
            case 6:
                exa exaVar = (exa) obj;
                if (i == 0) {
                    xkVar = xkVar2;
                }
                exaVar.t = xkVar;
                exaVar.a(true);
                break;
            default:
                l6f l6fVar = ((y5f) obj).a;
                if (i != 0) {
                    l6fVar.finishFragment();
                    break;
                } else {
                    l6fVar.a1(false);
                    break;
                }
        }
    }
}
