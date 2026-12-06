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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class kcd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final tdd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final bed i;
    public yfa m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final xdd k = new IBinder.DeathRecipient() { // from class: xdd
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            kcd kcdVar = kcd.this;
            int i = 0;
            kcdVar.b.b("reportBinderDeath", new Object[0]);
            if (kcdVar.j.get() != null) {
                lec.d();
                return;
            }
            kcdVar.b.b("%s : Binder has died.", kcdVar.c);
            ArrayList arrayList = kcdVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((vdd) obj).a(new RemoteException(String.valueOf(kcdVar.c).concat(" : Binder has died.")));
            }
            kcdVar.d.clear();
            synchronized (kcdVar.f) {
                kcdVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [xdd] */
    public kcd(Context context, tdd tddVar, String str, Intent intent, bed bedVar) {
        this.a = context;
        this.b = tddVar;
        this.c = str;
        this.h = intent;
        this.i = bedVar;
    }

    public static void b(kcd kcdVar, vdd vddVar) {
        IInterface iInterface = kcdVar.n;
        tdd tddVar = kcdVar.b;
        ArrayList arrayList = kcdVar.d;
        int i = 0;
        if (iInterface != null || kcdVar.g) {
            if (!kcdVar.g) {
                vddVar.run();
                return;
            } else {
                tddVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(vddVar);
                return;
            }
        }
        tddVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(vddVar);
        yfa yfaVar = new yfa(kcdVar, (byte) 1);
        kcdVar.m = yfaVar;
        kcdVar.g = true;
        if (kcdVar.a.bindService(kcdVar.h, yfaVar, 1)) {
            return;
        }
        tddVar.b("Failed to bind to the service.", new Object[0]);
        kcdVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vdd) obj).a(new lcd("Failed to bind to the service."));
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

    public final void c(vdd vddVar, TaskCompletionSource taskCompletionSource) {
        a().post(new zdd(this, vddVar.c(), taskCompletionSource, vddVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new jcd(this, (byte) 1));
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
