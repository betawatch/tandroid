package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements rr7 {
    @Override // rr7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", tr7.d.getPackageName() + "/" + tr7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // rr7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
