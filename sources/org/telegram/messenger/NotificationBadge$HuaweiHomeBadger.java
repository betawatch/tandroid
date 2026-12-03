package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements sr7 {
    @Override // sr7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ur7.d.getClassName());
        bundle.putInt("badgenumber", i);
        pl.e3(new pf7(bundle, (byte) 14));
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
