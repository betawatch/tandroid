package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements d28 {
    @Override // d28
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", g28.d.getPackageName() + "/" + g28.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // d28
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
