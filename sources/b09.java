// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c09 b;

    public /* synthetic */ b09(c09 c09Var, byte b) {
        this.a = b;
        this.b = c09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c09 c09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = c09Var.e0;
                oz8 oz8Var = profileActivity.k6;
                if (oz8Var != null) {
                    oz8Var.dismiss();
                    profileActivity.k6 = null;
                    break;
                }
                break;
            default:
                try {
                    ag9 currentListView = c09Var.V.O.getCurrentListView();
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
