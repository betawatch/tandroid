package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements ks7 {
    @Override // ks7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ms7.d.getClassName());
        bundle.putInt("badgenumber", i);
        pm.h3(new sr7(bundle, (byte) 1));
    }

    @Override // ks7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
