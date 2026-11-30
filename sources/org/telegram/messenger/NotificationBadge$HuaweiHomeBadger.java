package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements zp7 {
    @Override // zp7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", bq7.d.getClassName());
        bundle.putInt("badgenumber", i);
        hl.d3(new qg7(bundle, (byte) 11));
    }

    @Override // zp7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
