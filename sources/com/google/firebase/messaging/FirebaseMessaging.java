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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static fw8 l;
    public static e29 m = new ls2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final bl4 a;
    public final Context b;
    public final qp c;
    public final rn2 d;
    public final dm4 e;
    public final pk4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final yj7 i;
    public final kl4 j;
    public boolean k;

    public FirebaseMessaging(bl4 bl4Var, e29 e29Var, e29 e29Var2, kl4 kl4Var, e29 e29Var3, bkb bkbVar) {
        bl4Var.a();
        Context context = bl4Var.a;
        yj7 yj7Var = new yj7();
        final byte b = 0;
        yj7Var.a = (byte) 0;
        yj7Var.d = context;
        bl4Var.a();
        dv9 dv9Var = new dv9(bl4Var.a);
        qp qpVar = new qp();
        qpVar.a = bl4Var;
        qpVar.b = yj7Var;
        qpVar.c = dv9Var;
        qpVar.d = e29Var;
        qpVar.e = e29Var2;
        qpVar.f = kl4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new hv7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new hv7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new hv7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = e29Var3;
        this.a = bl4Var;
        pk4 pk4Var = new pk4();
        pk4Var.d = this;
        pk4Var.b = bkbVar;
        this.f = pk4Var;
        bl4Var.a();
        Context context2 = bl4Var.a;
        this.b = context2;
        za4 za4Var = new za4();
        this.i = yj7Var;
        this.c = qpVar;
        this.j = kl4Var;
        rn2 rn2Var = new rn2(context2, bl4Var, kl4Var, qpVar, yj7Var);
        this.d = rn2Var;
        this.e = new dm4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        bl4Var.a();
        Context context3 = bl4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(za4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (rn2Var.r()) {
            nl4 nl4Var = new nl4(this);
            jl4 jl4Var = (jl4) kl4Var;
            synchronized (jl4Var) {
                jl4Var.j.add(nl4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ol4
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
                        if (firebaseMessaging.f.z() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        ds.j(context4);
                        qp qpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = o3f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                dv9 dv9Var2 = (dv9) qpVar2.c;
                                if (dv9Var2.c.b() >= 241100000) {
                                    Bundle l2 = wt2.l("proxy_retention", g);
                                    prf t = prf.t(dv9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new lmf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new pc((byte) 1), new r51((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new hv7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new m6c(context2, scheduledThreadPoolExecutor2, yj7Var, bl4Var, this, kl4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new pl4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: ol4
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
                        if (firebaseMessaging.f.z() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        ds.j(context4);
                        qp qpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = o3f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                dv9 dv9Var2 = (dv9) qpVar2.c;
                                if (dv9Var2.c.b() >= 241100000) {
                                    Bundle l2 = wt2.l("proxy_retention", g);
                                    prf t = prf.t(dv9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new lmf(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new pc((byte) 1), new r51((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new hv7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized fw8 c(Context context) {
        fw8 fw8Var;
        synchronized (FirebaseMessaging.class) {
            fw8Var = l;
            if (fw8Var == null) {
                fw8Var = new fw8(context);
                l = fw8Var;
            }
        }
        return fw8Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(bl4 bl4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) bl4Var.b(FirebaseMessaging.class);
            u2f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        j30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = yj7.b(this.a);
        dm4 dm4Var = this.e;
        synchronized (dm4Var) {
            task = (Task) ((bt) dm4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                rn2 rn2Var = this.d;
                task = rn2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new hv7("Firebase-Messaging-Task")), new n35((Object) rn2Var, (byte) 0)).onSuccessTask(this.h, new bw2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) dm4Var.b, new ld8((Object) dm4Var, (Object) b, (byte) 20));
                ((bt) dm4Var.c).put(b, task);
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

    public final j30 d() {
        j30 c;
        fw8 c2 = c(this.b);
        bl4 bl4Var = this.a;
        bl4Var.a();
        String d = "[DEFAULT]".equals(bl4Var.b) ? "" : bl4Var.d();
        String b = yj7.b(this.a);
        synchronized (c2) {
            c = j30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        dv9 dv9Var = (dv9) this.c.c;
        byte b = 1;
        if (dv9Var.c.b() >= 241100000) {
            prf t = prf.t(dv9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new lmf(i, 5, bundle, (byte) 1)).continueWith(oq3.d, ihd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new pl4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        ds.j(context);
        if (!ds.k(context)) {
            return false;
        }
        if (this.a.b(yj.class) == null) {
            return k0f.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new ms0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(j30 j30Var) {
        String str;
        if (j30Var != null) {
            String str2 = (String) j30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= j30Var.a + 604800000 && a.equals((String) j30Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((jl4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
