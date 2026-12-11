package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements fu7 {
    @Override // fu7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", hu7.d.getPackageName() + "/" + hu7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // fu7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
