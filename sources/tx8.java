// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux8 b;

    public /* synthetic */ tx8(ux8 ux8Var, byte b) {
        this.a = b;
        this.b = ux8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ux8 ux8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = ux8Var.x0;
                hx8 hx8Var = profileActivity.T5;
                if (hx8Var != null) {
                    hx8Var.dismiss();
                    profileActivity.T5 = null;
                    break;
                }
                break;
            default:
                try {
                    td9 currentListView = ux8Var.r0.O.getCurrentListView();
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
