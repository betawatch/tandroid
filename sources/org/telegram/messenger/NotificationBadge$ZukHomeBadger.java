package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
