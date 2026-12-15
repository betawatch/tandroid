package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements iv7 {
    @Override // iv7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", kv7.d.getPackageName());
        intent.putExtra("CNAME", kv7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (kv7.a(intent)) {
            bm.f3(new bl(intent, (byte) 1));
        }
    }

    @Override // iv7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
