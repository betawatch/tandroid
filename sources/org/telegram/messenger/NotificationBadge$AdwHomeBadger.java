package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements wp7 {
    @Override // wp7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", zp7.d.getPackageName());
        intent.putExtra("CNAME", zp7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (zp7.a(intent)) {
            pm.h3(new pl(intent, (byte) 1));
        }
    }

    @Override // wp7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
