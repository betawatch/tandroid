package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements w28 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // w28
    public final void a(int i) {
        cn.g3(new d28(this, dg9.i(i, "app_badge_count"), (byte) 4));
    }

    @Override // w28
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
