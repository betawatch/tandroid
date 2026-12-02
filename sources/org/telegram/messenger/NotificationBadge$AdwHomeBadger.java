package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
