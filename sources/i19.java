// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class i19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j19 b;

    public /* synthetic */ i19(j19 j19Var, byte b) {
        this.a = b;
        this.b = j19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j19 j19Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = j19Var.h0;
                w09 w09Var = profileActivity.f6;
                if (w09Var != null) {
                    w09Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    ch9 currentListView = j19Var.b0.R.getCurrentListView();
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
