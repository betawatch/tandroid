// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nw8 b;

    public /* synthetic */ mw8(nw8 nw8Var, byte b) {
        this.a = b;
        this.b = nw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nw8 nw8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = nw8Var.x0;
                zv8 zv8Var = profileActivity.T5;
                if (zv8Var != null) {
                    zv8Var.dismiss();
                    profileActivity.T5 = null;
                    break;
                }
                break;
            default:
                try {
                    lc9 currentListView = nw8Var.r0.O.getCurrentListView();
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
