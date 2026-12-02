package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
