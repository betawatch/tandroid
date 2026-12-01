package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements br7 {
    @Override // br7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", dr7.d.getClassName());
        bundle.putInt("badgenumber", i);
        gl.d3(new gg7(bundle, (byte) 12));
    }

    @Override // br7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
