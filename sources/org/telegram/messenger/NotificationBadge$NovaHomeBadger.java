package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements ks7 {
    @Override // ks7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", ms7.d.getPackageName() + "/" + ms7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // ks7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
