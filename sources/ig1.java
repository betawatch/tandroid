// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig1 implements sk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ig1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sk7
    public final void a(int i) {
        qk8 qk8Var;
        byte b = this.a;
        ik ikVar = ik.b;
        ik ikVar2 = ik.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fh1) obj).Y0(true);
                break;
            case 1:
                i62 i62Var = (i62) obj;
                b32 b32Var = i62Var.d;
                ck.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new sr0(i62Var, i, (byte) 1));
                break;
            case 2:
                q15 q15Var = (q15) obj;
                if (i == 0) {
                    ikVar = ikVar2;
                }
                q15Var.z0(hk.j(0L, ikVar), true, false, true);
                q15Var.n1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).r0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.E != null && (qk8Var = photoViewer.f0) != null && i > 0) {
                    m41.F(qk8Var, true).j();
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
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
                h2b h2bVar = (h2b) obj;
                if (i == 0) {
                    ikVar = ikVar2;
                }
                h2bVar.t = ikVar;
                h2bVar.a(true);
                break;
            default:
                z7c z7cVar = ((g7c) obj).a;
                if (i != 0) {
                    z7cVar.finishFragment();
                    break;
                } else {
                    z7cVar.T0(false);
                    break;
                }
        }
    }
}
