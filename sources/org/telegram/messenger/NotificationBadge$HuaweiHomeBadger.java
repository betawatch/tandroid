package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
