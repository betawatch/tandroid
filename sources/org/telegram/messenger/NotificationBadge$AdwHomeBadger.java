package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements w28 {
    @Override // w28
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", z28.d.getPackageName());
        intent.putExtra("CNAME", z28.d.getClassName());
        intent.putExtra("COUNT", i);
        if (z28.a(intent)) {
            cn.g3(new cm(intent, (byte) 1));
        }
    }

    @Override // w28
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
