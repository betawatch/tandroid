package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements cv7 {
    @Override // cv7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ev7.d.getClassName());
        bundle.putInt("badgenumber", i);
        bm.f3(new z97(bundle, (byte) 22));
    }

    @Override // cv7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
