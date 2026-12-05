package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements ft7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // ft7
    public final void a(int i) {
        pl.e3(new mj7(this, wx6.j(i, "app_badge_count"), (byte) 19));
    }

    @Override // ft7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
