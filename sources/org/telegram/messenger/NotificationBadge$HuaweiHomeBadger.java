package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements sr7 {
    @Override // sr7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ur7.d.getClassName());
        bundle.putInt("badgenumber", i);
        ol.d3(new of7(bundle, (byte) 14));
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
