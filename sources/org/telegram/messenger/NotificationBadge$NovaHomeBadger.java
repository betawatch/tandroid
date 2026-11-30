package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements so7 {
    @Override // so7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", uo7.d.getPackageName() + "/" + uo7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // so7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
