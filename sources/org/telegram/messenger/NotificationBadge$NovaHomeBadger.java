package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements mt7 {
    @Override // mt7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", ot7.d.getPackageName() + "/" + ot7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // mt7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
