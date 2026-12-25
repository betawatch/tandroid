package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements j28 {
    @Override // j28
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", l28.d.getPackageName() + "/" + l28.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // j28
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
