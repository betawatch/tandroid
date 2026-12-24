package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements w28 {
    @Override // w28
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", z28.d.getClassName());
        bundle.putInt("badgenumber", i);
        cn.g3(new x28(bundle, (byte) 0));
    }

    @Override // w28
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
