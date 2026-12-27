package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements r28 {
    @Override // r28
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", u28.d.getClassName());
        bundle.putInt("badgenumber", i);
        an.h3(new s28(bundle, (byte) 0));
    }

    @Override // r28
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
