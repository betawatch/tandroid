package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements sr7 {
    @Override // sr7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", ur7.d.getPackageName() + "/" + ur7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // sr7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
