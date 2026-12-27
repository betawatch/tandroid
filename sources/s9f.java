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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s9f {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final bbf b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final jbf i;
    public gqa m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final fbf k = new IBinder.DeathRecipient() { // from class: fbf
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            s9f s9fVar = s9f.this;
            int i = 0;
            s9fVar.b.b("reportBinderDeath", new Object[0]);
            if (s9fVar.j.get() != null) {
                mvd.f();
                return;
            }
            s9fVar.b.b("%s : Binder has died.", s9fVar.c);
            ArrayList arrayList = s9fVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((dbf) obj).a(new RemoteException(String.valueOf(s9fVar.c).concat(" : Binder has died.")));
            }
            s9fVar.d.clear();
            synchronized (s9fVar.f) {
                s9fVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [fbf] */
    public s9f(Context context, bbf bbfVar, String str, Intent intent, jbf jbfVar) {
        this.a = context;
        this.b = bbfVar;
        this.c = str;
        this.h = intent;
        this.i = jbfVar;
    }

    public static void b(s9f s9fVar, dbf dbfVar) {
        IInterface iInterface = s9fVar.n;
        bbf bbfVar = s9fVar.b;
        ArrayList arrayList = s9fVar.d;
        int i = 0;
        if (iInterface != null || s9fVar.g) {
            if (!s9fVar.g) {
                dbfVar.run();
                return;
            } else {
                bbfVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(dbfVar);
                return;
            }
        }
        bbfVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(dbfVar);
        gqa gqaVar = new gqa(s9fVar, (byte) 1);
        s9fVar.m = gqaVar;
        s9fVar.g = true;
        if (s9fVar.a.bindService(s9fVar.h, gqaVar, 1)) {
            return;
        }
        bbfVar.b("Failed to bind to the service.", new Object[0]);
        s9fVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dbf) obj).a(new t9f("Failed to bind to the service."));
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

    public final void c(dbf dbfVar, TaskCompletionSource taskCompletionSource) {
        a().post(new hbf(this, dbfVar.c(), taskCompletionSource, dbfVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new r9f(this, (byte) 1));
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
