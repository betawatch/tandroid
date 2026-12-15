package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static fy2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        fy2 fy2Var = a;
        if (fy2Var == null) {
            fy2Var = new fy2(this, true);
            a = fy2Var;
        }
        return fy2Var.getSyncAdapterBinder();
    }
}
