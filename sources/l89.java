// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m89 b;

    public /* synthetic */ l89(m89 m89Var, byte b) {
        this.a = b;
        this.b = m89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m89 m89Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = m89Var.h0;
                z79 z79Var = profileActivity.f6;
                if (z79Var != null) {
                    z79Var.dismiss();
                    profileActivity.f6 = null;
                    break;
                }
                break;
            default:
                try {
                    uo9 currentListView = m89Var.b0.R.getCurrentListView();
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
