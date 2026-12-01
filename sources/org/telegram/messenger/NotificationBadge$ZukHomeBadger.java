package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements br7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // br7
    public final void a(int i) {
        gl.d3(new cp7(this, sw6.j(i, "app_badge_count"), (byte) 8));
    }

    @Override // br7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
