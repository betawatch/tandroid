package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements w28 {
    @Override // w28
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", z28.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", z28.d.getClassName());
        if (z28.a(intent)) {
            cn.g3(new cm(intent, (byte) 2));
        }
    }

    @Override // w28
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
