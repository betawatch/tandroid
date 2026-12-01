package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements cr7 {
    @Override // cr7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", er7.d.getPackageName());
        intent.putExtra("CNAME", er7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (er7.a(intent)) {
            gl.d3(new gk(intent, (byte) 1));
        }
    }

    @Override // cr7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
