package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements so7 {
    @Override // so7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", uo7.d.getPackageName());
        intent.putExtra("CNAME", uo7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (uo7.a(intent)) {
            gl.d3(new gk(intent, (byte) 1));
        }
    }

    @Override // so7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
