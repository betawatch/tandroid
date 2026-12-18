package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements i18 {
    @Override // i18
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", l18.d.getPackageName() + "/" + l18.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // i18
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
