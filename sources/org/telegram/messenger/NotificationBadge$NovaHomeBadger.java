package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements fv7 {
    @Override // fv7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", hv7.d.getPackageName() + "/" + hv7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // fv7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
