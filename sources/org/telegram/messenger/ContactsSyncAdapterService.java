package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static yv2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        yv2 yv2Var = a;
        if (yv2Var == null) {
            yv2Var = new yv2(this, true);
            a = yv2Var;
        }
        return yv2Var.getSyncAdapterBinder();
    }
}
