// default package

import android.content.Context;
import android.content.pm.PackageInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cl0 {
    public final Context a;

    public cl0(Context context) {
        this.a = context.getApplicationContext();
    }

    public final PackageInfo a(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}
