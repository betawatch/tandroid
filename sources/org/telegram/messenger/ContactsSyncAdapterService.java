package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static tw2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        tw2 tw2Var = a;
        if (tw2Var == null) {
            tw2Var = new tw2(this, true);
            a = tw2Var;
        }
        return tw2Var.getSyncAdapterBinder();
    }
}
