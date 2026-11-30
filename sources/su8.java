// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class su8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tu8 b;

    public /* synthetic */ su8(tu8 tu8Var, byte b) {
        this.a = b;
        this.b = tu8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tu8 tu8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = tu8Var.t0;
                gu8 gu8Var = profileActivity.T5;
                if (gu8Var != null) {
                    gu8Var.dismiss();
                    profileActivity.T5 = null;
                    break;
                }
                break;
            default:
                try {
                    ra9 currentListView = tu8Var.n0.O.getCurrentListView();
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
