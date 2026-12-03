package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
