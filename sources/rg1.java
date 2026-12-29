// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements vm7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rg1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // vm7
    public final void a(int i) {
        bn8 bn8Var;
        byte b = this.a;
        vk vkVar = vk.b;
        vk vkVar2 = vk.a;
        Object obj = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ((kh1) obj).f1(true);
                break;
            case 1:
                b62 b62Var = (b62) obj;
                w22 w22Var = b62Var.d;
                qk.X(w22Var.Q2, w22Var.k0(), w22Var.f0() + 1, new fs0(b62Var, i, b2));
                break;
            case 2:
                o35 o35Var = (o35) obj;
                if (i == 0) {
                    vkVar = vkVar2;
                }
                o35Var.A0(uk.j(0L, vkVar), true, false, true);
                o35Var.q1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).y0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.H != null && (bn8Var = photoViewer.i0) != null && i > 0) {
                    v41.F(bn8Var, true).j();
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
                a4b a4bVar = (a4b) obj;
                if (i == 0) {
                    vkVar = vkVar2;
                }
                a4bVar.t = vkVar;
                a4bVar.a(true);
                break;
            default:
                xxe xxeVar = ((exe) obj).a;
                if (i != 0) {
                    xxeVar.finishFragment();
                    break;
                } else {
                    xxeVar.a1(false);
                    break;
                }
        }
    }
}
