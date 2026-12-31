// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw8 b;

    public /* synthetic */ gw8(hw8 hw8Var, byte b) {
        this.a = b;
        this.b = hw8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hw8 hw8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = hw8Var.h0;
                vv8 vv8Var = profileActivity.f6;
                if (vv8Var != null) {
                    vv8Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    rb9 currentListView = hw8Var.b0.R.getCurrentListView();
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
