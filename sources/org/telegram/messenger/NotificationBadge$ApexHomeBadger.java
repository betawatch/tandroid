package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements j28 {
    @Override // j28
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", l28.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", l28.d.getClassName());
        if (l28.a(intent)) {
            cn.g3(new cm(intent, (byte) 2));
        }
    }

    @Override // j28
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
