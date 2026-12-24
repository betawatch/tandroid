package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements w28 {
    @Override // w28
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", z28.d.getPackageName() + "/" + z28.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // w28
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
