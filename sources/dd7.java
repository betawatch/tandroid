// default package

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.webrtc.JniCommon;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;

    public /* synthetic */ dd7(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.b;
        switch (b) {
            case 0:
                JniCommon.nativeReleaseRef(j);
                break;
            case 1:
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(yx1.na(j));
                    break;
                }
                break;
            case 2:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(yx1.na(j));
                    break;
                }
                break;
            case 3:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", j);
                    bundle.putBoolean("my_profile", true);
                    bundle.putBoolean("open_gifts", true);
                    T3.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            default:
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    T4.presentFragment(yx1.na(j));
                    break;
                }
                break;
        }
    }
}
