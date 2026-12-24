// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ei1 implements xs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ei1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xs7
    public final void a(int i) {
        yt8 yt8Var;
        byte b = this.a;
        kl klVar = kl.b;
        kl klVar2 = kl.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((aj1) obj).f1(true);
                break;
            case 1:
                h82 h82Var = (h82) obj;
                a52 a52Var = h82Var.d;
                el.X(a52Var.Q2, a52Var.j0(), a52Var.e0() + 1, new it0(h82Var, i, (byte) 1));
                break;
            case 2:
                u75 u75Var = (u75) obj;
                if (i == 0) {
                    klVar = klVar2;
                }
                u75Var.A0(jl.j(0L, klVar), true, false, true);
                u75Var.q1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).y0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.H != null && (yt8Var = photoViewer.i0) != null && i > 0) {
                    d61.F(yt8Var, true).j();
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
                rdb rdbVar = (rdb) obj;
                if (i == 0) {
                    klVar = klVar2;
                }
                rdbVar.t = klVar;
                rdbVar.a(true);
                break;
            default:
                qkc qkcVar = ((xjc) obj).a;
                if (i != 0) {
                    qkcVar.finishFragment();
                    break;
                } else {
                    qkcVar.a1(false);
                    break;
                }
        }
    }
}
