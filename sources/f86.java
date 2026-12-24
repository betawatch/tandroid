// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f86 implements vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ f86(LaunchActivity launchActivity, int i, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = i;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        byte b = this.a;
        int i2 = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                ArrayList arrayList = launchActivity.e0;
                if (!arrayList.isEmpty()) {
                    pk7.u1(i2).K3("spambot", (e) o40.h(1, arrayList), 1, null);
                    break;
                }
                break;
            default:
                String str2 = LaunchActivity.G1;
                launchActivity.n1 = i2;
                launchActivity.requestPermissions(new String[]{xwa.c()}, xw7.P3);
                break;
        }
    }
}
