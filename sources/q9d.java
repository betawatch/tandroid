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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class q9d {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final zad b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final hbd i;
    public qda m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final dbd k = new IBinder.DeathRecipient() { // from class: dbd
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            q9d q9dVar = q9d.this;
            int i = 0;
            q9dVar.b.b("reportBinderDeath", new Object[0]);
            if (q9dVar.j.get() != null) {
                kic.d();
                return;
            }
            q9dVar.b.b("%s : Binder has died.", q9dVar.c);
            ArrayList arrayList = q9dVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((bbd) obj).a(new RemoteException(String.valueOf(q9dVar.c).concat(" : Binder has died.")));
            }
            q9dVar.d.clear();
            synchronized (q9dVar.f) {
                q9dVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [dbd] */
    public q9d(Context context, zad zadVar, String str, Intent intent, hbd hbdVar) {
        this.a = context;
        this.b = zadVar;
        this.c = str;
        this.h = intent;
        this.i = hbdVar;
    }

    public static void b(q9d q9dVar, bbd bbdVar) {
        IInterface iInterface = q9dVar.n;
        zad zadVar = q9dVar.b;
        ArrayList arrayList = q9dVar.d;
        int i = 0;
        if (iInterface != null || q9dVar.g) {
            if (!q9dVar.g) {
                bbdVar.run();
                return;
            } else {
                zadVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(bbdVar);
                return;
            }
        }
        zadVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(bbdVar);
        qda qdaVar = new qda(q9dVar, (byte) 1);
        q9dVar.m = qdaVar;
        q9dVar.g = true;
        if (q9dVar.a.bindService(q9dVar.h, qdaVar, 1)) {
            return;
        }
        zadVar.b("Failed to bind to the service.", new Object[0]);
        q9dVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bbd) obj).a(new r9d("Failed to bind to the service."));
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

    public final void c(bbd bbdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new fbd(this, bbdVar.c(), taskCompletionSource, bbdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new p9d(this, (byte) 1));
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
