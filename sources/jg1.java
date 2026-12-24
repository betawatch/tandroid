// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg1 implements xm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xm7
    public final void a(int i) {
        mn8 mn8Var;
        byte b = this.a;
        jk jkVar = jk.b;
        jk jkVar2 = jk.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fh1) obj).Y0(true);
                break;
            case 1:
                c62 c62Var = (c62) obj;
                u22 u22Var = c62Var.d;
                dk.X(u22Var.N2, u22Var.j0(), u22Var.e0() + 1, new qr0(c62Var, i, (byte) 1));
                break;
            case 2:
                s25 s25Var = (s25) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                s25Var.A0(ik.j(0L, jkVar), true, false, true);
                s25Var.n1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).r0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.E != null && (mn8Var = photoViewer.f0) != null && i > 0) {
                    j41.F(mn8Var, true).j();
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.g7;
                if (i != 1) {
                    profileActivity.getNotificationCenter().k(82, Long.valueOf(profileActivity.e1));
                    break;
                } else {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.J1 = (byte) 0;
                    profileActivity.finishFragment();
                    break;
                }
            case 6:
                t5b t5bVar = (t5b) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                t5bVar.t = jkVar;
                t5bVar.a(true);
                break;
            default:
                scc sccVar = ((zbc) obj).a;
                if (i != 0) {
                    sccVar.finishFragment();
                    break;
                } else {
                    sccVar.T0(false);
                    break;
                }
        }
    }
}
