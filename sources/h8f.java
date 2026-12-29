// default package

import android.app.Activity;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.UsersSelectActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h8f extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h8f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // c6
    public final void b(int i) {
        int i2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((i8f) obj).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == 1) {
                    ((r8f) obj).dismiss();
                    break;
                }
                break;
            case 2:
                UserInfoActivity userInfoActivity = (UserInfoActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        userInfoActivity.p0(true);
                        break;
                    }
                } else if (userInfoActivity.onBackPressed(true)) {
                    userInfoActivity.finishFragment();
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((xaf) obj).dismiss();
                    break;
                }
                break;
            case 4:
                UsersSelectActivity usersSelectActivity = (UsersSelectActivity) obj;
                if (i != -1) {
                    if (i == 1) {
                        usersSelectActivity.k0();
                        break;
                    }
                } else {
                    usersSelectActivity.finishFragment();
                    break;
                }
                break;
            default:
                gvf gvfVar = (gvf) obj;
                if (i != -1) {
                    if (i != 2) {
                        if (i == 3) {
                            gvfVar.B0();
                            break;
                        }
                    } else {
                        Activity parentActivity = gvfVar.getParentActivity();
                        i2 = ((e) gvfVar).currentAccount;
                        wrf.Y0(i2, gvfVar.getResourceProvider(), parentActivity);
                        break;
                    }
                } else {
                    gvfVar.finishFragment();
                    break;
                }
                break;
        }
    }
}
