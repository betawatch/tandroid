// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l79 b;

    public /* synthetic */ k79(l79 l79Var, byte b) {
        this.a = b;
        this.b = l79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l79 l79Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = l79Var.h0;
                x69 x69Var = profileActivity.f6;
                if (x69Var != null) {
                    x69Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    pn9 currentListView = l79Var.b0.R.getCurrentListView();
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
