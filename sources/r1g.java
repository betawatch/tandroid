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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r1g {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final a3g b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final i3g i;
    public cha m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final e3g k = new IBinder.DeathRecipient() { // from class: e3g
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            r1g r1gVar = r1g.this;
            int i = 0;
            r1gVar.b.b("reportBinderDeath", new Object[0]);
            if (r1gVar.j.get() != null) {
                wte.g();
                return;
            }
            r1gVar.b.b("%s : Binder has died.", r1gVar.c);
            ArrayList arrayList = r1gVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((c3g) obj).a(new RemoteException(String.valueOf(r1gVar.c).concat(" : Binder has died.")));
            }
            r1gVar.d.clear();
            synchronized (r1gVar.f) {
                r1gVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [e3g] */
    public r1g(Context context, a3g a3gVar, String str, Intent intent, i3g i3gVar) {
        this.a = context;
        this.b = a3gVar;
        this.c = str;
        this.h = intent;
        this.i = i3gVar;
    }

    public static void b(r1g r1gVar, c3g c3gVar) {
        IInterface iInterface = r1gVar.n;
        a3g a3gVar = r1gVar.b;
        ArrayList arrayList = r1gVar.d;
        int i = 0;
        if (iInterface != null || r1gVar.g) {
            if (!r1gVar.g) {
                c3gVar.run();
                return;
            } else {
                a3gVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(c3gVar);
                return;
            }
        }
        a3gVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(c3gVar);
        cha chaVar = new cha(r1gVar, (byte) 1);
        r1gVar.m = chaVar;
        r1gVar.g = true;
        if (r1gVar.a.bindService(r1gVar.h, chaVar, 1)) {
            return;
        }
        a3gVar.b("Failed to bind to the service.", new Object[0]);
        r1gVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((c3g) obj).a(new s1g("Failed to bind to the service."));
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

    public final void c(c3g c3gVar, TaskCompletionSource taskCompletionSource) {
        a().post(new g3g(this, c3gVar.c(), taskCompletionSource, c3gVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new q1g(this, (byte) 1));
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
