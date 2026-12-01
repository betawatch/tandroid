package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
