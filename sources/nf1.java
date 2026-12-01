// default package

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nf1 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nf1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pi7
    public final void a(int i) {
        mh8 mh8Var;
        byte b = this.a;
        oj ojVar = oj.b;
        oj ojVar2 = oj.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kg1) obj).W0(true);
                break;
            case 1:
                p52 p52Var = (p52) obj;
                j22 j22Var = p52Var.d;
                ij.X(j22Var.N2, j22Var.k0(), j22Var.f0() + 1, new uq0(p52Var, i, (byte) 1));
                break;
            case 2:
                dz4 dz4Var = (dz4) obj;
                if (i == 0) {
                    ojVar = ojVar2;
                }
                dz4Var.z0(nj.j(0L, ojVar), true, false, true);
                dz4Var.n1.setText("");
                break;
            case 3:
                ((NotificationsCustomSettingsActivity) obj).p0(true);
                break;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.E != null && (mh8Var = photoViewer.f0) != null && i > 0) {
                    p31.F(mh8Var, true).j();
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
                bza bzaVar = (bza) obj;
                if (i == 0) {
                    ojVar = ojVar2;
                }
                bzaVar.t = ojVar;
                bzaVar.a(true);
                break;
            default:
                w4c w4cVar = ((c4c) obj).a;
                if (i != 0) {
                    w4cVar.finishFragment();
                    break;
                } else {
                    w4cVar.R0(false);
                    break;
                }
        }
    }
}
