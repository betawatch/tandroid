package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class NotificationBadge$AdwHomeBadger implements sr7 {
    @Override // sr7
    public final void a(int i) {
        Intent intent = new Intent("org.adw.launcher.counter.SEND");
        intent.putExtra("PNAME", ur7.d.getPackageName());
        intent.putExtra("CNAME", ur7.d.getClassName());
        intent.putExtra("COUNT", i);
        if (ur7.a(intent)) {
            pl.e3(new pk(intent, (byte) 1));
        }
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("org.adw.launcher", "org.adwfreak.launcher");
    }
}
