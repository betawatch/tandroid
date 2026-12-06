package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements mt7 {
    @Override // mt7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", ot7.d.getClassName());
        bundle.putInt("badgenumber", i);
        ul.e3(new ub7(bundle, (byte) 19));
    }

    @Override // mt7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
