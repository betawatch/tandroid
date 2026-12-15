// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k09 b;

    public /* synthetic */ j09(k09 k09Var, byte b) {
        this.a = b;
        this.b = k09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k09 k09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = k09Var.e0;
                vz8 vz8Var = profileActivity.k6;
                if (vz8Var != null) {
                    vz8Var.dismiss();
                    profileActivity.k6 = null;
                    break;
                }
                break;
            default:
                try {
                    gg9 currentListView = k09Var.V.O.getCurrentListView();
                    if (currentListView != null && currentListView.getAdapter() != null) {
                        currentListView.getAdapter().f();
                        break;
                    }
                } catch (Throwable unused) {
                    return;
                }
                break;
        }
    }
}
