// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ae6 implements ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;

    public /* synthetic */ ae6(LaunchActivity launchActivity, int i, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = i;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        int i2 = this.c;
        LaunchActivity launchActivity = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                ArrayList arrayList = launchActivity.h0;
                if (!arrayList.isEmpty()) {
                    wp7.w1(i2).O3("spambot", (e) w50.g(1, arrayList), 1, null);
                    break;
                }
                break;
            default:
                String str2 = LaunchActivity.I1;
                launchActivity.q1 = i2;
                launchActivity.requestPermissions(new String[]{i3b.c()}, q28.P3);
                break;
        }
    }
}
