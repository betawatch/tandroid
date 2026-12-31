package com.google.firebase.messaging;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static ina l;
    public static x19 m = new cr2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final rk4 a;
    public final Context b;
    public final sq c;
    public final hm2 d;
    public final k49 e;
    public final gk4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final hj7 i;
    public final al4 j;
    public boolean k;

    public FirebaseMessaging(rk4 rk4Var, x19 x19Var, x19 x19Var2, al4 al4Var, x19 x19Var3, ihb ihbVar) {
        rk4Var.a();
        Context context = rk4Var.a;
        hj7 hj7Var = new hj7();
        final byte b = 0;
        hj7Var.a = (byte) 0;
        hj7Var.d = context;
        rk4Var.a();
        bu9 bu9Var = new bu9(rk4Var.a);
        sq sqVar = new sq();
        sqVar.a = rk4Var;
        sqVar.b = hj7Var;
        sqVar.c = bu9Var;
        sqVar.d = x19Var;
        sqVar.e = x19Var2;
        sqVar.f = al4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new yv7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new yv7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new yv7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = x19Var3;
        this.a = rk4Var;
        this.f = new gk4(this, ihbVar);
        rk4Var.a();
        Context context2 = rk4Var.a;
        this.b = context2;
        ra4 ra4Var = new ra4();
        this.i = hj7Var;
        this.c = sqVar;
        this.j = al4Var;
        hm2 hm2Var = new hm2(context2, rk4Var, al4Var, sqVar, hj7Var);
        this.d = hm2Var;
        this.e = new k49(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        rk4Var.a();
        Context context3 = rk4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(ra4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (hm2Var.v()) {
            dl4 dl4Var = new dl4(this);
            zk4 zk4Var = (zk4) al4Var;
            synchronized (zk4Var) {
                zk4Var.j.add(dl4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: el4
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task forException;
                int i;
                byte b3 = b;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (b3) {
                    case 0:
                        if (firebaseMessaging.f.D() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        re.n(context4);
                        sq sqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = j7i.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                bu9 bu9Var2 = (bu9) sqVar2.c;
                                if (bu9Var2.c.b() >= 241100000) {
                                    Bundle m2 = os2.m("proxy_retention", g);
                                    nti t = nti.t(bu9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new joi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new mc((byte) 1), new y51(context4, g, (byte) 12));
                            }
                        }
                        if (firebaseMessaging.g()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new yv7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new d7f(context2, scheduledThreadPoolExecutor2, hj7Var, rk4Var, this, al4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new fl4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: el4
            public final /* synthetic */ FirebaseMessaging b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Task forException;
                int i;
                byte b3 = b2;
                FirebaseMessaging firebaseMessaging = this.b;
                switch (b3) {
                    case 0:
                        if (firebaseMessaging.f.D() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        re.n(context4);
                        sq sqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = j7i.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                bu9 bu9Var2 = (bu9) sqVar2.c;
                                if (bu9Var2.c.b() >= 241100000) {
                                    Bundle m2 = os2.m("proxy_retention", g);
                                    nti t = nti.t(bu9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new joi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new mc((byte) 1), new y51(context4, g, (byte) 12));
                            }
                        }
                        if (firebaseMessaging.g()) {
                            firebaseMessaging.e();
                            return;
                        }
                        return;
                }
            }
        });
    }

    public static void b(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = n;
            if (scheduledThreadPoolExecutor == null) {
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new yv7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized ina c(Context context) {
        ina inaVar;
        synchronized (FirebaseMessaging.class) {
            inaVar = l;
            if (inaVar == null) {
                inaVar = new ina(context);
                l = inaVar;
            }
        }
        return inaVar;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(rk4 rk4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) rk4Var.b(FirebaseMessaging.class);
            z6i.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        i40 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = hj7.b(this.a);
        k49 k49Var = this.e;
        synchronized (k49Var) {
            task = (Task) ((cu) k49Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                hm2 hm2Var = this.d;
                task = hm2Var.K().continueWithTask(Executors.newSingleThreadExecutor(new yv7("Firebase-Messaging-Task")), new dz4((Object) hm2Var, (byte) 4)).onSuccessTask(this.h, new qu2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) k49Var.b, new ga8((Object) k49Var, (Object) b, (byte) 24));
                ((cu) k49Var.c).put(b, task);
            } else if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Joining ongoing request for: " + b);
            }
        }
        try {
            return (String) Tasks.await(task);
        } catch (InterruptedException | ExecutionException e) {
            throw new IOException("FCM Registration failed!", e);
        }
    }

    public final i40 d() {
        i40 f;
        ina c = c(this.b);
        rk4 rk4Var = this.a;
        rk4Var.a();
        String d = "[DEFAULT]".equals(rk4Var.b) ? "" : rk4Var.d();
        String b = hj7.b(this.a);
        synchronized (c) {
            f = i40.f(((SharedPreferences) c.b).getString(d + "|T|" + b + "|*", null));
        }
        return f;
    }

    public final void e() {
        Task forException;
        int i;
        bu9 bu9Var = (bu9) this.c.c;
        byte b = 1;
        if (bu9Var.c.b() >= 241100000) {
            nti t = nti.t(bu9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new joi(i, 5, bundle, (byte) 1)).continueWith(nq3.d, ntf.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new fl4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        re.n(context);
        if (!re.p(context)) {
            return false;
        }
        if (this.a.b(zk.class) == null) {
            return a4i.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new xs0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(i40 i40Var) {
        String str;
        if (i40Var != null) {
            String str2 = (String) i40Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= i40Var.a + 604800000 && a.equals((String) i40Var.c)) {
                if (!this.d.v()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((zk4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
