package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements j28 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // j28
    public final void a(int i) {
        cn.g3(new t18(this, hd9.i(i, "app_badge_count"), (byte) 3));
    }

    @Override // j28
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
