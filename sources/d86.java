// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d86 implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ d86(LaunchActivity launchActivity, int i, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = i;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        int i2 = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty()) {
                    gj7.w1(i2).O3("spambot", (e) h50.g(1, arrayList), 1, null);
                    break;
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                launchActivity.q1 = i2;
                launchActivity.requestPermissions(new String[]{t4.l()}, yv7.P3);
                break;
        }
    }
}
