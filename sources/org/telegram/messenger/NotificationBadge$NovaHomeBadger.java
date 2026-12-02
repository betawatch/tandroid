package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements sr7 {
    @Override // sr7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", ur7.d.getPackageName() + "/" + ur7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
