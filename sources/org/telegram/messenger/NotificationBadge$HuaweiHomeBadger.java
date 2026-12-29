package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements sw7 {
    @Override // sw7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", uw7.d.getClassName());
        bundle.putInt("badgenumber", i);
        nm.h3(new kv7(bundle, (byte) 4));
    }

    @Override // sw7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
