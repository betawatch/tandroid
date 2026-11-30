package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements so7 {
    @Override // so7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", uo7.d.getClassName());
        bundle.putInt("badgenumber", i);
        gl.d3(new vi7(bundle, (byte) 10));
    }

    @Override // so7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
