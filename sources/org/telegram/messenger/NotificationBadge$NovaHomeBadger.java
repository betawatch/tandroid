package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements ft7 {
    @Override // ft7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", ht7.d.getPackageName() + "/" + ht7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // ft7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
