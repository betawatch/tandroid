package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements zp7 {
    @Override // zp7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", bq7.d.getPackageName() + "/" + bq7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // zp7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
