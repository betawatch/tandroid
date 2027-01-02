package org.telegram.messenger;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class NotificationBadge$ZukHomeBadger implements wp7 {
    public final Uri a = Uri.parse("content://com.android.badge/badge");

    @Override // wp7
    public final void a(int i) {
        pm.h3(new qo7(this, s98.h(i, "app_badge_count"), (byte) 6));
    }

    @Override // wp7
    public final List b() {
        return Collections.singletonList("com.zui.launcher");
    }
}
