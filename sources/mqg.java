// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mqg implements tig, Continuation {
    public Object a;
    public Object b;

    public mqg(IBinder iBinder) {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.a = new Messenger(iBinder);
            this.b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.b = new u0h(iBinder);
            this.a = null;
        }
    }

    @Override // tig
    public final void a(Bitmap bitmap) {
        rpg rpgVar = (rpg) this.a;
        rpgVar.c = bitmap;
        kii kiiVar = (kii) this.b;
        kiiVar.l = rpgVar;
        kiiVar.b();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        bu9 bu9Var = (bu9) this.a;
        Bundle bundle = (Bundle) this.b;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : bu9Var.d(bundle).onSuccessTask(nq3.d, uxf.a);
    }

    public mqg(Context context, byte b) {
        switch (b) {
            case 8:
                this.b = new AtomicLong(-1L);
                this.a = new fd4(context, fd4.o, new gre("mlkit:vision"), y45.c);
                break;
            default:
                this.a = context;
                break;
        }
    }
}
