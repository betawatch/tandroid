// default package

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ahd extends ai9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ahd(Object obj, Looper looper, byte b) {
        super(looper, (byte) 1);
        this.a = b;
        this.b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        switch (this.a) {
            case 0:
                chd chdVar = (chd) this.b;
                int i = message.what;
                if (i == 1) {
                    ReentrantLock reentrantLock = chdVar.b;
                    reentrantLock.lock();
                    try {
                        if (chdVar.h()) {
                            chdVar.l();
                        }
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                if (i == 2) {
                    chdVar.j();
                    return;
                }
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                sb.append("Unknown message id: ");
                sb.append(i);
                Log.w("GoogleApiClientImpl", sb.toString());
                return;
            default:
                int i2 = message.what;
                if (i2 != 1) {
                    if (i2 == 2) {
                        throw ((RuntimeException) message.obj);
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 20);
                    sb2.append("Unknown message id: ");
                    sb2.append(i2);
                    Log.w("GACStateManager", sb2.toString());
                    return;
                }
                ghd ghdVar = (ghd) message.obj;
                hhd hhdVar = (hhd) this.b;
                ghdVar.getClass();
                hhdVar.a.lock();
                try {
                    if (hhdVar.m == ghdVar.a) {
                        ghdVar.a();
                    }
                    return;
                } finally {
                    hhdVar.a.unlock();
                }
        }
    }
}
