package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements cr7 {
    @Override // cr7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", er7.d.getPackageName() + "/" + er7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // cr7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
