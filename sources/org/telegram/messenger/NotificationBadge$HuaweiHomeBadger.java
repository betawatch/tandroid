package org.telegram.messenger;

import android.os.Bundle;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class NotificationBadge$HuaweiHomeBadger implements wp7 {
    @Override // wp7
    public final void a(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("package", a.b.getPackageName());
        bundle.putString("class", zp7.d.getClassName());
        bundle.putInt("badgenumber", i);
        pm.h3(new xp7(bundle, (byte) 0));
    }

    @Override // wp7
    public final List b() {
        return Arrays.asList("com.huawei.android.launcher");
    }
}
