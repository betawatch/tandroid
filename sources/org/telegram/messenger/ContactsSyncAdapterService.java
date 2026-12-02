package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
