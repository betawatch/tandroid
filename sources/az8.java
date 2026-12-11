// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class az8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz8 b;

    public /* synthetic */ az8(bz8 bz8Var, byte b) {
        this.a = b;
        this.b = bz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bz8 bz8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = bz8Var.d0;
                oy8 oy8Var = profileActivity.k6;
                if (oy8Var != null) {
                    oy8Var.dismiss();
                    profileActivity.k6 = null;
                    break;
                }
                break;
            default:
                try {
                    ye9 currentListView = bz8Var.U.O.getCurrentListView();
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
