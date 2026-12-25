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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sqd {
    public static final HashMap o = new HashMap();
    public final Context a;
    public final bsd b;
    public final String c;
    public boolean g;
    public final Intent h;
    public final jsd i;
    public nqa m;
    public IInterface n;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final fsd k = new IBinder.DeathRecipient() { // from class: fsd
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            sqd sqdVar = sqd.this;
            int i = 0;
            sqdVar.b.b("reportBinderDeath", new Object[0]);
            if (sqdVar.j.get() != null) {
                qac.n();
                return;
            }
            sqdVar.b.b("%s : Binder has died.", sqdVar.c);
            ArrayList arrayList = sqdVar.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((dsd) obj).a(new RemoteException(String.valueOf(sqdVar.c).concat(" : Binder has died.")));
            }
            sqdVar.d.clear();
            synchronized (sqdVar.f) {
                sqdVar.e();
            }
        }
    };
    public final AtomicInteger l = new AtomicInteger(0);
    public final WeakReference j = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [fsd] */
    public sqd(Context context, bsd bsdVar, String str, Intent intent, jsd jsdVar) {
        this.a = context;
        this.b = bsdVar;
        this.c = str;
        this.h = intent;
        this.i = jsdVar;
    }

    public static void b(sqd sqdVar, dsd dsdVar) {
        IInterface iInterface = sqdVar.n;
        bsd bsdVar = sqdVar.b;
        ArrayList arrayList = sqdVar.d;
        int i = 0;
        if (iInterface != null || sqdVar.g) {
            if (!sqdVar.g) {
                dsdVar.run();
                return;
            } else {
                bsdVar.b("Waiting to bind to the service.", new Object[0]);
                arrayList.add(dsdVar);
                return;
            }
        }
        bsdVar.b("Initiate binding to the service.", new Object[0]);
        arrayList.add(dsdVar);
        nqa nqaVar = new nqa(sqdVar, (byte) 1);
        sqdVar.m = nqaVar;
        sqdVar.g = true;
        if (sqdVar.a.bindService(sqdVar.h, nqaVar, 1)) {
            return;
        }
        bsdVar.b("Failed to bind to the service.", new Object[0]);
        sqdVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dsd) obj).a(new tqd("Failed to bind to the service."));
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

    public final void c(dsd dsdVar, TaskCompletionSource taskCompletionSource) {
        a().post(new hsd(this, dsdVar.c(), taskCompletionSource, dsdVar));
    }

    public final void d(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f) {
            this.e.remove(taskCompletionSource);
        }
        a().post(new rqd(this, (byte) 1));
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
