// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k89 b;

    public /* synthetic */ j89(k89 k89Var, byte b) {
        this.a = b;
        this.b = k89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k89 k89Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = k89Var.h0;
                w79 w79Var = profileActivity.f6;
                if (w79Var != null) {
                    w79Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    oo9 currentListView = k89Var.b0.R.getCurrentListView();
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
