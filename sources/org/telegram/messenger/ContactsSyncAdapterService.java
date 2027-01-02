package org.telegram.messenger;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class ContactsSyncAdapterService extends Service {
    public static av2 a;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        av2 av2Var = a;
        if (av2Var == null) {
            av2Var = new av2(this, true);
            a = av2Var;
        }
        return av2Var.getSyncAdapterBinder();
    }
}
