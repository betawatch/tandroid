package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements mv7 {
    @Override // mv7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", ov7.d.getPackageName());
        intent.putExtra("CNAME", ov7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (ov7.a(intent)) {
            nm.h3(new nl(intent, (byte) 1));
        }
    }

    @Override // mv7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
