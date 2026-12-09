package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements ru7 {
    @Override // ru7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", tu7.d.getClassName());
        bundle.putInt("badgenumber", i);
        bm.f3(new o97(bundle, (byte) 23));
    }

    @Override // ru7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
