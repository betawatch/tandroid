// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag1 implements hj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ag1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // hj7
    public final void a(int i) {
        ci8 ci8Var;
        byte b = this.a;
        wj wjVar = wj.b;
        wj wjVar2 = wj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xg1) obj).X0(true);
                break;
            case 1:
                c62 c62Var = (c62) obj;
                w22 w22Var = c62Var.d;
                qj.X(w22Var.N2, w22Var.k0(), w22Var.f0() + 1, new gr0(c62Var, i, (byte) 1));
                break;
            case 2:
                wz4 wz4Var = (wz4) obj;
                if (i == 0) {
                    wjVar = wjVar2;
                }
                wz4Var.z0(vj.j(0L, wjVar), true, false, true);
                wz4Var.n1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).q0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (ci8Var = photoViewer.f0) != null && i > 0) {
                    b41.F(ci8Var, true).j();
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.Z6;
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
                uza uzaVar = (uza) obj;
                if (i == 0) {
                    wjVar = wjVar2;
                }
                uzaVar.t = wjVar;
                uzaVar.a(true);
                break;
            default:
                q5c q5cVar = ((w4c) obj).a;
                if (i != 0) {
                    q5cVar.finishFragment();
                    break;
                } else {
                    q5cVar.S0(false);
                    break;
                }
        }
    }
}
