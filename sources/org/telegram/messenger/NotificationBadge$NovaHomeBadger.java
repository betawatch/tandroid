package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements mv7 {
    @Override // mv7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", ov7.d.getPackageName() + "/" + ov7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // mv7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
