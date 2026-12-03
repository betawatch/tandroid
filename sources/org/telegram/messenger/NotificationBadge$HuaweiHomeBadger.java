package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements rr7 {
    @Override // rr7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", tr7.d.getClassName());
        bundle.putInt("badgenumber", i);
        ol.d3(new nf7(bundle, (byte) 14));
    }

    @Override // rr7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
