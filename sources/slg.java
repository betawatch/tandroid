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
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class slg implements smg, nig, Continuation {
    public Object a;
    public Object b;

    public slg(IBinder iBinder) {
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.a = new Messenger(iBinder);
            this.b = null;
        } else {
            if (!Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
                Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
                throw new RemoteException();
            }
            this.b = new n0h(iBinder);
            this.a = null;
        }
    }

    @Override // nig
    public final void d(Bitmap bitmap) {
        ubg ubgVar = (ubg) this.a;
        ubgVar.c = bitmap;
        eii eiiVar = (eii) this.b;
        eiiVar.l = ubgVar;
        eiiVar.b();
    }

    @Override // smg
    public final void f(String str, long j, int i, rhf rhfVar, long j2, long j3) {
        int i2;
        lmg lmgVar = (lmg) this.b;
        if (((smg) this.a) != null) {
            if (i == 2001) {
                Object[] objArr = {Integer.valueOf(lmgVar.i)};
                dg6 dg6Var = lmgVar.a;
                Log.w(dg6Var.a, dg6Var.d("Possibility of local queue out of sync with receiver queue. Refetching sequence number. Current Local Sequence Number = %d", objArr));
                Iterator it = ((pa9) lmgVar.h.b).i.iterator();
                while (it.hasNext()) {
                    ((oa9) it.next()).o();
                }
                i2 = 2001;
            } else {
                i2 = i;
            }
            ((smg) this.a).f(str, j, i2, rhfVar, j2, j3);
        }
    }

    @Override // smg
    public final void m(String str, long j, long j2, long j3) {
        smg smgVar = (smg) this.a;
        if (smgVar != null) {
            smgVar.m(str, j, j2, j3);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        sp9 sp9Var = (sp9) this.a;
        Bundle bundle = (Bundle) this.b;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        return (bundle2 == null || !bundle2.containsKey("google.messenger")) ? task : sp9Var.d(bundle).onSuccessTask(ep3.d, sxf.a);
    }

    public /* synthetic */ slg(Object obj, Object obj2) {
        this.b = obj;
        this.a = obj2;
    }

    public slg(Context context, byte b) {
        switch (b) {
            case 10:
                this.b = new AtomicLong(-1L);
                this.a = new mb4(context, mb4.o, new lre("mlkit:vision"), c35.c);
                break;
            default:
                this.a = context;
                break;
        }
    }
}
