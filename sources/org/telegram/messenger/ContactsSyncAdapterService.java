package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static mx2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        mx2 mx2Var = a;
        if (mx2Var == null) {
            mx2Var = new mx2(this, true);
            a = mx2Var;
        }
        return mx2Var.getSyncAdapterBinder();
    }
}
