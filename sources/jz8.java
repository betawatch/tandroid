// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz8 b;

    public /* synthetic */ jz8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = kz8Var.d0;
                xy8 xy8Var = profileActivity.k6;
                if (xy8Var != null) {
                    xy8Var.dismiss();
                    profileActivity.k6 = null;
                    break;
                }
                break;
            default:
                try {
                    hf9 currentListView = kz8Var.U.O.getCurrentListView();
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
