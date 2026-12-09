package org.telegram.messenger;

import android.content.Intent;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class NotificationBadge$ApexHomeBadger implements ru7 {
    @Override // ru7
    public final void a(int i) {
        Intent intent = new Intent("com.anddoes.launcher.COUNTER_CHANGED");
        intent.putExtra("package", tu7.d.getPackageName());
        intent.putExtra("count", i);
        intent.putExtra("class", tu7.d.getClassName());
        if (tu7.a(intent)) {
            bm.f3(new bl(intent, (byte) 2));
        }
    }

    @Override // ru7
    public final List b() {
        return Arrays.asList("com.anddoes.launcher");
    }
}
