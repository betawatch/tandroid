package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements j28 {
    @Override // j28
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", l28.d.getClassName());
        bundle.putInt("badgenumber", i);
        cn.g3(new p18(bundle, (byte) 2));
    }

    @Override // j28
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
