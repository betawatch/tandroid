package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements cp7 {
    @Override // cp7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", ep7.d.getPackageName() + "/" + ep7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // cp7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
