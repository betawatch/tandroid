// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qg1 implements ql7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ql7
    public final void a(int i) {
        jl8 jl8Var;
        byte b = this.a;
        vk vkVar = vk.b;
        vk vkVar2 = vk.a;
        Object obj = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ((jh1) obj).f1(true);
                break;
            case 1:
                a62 a62Var = (a62) obj;
                v22 v22Var = a62Var.d;
                qk.X(v22Var.Q2, v22Var.k0(), v22Var.f0() + 1, new fs0(a62Var, i, b2));
                break;
            case 2:
                n35 n35Var = (n35) obj;
                if (i == 0) {
                    vkVar = vkVar2;
                }
                n35Var.A0(uk.j(0L, vkVar), true, false, true);
                n35Var.q1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).y0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.H != null && (jl8Var = photoViewer.i0) != null && i > 0) {
                    u41.F(jl8Var, true).j();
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
                h2b h2bVar = (h2b) obj;
                if (i == 0) {
                    vkVar = vkVar2;
                }
                h2bVar.t = vkVar;
                h2bVar.a(true);
                break;
            default:
                uue uueVar = ((bue) obj).a;
                if (i != 0) {
                    uueVar.finishFragment();
                    break;
                } else {
                    uueVar.a1(false);
                    break;
                }
        }
    }
}
