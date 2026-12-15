package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements iv7 {
    @Override // iv7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", kv7.d.getClassName());
        bundle.putInt("badgenumber", i);
        bm.f3(new da7(bundle, (byte) 23));
    }

    @Override // iv7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
