package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements cp7 {
    @Override // cp7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", ep7.d.getPackageName());
        intent.putExtra("CNAME", ep7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (ep7.a(intent)) {
            hm.c3(new hl(intent, (byte) 1));
        }
    }

    @Override // cp7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
