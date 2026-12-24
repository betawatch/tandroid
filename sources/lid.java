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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lid {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final ujd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final ckd i;
    public vja m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final yjd k = new IBinder.DeathRecipient() { // from class: yjd
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            lid lidVar = lid.this;
            int i = 0;
            lidVar.b.b("reportBinderDeath", new Object[0]);
            if (lidVar.j.get() != null) {
                gic.e();
                return;
            }
            lidVar.b.b("%s : Binder has died.", lidVar.c);
            ArrayList arrayList = lidVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((wjd) obj).a(new RemoteException(String.valueOf(lidVar.c).concat(" : Binder has died.")));
            }
            lidVar.d.clear();
            synchronized (lidVar.f) {
                lidVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [yjd] */
    public lid(Context context, ujd ujdVar, String str, Intent intent, ckd ckdVar) {
        this.a = context;
        this.b = ujdVar;
        this.c = str;
        this.h = intent;
        this.i = ckdVar;
    }

    public static void b(lid lidVar, wjd wjdVar) {
        IInterface iInterface = lidVar.n;
        ujd ujdVar = lidVar.b;
        ArrayList arrayList = lidVar.d;
        int i = 0;
        if (iInterface != null || lidVar.g) {
            if (!lidVar.g) {
                wjdVar.run();
                return;
            } else {
                ujdVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(wjdVar);
                return;
            }
        }
        ujdVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(wjdVar);
        vja vjaVar = new vja(lidVar, (byte) 1);
        lidVar.m = vjaVar;
        lidVar.g = true;
        if (lidVar.a.bindService(lidVar.h, vjaVar, 1)) {
            return;
        }
        ujdVar.b("Failed to bind to the service.", new Object[0]);
        lidVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wjd) obj).a(new mid("Failed to bind to the service."));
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

    public final void c(wjd wjdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new akd(this, wjdVar.c(), taskCompletionSource, wjdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new kid(this, (byte) 1));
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
