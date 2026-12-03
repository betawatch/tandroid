// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg1 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ij7
    public final void a(int i) {
        di8 di8Var;
        byte b = this.a;
        xj xjVar = xj.b;
        xj xjVar2 = xj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((yg1) obj).X0(true);
                break;
            case 1:
                d62 d62Var = (d62) obj;
                x22 x22Var = d62Var.d;
                rj.X(x22Var.N2, x22Var.k0(), x22Var.f0() + 1, new hr0(d62Var, i, (byte) 1));
                break;
            case 2:
                yz4 yz4Var = (yz4) obj;
                if (i == 0) {
                    xjVar = xjVar2;
                }
                yz4Var.z0(wj.j(0L, xjVar), true, false, true);
                yz4Var.n1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).q0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (di8Var = photoViewer.f0) != null && i > 0) {
                    c41.F(di8Var, true).j();
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.a7;
                if (i != 1) {
                    profileActivity.getNotificationCenter().k(80, Long.valueOf(profileActivity.e1));
                    break;
                } else {
                    profileActivity.getNotificationCenter().n(profileActivity, 4);
                    profileActivity.getNotificationCenter().k(4, new Object[0]);
                    profileActivity.J1 = (byte) 0;
                    profileActivity.finishFragment();
                    break;
                }
            case 6:
                vza vzaVar = (vza) obj;
                if (i == 0) {
                    xjVar = xjVar2;
                }
                vzaVar.t = xjVar;
                vzaVar.a(true);
                break;
            default:
                r5c r5cVar = ((x4c) obj).a;
                if (i != 0) {
                    r5cVar.finishFragment();
                    break;
                } else {
                    r5cVar.S0(false);
                    break;
                }
        }
    }
}
