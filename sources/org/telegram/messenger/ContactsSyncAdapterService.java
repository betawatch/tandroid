package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static aw2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        aw2 aw2Var = a;
        if (aw2Var == null) {
            aw2Var = new aw2(this, true);
            a = aw2Var;
        }
        return aw2Var.getSyncAdapterBinder();
    }
}
