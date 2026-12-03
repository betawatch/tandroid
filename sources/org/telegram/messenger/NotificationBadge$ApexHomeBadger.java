package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements sr7 {
    @Override // sr7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", ur7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", ur7.d.getClassName());
        if (ur7.a(intent)) {
            pl.e3(new pk(intent, (byte) 2));
        }
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
