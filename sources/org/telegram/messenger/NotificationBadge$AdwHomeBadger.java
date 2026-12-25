package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements j28 {
    @Override // j28
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", l28.d.getPackageName());
        intent.putExtra("CNAME", l28.d.getClassName());
        intent.putExtra("COUNT", i);
        if (l28.a(intent)) {
            cn.g3(new cm(intent, (byte) 1));
        }
    }

    @Override // j28
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
