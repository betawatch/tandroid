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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pad {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final ybd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final gcd i;
    public gea m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final ccd k = new IBinder.DeathRecipient() { // from class: ccd
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            pad padVar = pad.this;
            int i = 0;
            padVar.b.b("reportBinderDeath", new Object[0]);
            if (padVar.j.get() != null) {
                rkc.c();
                return;
            }
            padVar.b.b("%s : Binder has died.", padVar.c);
            ArrayList arrayList = padVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((acd) obj).a(new RemoteException(String.valueOf(padVar.c).concat(" : Binder has died.")));
            }
            padVar.d.clear();
            synchronized (padVar.f) {
                padVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [ccd] */
    public pad(Context context, ybd ybdVar, String str, Intent intent, gcd gcdVar) {
        this.a = context;
        this.b = ybdVar;
        this.c = str;
        this.h = intent;
        this.i = gcdVar;
    }

    public static void b(pad padVar, acd acdVar) {
        IInterface iInterface = padVar.n;
        ybd ybdVar = padVar.b;
        ArrayList arrayList = padVar.d;
        int i = 0;
        if (iInterface != null || padVar.g) {
            if (!padVar.g) {
                acdVar.run();
                return;
            } else {
                ybdVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(acdVar);
                return;
            }
        }
        ybdVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(acdVar);
        gea geaVar = new gea(padVar, (byte) 1);
        padVar.m = geaVar;
        padVar.g = true;
        if (padVar.a.bindService(padVar.h, geaVar, 1)) {
            return;
        }
        ybdVar.b("Failed to bind to the service.", new Object[0]);
        padVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((acd) obj).a(new qad("Failed to bind to the service."));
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

    public final void c(acd acdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new ecd(this, acdVar.c(), taskCompletionSource, acdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new oad(this, (byte) 1));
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
