// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p79 b;

    public /* synthetic */ o79(p79 p79Var, byte b) {
        this.a = b;
        this.b = p79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p79 p79Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = p79Var.h0;
                c79 c79Var = profileActivity.f6;
                if (c79Var != null) {
                    c79Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    un9 currentListView = p79Var.b0.R.getCurrentListView();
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
