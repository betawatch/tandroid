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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h7d {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final q8d b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final y8d i;
    public mba m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final u8d k = new IBinder.DeathRecipient() { // from class: u8d
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            h7d h7dVar = h7d.this;
            int i = 0;
            h7dVar.b.b("reportBinderDeath", new Object[0]);
            if (h7dVar.j.get() != null) {
                xjc.d();
                return;
            }
            h7dVar.b.b("%s : Binder has died.", h7dVar.c);
            ArrayList arrayList = h7dVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((s8d) obj).a(new RemoteException(String.valueOf(h7dVar.c).concat(" : Binder has died.")));
            }
            h7dVar.d.clear();
            synchronized (h7dVar.f) {
                h7dVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [u8d] */
    public h7d(Context context, q8d q8dVar, String str, Intent intent, y8d y8dVar) {
        this.a = context;
        this.b = q8dVar;
        this.c = str;
        this.h = intent;
        this.i = y8dVar;
    }

    public static void b(h7d h7dVar, s8d s8dVar) {
        IInterface iInterface = h7dVar.n;
        q8d q8dVar = h7dVar.b;
        ArrayList arrayList = h7dVar.d;
        int i = 0;
        if (iInterface != null || h7dVar.g) {
            if (!h7dVar.g) {
                s8dVar.run();
                return;
            } else {
                q8dVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(s8dVar);
                return;
            }
        }
        q8dVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(s8dVar);
        mba mbaVar = new mba(h7dVar, (byte) 1);
        h7dVar.m = mbaVar;
        h7dVar.g = true;
        if (h7dVar.a.bindService(h7dVar.h, mbaVar, 1)) {
            return;
        }
        q8dVar.b("Failed to bind to the service.", new Object[0]);
        h7dVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s8d) obj).a(new i7d("Failed to bind to the service."));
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

    public final void c(s8d s8dVar, TaskCompletionSource taskCompletionSource) {
        a().post(new w8d(this, s8dVar.c(), taskCompletionSource, s8dVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new g7d(this, (byte) 1));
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
