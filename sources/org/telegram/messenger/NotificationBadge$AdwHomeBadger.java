package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements lw7 {
    @Override // lw7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", nw7.d.getPackageName());
        intent.putExtra("CNAME", nw7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (nw7.a(intent)) {
            bm.g3(new bl(intent, (byte) 1));
        }
    }

    @Override // lw7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
