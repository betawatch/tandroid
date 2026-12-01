package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements cr7 {
    @Override // cr7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", er7.d.getClassName());
        bundle.putInt("badgenumber", i);
        gl.d3(new ja7(bundle, (byte) 15));
    }

    @Override // cr7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
