// default package

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jzf implements Continuation {
    public final Object a;
    public final Object b;

    public jzf(IBinder iBinder) {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.a = new Messenger(iBinder);
            this.b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.b = new ide(iBinder);
            this.a = null;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        i6a i6aVar = (i6a) this.a;
        Bundle bundle = (Bundle) this.b;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : i6aVar.d(bundle).onSuccessTask(cu3.d, r9d.a);
    }

    public jzf(Context context) {
        this.b = new AtomicLong(-1L);
        this.a = new di4(context, di4.o, new q2c("mlkit:vision"), sa5.c);
    }

    public /* synthetic */ jzf(i6a i6aVar, Bundle bundle) {
        this.a = i6aVar;
        this.b = bundle;
    }
}
