package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements sw7 {
    @Override // sw7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", uw7.d.getPackageName());
        intent.putExtra("CNAME", uw7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (uw7.a(intent)) {
            nm.h3(new nl(intent, (byte) 1));
        }
    }

    @Override // sw7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
