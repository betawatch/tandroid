// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h09 b;

    public /* synthetic */ g09(h09 h09Var, byte b) {
        this.a = b;
        this.b = h09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h09 h09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = h09Var.e0;
                sz8 sz8Var = profileActivity.k6;
                if (sz8Var != null) {
                    sz8Var.dismiss();
                    profileActivity.k6 = null;
                    break;
                }
                break;
            default:
                try {
                    dg9 currentListView = h09Var.V.O.getCurrentListView();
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
