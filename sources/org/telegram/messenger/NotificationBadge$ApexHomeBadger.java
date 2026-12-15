package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements iv7 {
    @Override // iv7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", kv7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", kv7.d.getClassName());
        if (kv7.a(intent)) {
            bm.f3(new bl(intent, (byte) 2));
        }
    }

    @Override // iv7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
