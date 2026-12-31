package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements ks7 {
    @Override // ks7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", ms7.d.getPackageName());
        intent.putExtra("CNAME", ms7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (ms7.a(intent)) {
            pm.h3(new pl(intent, (byte) 1));
        }
    }

    @Override // ks7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
