// default package

import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey8 b;

    public /* synthetic */ dy8(ey8 ey8Var, byte b) {
        this.a = b;
        this.b = ey8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ey8 ey8Var = this.b;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = ey8Var.d0;
                rx8 rx8Var = profileActivity.k6;
                if (rx8Var != null) {
                    rx8Var.dismiss();
                    profileActivity.k6 = null;
                    break;
                }
                break;
            default:
                try {
                    ce9 currentListView = ey8Var.U.O.getCurrentListView();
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
