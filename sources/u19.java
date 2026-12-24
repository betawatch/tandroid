// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v19 b;

    public /* synthetic */ u19(v19 v19Var, byte b) {
        this.a = b;
        this.b = v19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v19 v19Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = v19Var.e0;
                i19 i19Var = profileActivity.X5;
                if (i19Var != null) {
                    i19Var.dismiss();
                    profileActivity.X5 = null;
                    break;
                }
                break;
            default:
                try {
                    bi9 currentListView = v19Var.V.O.getCurrentListView();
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
