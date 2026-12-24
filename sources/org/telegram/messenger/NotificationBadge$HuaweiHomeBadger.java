package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements lw7 {
    @Override // lw7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", nw7.d.getClassName());
        bundle.putInt("badgenumber", i);
        bm.g3(new hb7(bundle, (byte) 22));
    }

    @Override // lw7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
