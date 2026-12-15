// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mg1 implements sl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sl7
    public final void a(int i) {
        tl8 tl8Var;
        byte b = this.a;
        jk jkVar = jk.b;
        jk jkVar2 = jk.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ih1) obj).Y0(true);
                break;
            case 1:
                i62 i62Var = (i62) obj;
                b32 b32Var = i62Var.d;
                dk.X(b32Var.N2, b32Var.k0(), b32Var.f0() + 1, new sr0(i62Var, i, (byte) 1));
                break;
            case 2:
                g25 g25Var = (g25) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                g25Var.z0(ik.j(0L, jkVar), true, false, true);
                g25Var.n1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).r0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.E != null && (tl8Var = photoViewer.f0) != null && i > 0) {
                    m41.F(tl8Var, true).j();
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
                w3b w3bVar = (w3b) obj;
                if (i == 0) {
                    jkVar = jkVar2;
                }
                w3bVar.t = jkVar;
                w3bVar.a(true);
                break;
            default:
                z9c z9cVar = ((g9c) obj).a;
                if (i != 0) {
                    z9cVar.finishFragment();
                    break;
                } else {
                    z9cVar.T0(false);
                    break;
                }
        }
    }
}
