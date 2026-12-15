// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i09 b;

    public /* synthetic */ h09(i09 i09Var, byte b) {
        this.a = b;
        this.b = i09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i09 i09Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = i09Var.e0;
                tz8 tz8Var = profileActivity.k6;
                if (tz8Var != null) {
                    tz8Var.dismiss();
                    profileActivity.k6 = null;
                    break;
                }
                break;
            default:
                try {
                    eg9 currentListView = i09Var.V.O.getCurrentListView();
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
