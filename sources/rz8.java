// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz8 b;

    public /* synthetic */ rz8(sz8 sz8Var, byte b) {
        this.a = b;
        this.b = sz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sz8 sz8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = sz8Var.h0;
                fz8 fz8Var = profileActivity.f6;
                if (fz8Var != null) {
                    fz8Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    kf9 currentListView = sz8Var.b0.R.getCurrentListView();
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
