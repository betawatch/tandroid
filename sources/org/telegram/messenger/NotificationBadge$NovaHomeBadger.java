package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements ru7 {
    @Override // ru7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", tu7.d.getPackageName() + "/" + tu7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // ru7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
