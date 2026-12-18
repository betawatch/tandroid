// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b79 b;

    public /* synthetic */ a79(b79 b79Var, byte b) {
        this.a = b;
        this.b = b79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b79 b79Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = b79Var.h0;
                o69 o69Var = profileActivity.n6;
                if (o69Var != null) {
                    o69Var.dismiss();
                    profileActivity.n6 = null;
                    break;
                }
                break;
            default:
                try {
                    bn9 currentListView = b79Var.b0.R.getCurrentListView();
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
