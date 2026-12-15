package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements fv7 {
    @Override // fv7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", hv7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", hv7.d.getClassName());
        if (hv7.a(intent)) {
            bm.f3(new bl(intent, (byte) 2));
        }
    }

    @Override // fv7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
