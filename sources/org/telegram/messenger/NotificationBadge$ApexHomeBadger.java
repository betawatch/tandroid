package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements ks7 {
    @Override // ks7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", ms7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", ms7.d.getClassName());
        if (ms7.a(intent)) {
            pm.h3(new pl(intent, (byte) 2));
        }
    }

    @Override // ks7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
