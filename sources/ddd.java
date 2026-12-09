// default package

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ddd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final med b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ued i;
    public tga m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final qed k = new IBinder.DeathRecipient() { // from class: qed
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            ddd dddVar = ddd.this;
            int i = 0;
            dddVar.b.b("reportBinderDeath", new Object[0]);
            if (dddVar.j.get() != null) {
                ffc.d();
                return;
            }
            dddVar.b.b("%s : Binder has died.", dddVar.c);
            ArrayList arrayList = dddVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((oed) obj).a(new RemoteException(String.valueOf(dddVar.c).concat(" : Binder has died.")));
            }
            dddVar.d.clear();
            synchronized (dddVar.f) {
                dddVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [qed] */
    public ddd(Context context, med medVar, String str, Intent intent, ued uedVar) {
        this.a = context;
        this.b = medVar;
        this.c = str;
        this.h = intent;
        this.i = uedVar;
    }

    public static void b(ddd dddVar, oed oedVar) {
        IInterface iInterface = dddVar.n;
        med medVar = dddVar.b;
        ArrayList arrayList = dddVar.d;
        int i = 0;
        if (iInterface != null || dddVar.g) {
            if (!dddVar.g) {
                oedVar.run();
                return;
            } else {
                medVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(oedVar);
                return;
            }
        }
        medVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(oedVar);
        tga tgaVar = new tga(dddVar, (byte) 1);
        dddVar.m = tgaVar;
        dddVar.g = true;
        if (dddVar.a.bindService(dddVar.h, tgaVar, 1)) {
            return;
        }
        medVar.b("Failed to bind to the service.", new Object[0]);
        dddVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((oed) obj).a(new edd("Failed to bind to the service."));
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = o;
        synchronized (hashMap) {
            if (!hashMap.containsKey(this.c)) {
                HandlerThread handlerThread = new HandlerThread(this.c, 10);
                handlerThread.start();
                hashMap.put(this.c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) hashMap.get(this.c);
        }
        return handler;
    }

    public final void c(oed oedVar, TaskCompletionSource taskCompletionSource) {
        a().post(new sed(this, oedVar.c(), taskCompletionSource, oedVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new cdd(this, (byte) 1));
    }

    public final void e() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
