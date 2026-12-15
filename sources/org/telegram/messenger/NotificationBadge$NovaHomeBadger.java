package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements gv7 {
    @Override // gv7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", iv7.d.getPackageName() + "/" + iv7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // gv7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
