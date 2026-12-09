package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements ru7 {
    @Override // ru7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", tu7.d.getPackageName());
        intent.putExtra("CNAME", tu7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (tu7.a(intent)) {
            bm.f3(new bl(intent, (byte) 1));
        }
    }

    @Override // ru7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
