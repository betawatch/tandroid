// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class he6 implements we {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ he6(LaunchActivity launchActivity, int i, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = i;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        int i2 = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty()) {
                    cq7.w1(i2).N3("spambot", (e) y50.g(1, arrayList), 1, null);
                    break;
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                launchActivity.q1 = i2;
                launchActivity.requestPermissions(new String[]{p3b.c()}, v28.P3);
                break;
        }
    }
}
