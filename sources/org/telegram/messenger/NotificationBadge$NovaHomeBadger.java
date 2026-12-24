package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements lw7 {
    @Override // lw7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", nw7.d.getPackageName() + "/" + nw7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // lw7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
