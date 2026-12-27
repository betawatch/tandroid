package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements d28 {
    @Override // d28
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", g28.d.getClassName());
        bundle.putInt("badgenumber", i);
        an.h3(new e28(bundle, (byte) 0));
    }

    @Override // d28
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
