// default package

import android.content.Context;
import android.content.pm.PackageInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
