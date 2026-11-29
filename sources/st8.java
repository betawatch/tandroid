// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tt8 b;

    public /* synthetic */ st8(tt8 tt8Var, byte b) {
        this.a = b;
        this.b = tt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tt8 tt8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = tt8Var.t0;
                gt8 gt8Var = profileActivity.Y5;
                if (gt8Var != null) {
                    gt8Var.dismiss();
                    profileActivity.Y5 = null;
                    break;
                }
                break;
            default:
                try {
                    u99 currentListView = tt8Var.n0.O.getCurrentListView();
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
