package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements mt7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // mt7
    public final void a(int i) {
        ul.e3(new sj7(this, ez6.j(i, "app_badge_count"), (byte) 18));
    }

    @Override // mt7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
