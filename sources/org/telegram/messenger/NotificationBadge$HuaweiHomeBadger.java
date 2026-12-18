package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements i18 {
    @Override // i18
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", l18.d.getClassName());
        bundle.putInt("badgenumber", i);
        cm.f3(new vf7(bundle, (byte) 24));
    }

    @Override // i18
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
