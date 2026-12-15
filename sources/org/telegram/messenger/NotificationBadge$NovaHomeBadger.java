package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements iv7 {
    @Override // iv7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", kv7.d.getPackageName() + "/" + kv7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // iv7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
