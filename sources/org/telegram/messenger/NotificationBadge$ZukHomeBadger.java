package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements cr7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // cr7
    public final void a(int i) {
        gl.d3(new cp7(this, rw6.j(i, "app_badge_count"), (byte) 9));
    }

    @Override // cr7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
