package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements mv7 {
    @Override // mv7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", ov7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", ov7.d.getClassName());
        if (ov7.a(intent)) {
            nm.h3(new nl(intent, (byte) 2));
        }
    }

    @Override // mv7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
