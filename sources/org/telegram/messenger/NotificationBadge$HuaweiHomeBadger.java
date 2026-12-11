package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements fu7 {
    @Override // fu7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", hu7.d.getClassName());
        bundle.putInt("badgenumber", i);
        am.f3(new qa7(bundle, (byte) 21));
    }

    @Override // fu7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
