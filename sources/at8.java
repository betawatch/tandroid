// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class at8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt8 b;

    public /* synthetic */ at8(bt8 bt8Var, byte b) {
        this.a = b;
        this.b = bt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bt8 bt8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = bt8Var.h0;
                ps8 ps8Var = profileActivity.f6;
                if (ps8Var != null) {
                    ps8Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    a89 currentListView = bt8Var.b0.R.getCurrentListView();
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
