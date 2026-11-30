// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kt8 b;

    public /* synthetic */ jt8(kt8 kt8Var, byte b) {
        this.a = b;
        this.b = kt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kt8 kt8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = kt8Var.n0;
                xs8 xs8Var = profileActivity.T5;
                if (xs8Var != null) {
                    xs8Var.dismiss();
                    profileActivity.T5 = null;
                    break;
                }
                break;
            default:
                try {
                    l99 currentListView = kt8Var.h0.O.getCurrentListView();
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
