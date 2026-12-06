package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements mt7 {
    @Override // mt7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", ot7.d.getPackageName());
        intent.putExtra("CNAME", ot7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (ot7.a(intent)) {
            ul.e3(new vk(intent, (byte) 1));
        }
    }

    @Override // mt7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
