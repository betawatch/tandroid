package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements fv7 {
    @Override // fv7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", hv7.d.getClassName());
        bundle.putInt("badgenumber", i);
        bm.f3(new ca7(bundle, (byte) 22));
    }

    @Override // fv7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
