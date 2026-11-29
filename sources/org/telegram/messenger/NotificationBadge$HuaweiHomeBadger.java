package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements cp7 {
    @Override // cp7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ep7.d.getClassName());
        bundle.putInt("badgenumber", i);
        hm.c3(new c97(bundle, (byte) 12));
    }

    @Override // cp7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
