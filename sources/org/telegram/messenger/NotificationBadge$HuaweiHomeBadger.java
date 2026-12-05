package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements ft7 {
    @Override // ft7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ht7.d.getClassName());
        bundle.putInt("badgenumber", i);
        pl.e3(new ob7(bundle, (byte) 18));
    }

    @Override // ft7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
