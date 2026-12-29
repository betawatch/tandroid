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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dfi implements Continuation {
    public final Object a;
    public final Object b;

    public dfi(IBinder iBinder) {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.a = new Messenger(iBinder);
            this.b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.b = new gtg(iBinder);
            this.a = null;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        zz9 zz9Var = (zz9) this.a;
        Bundle bundle = (Bundle) this.b;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : zz9Var.d(bundle).onSuccessTask(ds3.d, rpf.a);
    }

    public dfi(Context context) {
        this.b = new AtomicLong(-1L);
        this.a = new if4(context, if4.o, new eie("mlkit:vision"), t75.c);
    }

    public /* synthetic */ dfi(zz9 zz9Var, Bundle bundle) {
        this.a = zz9Var;
        this.b = bundle;
    }
}
