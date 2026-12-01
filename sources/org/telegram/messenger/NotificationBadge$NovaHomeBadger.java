package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements br7 {
    @Override // br7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", dr7.d.getPackageName() + "/" + dr7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // br7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
