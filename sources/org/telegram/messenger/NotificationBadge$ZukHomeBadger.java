package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements ru7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // ru7
    public final void a(int i) {
        bm.f3(new sk7(this, j07.j(i, "app_badge_count"), (byte) 21));
    }

    @Override // ru7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
