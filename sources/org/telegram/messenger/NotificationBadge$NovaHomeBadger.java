package org.telegram.messenger;

import android.content.ContentValues;
import android.net.Uri;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class NotificationBadge$NovaHomeBadger implements sw7 {
    @Override // sw7
    public final void a(int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("tag", uw7.d.getPackageName() + "/" + uw7.d.getClassName());
        contentValues.put("count", Integer.valueOf(i));
        a.b.getContentResolver().insert(Uri.parse("content://com.teslacoilsw.notifier/unread_count"), contentValues);
    }

    @Override // sw7
    public final List b() {
        return Arrays.asList("com.teslacoilsw.launcher");
    }
}
