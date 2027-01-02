package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements wp7 {
    @Override // wp7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", zp7.d.getPackageName() + "/" + zp7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // wp7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
