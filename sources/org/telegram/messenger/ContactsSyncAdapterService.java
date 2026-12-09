package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static wx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        wx2 wx2Var = a;
        if (wx2Var == null) {
            wx2Var = new wx2(this, true);
            a = wx2Var;
        }
        return wx2Var.getSyncAdapterBinder();
    }
}
