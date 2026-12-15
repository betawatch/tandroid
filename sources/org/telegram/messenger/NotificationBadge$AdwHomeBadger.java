package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements gv7 {
    @Override // gv7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", iv7.d.getPackageName());
        intent.putExtra("CNAME", iv7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (iv7.a(intent)) {
            bm.f3(new bl(intent, (byte) 1));
        }
    }

    @Override // gv7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
