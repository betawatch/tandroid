// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow8 b;

    public /* synthetic */ nw8(ow8 ow8Var, byte b) {
        this.a = b;
        this.b = ow8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ow8 ow8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = ow8Var.x0;
                aw8 aw8Var = profileActivity.T5;
                if (aw8Var != null) {
                    aw8Var.dismiss();
                    profileActivity.T5 = null;
                    break;
                }
                break;
            default:
                try {
                    mc9 currentListView = ow8Var.r0.O.getCurrentListView();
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
