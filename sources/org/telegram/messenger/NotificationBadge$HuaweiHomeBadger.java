package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements gv7 {
    @Override // gv7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", iv7.d.getClassName());
        bundle.putInt("badgenumber", i);
        bm.f3(new da7(bundle, (byte) 22));
    }

    @Override // gv7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
