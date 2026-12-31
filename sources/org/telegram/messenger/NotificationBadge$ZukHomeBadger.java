package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements ks7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // ks7
    public final void a(int i) {
        pm.h3(new dr7(this, dd8.h(i, "app_badge_count"), (byte) 6));
    }

    @Override // ks7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
