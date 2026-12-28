package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements mv7 {
    @Override // mv7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ov7.d.getClassName());
        bundle.putInt("badgenumber", i);
        nm.h3(new su7(bundle, (byte) 2));
    }

    @Override // mv7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
