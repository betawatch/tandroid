package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements br7 {
    @Override // br7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", dr7.d.getPackageName());
        intent.putExtra("CNAME", dr7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (dr7.a(intent)) {
            gl.d3(new gk(intent, (byte) 1));
        }
    }

    @Override // br7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
