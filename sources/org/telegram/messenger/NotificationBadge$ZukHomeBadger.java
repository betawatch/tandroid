package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements iv7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // iv7
    public final void a(int i) {
        bm.f3(new il7(this, g37.j(i, "app_badge_count"), (byte) 21));
    }

    @Override // iv7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
