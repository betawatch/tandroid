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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static e59 l;
    public static m39 m = new ms2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final ml4 a;
    public final Context b;
    public final rp c;
    public final rn2 d;
    public final nm4 e;
    public final bl4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final kk7 i;
    public final vl4 j;
    public boolean k;

    public FirebaseMessaging(ml4 ml4Var, m39 m39Var, m39 m39Var2, vl4 vl4Var, m39 m39Var3, plb plbVar) {
        ml4Var.a();
        Context context = ml4Var.a;
        kk7 kk7Var = new kk7();
        final byte b = 0;
        kk7Var.a = (byte) 0;
        kk7Var.d = context;
        ml4Var.a();
        lw9 lw9Var = new lw9(ml4Var.a);
        rp rpVar = new rp();
        rpVar.a = ml4Var;
        rpVar.b = kk7Var;
        rpVar.c = lw9Var;
        rpVar.d = m39Var;
        rpVar.e = m39Var2;
        rpVar.f = vl4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new sw7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new sw7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new sw7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = m39Var3;
        this.a = ml4Var;
        bl4 bl4Var = new bl4();
        bl4Var.d = this;
        bl4Var.b = plbVar;
        this.f = bl4Var;
        ml4Var.a();
        Context context2 = ml4Var.a;
        this.b = context2;
        za4 za4Var = new za4();
        this.i = kk7Var;
        this.c = rpVar;
        this.j = vl4Var;
        rn2 rn2Var = new rn2(context2, ml4Var, vl4Var, rpVar, kk7Var);
        this.d = rn2Var;
        this.e = new nm4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        ml4Var.a();
        Context context3 = ml4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(za4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (rn2Var.q()) {
            yl4 yl4Var = new yl4(this);
            ul4 ul4Var = (ul4) vl4Var;
            synchronized (ul4Var) {
                ul4Var.j.add(yl4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: zl4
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
                        es.j(context4);
                        rp rpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = i5f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                lw9 lw9Var2 = (lw9) rpVar2.c;
                                if (lw9Var2.c.b() >= 241100000) {
                                    Bundle l2 = zt2.l("proxy_retention", g);
                                    etf t = etf.t(lw9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new aof(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new qc((byte) 1), new s51((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new sw7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new b8c(context2, scheduledThreadPoolExecutor2, kk7Var, ml4Var, this, vl4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new am4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: zl4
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
                        es.j(context4);
                        rp rpVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = i5f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                lw9 lw9Var2 = (lw9) rpVar2.c;
                                if (lw9Var2.c.b() >= 241100000) {
                                    Bundle l2 = zt2.l("proxy_retention", g);
                                    etf t = etf.t(lw9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new aof(i, 4, l2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new qc((byte) 1), new s51((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new sw7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized e59 c(Context context) {
        e59 e59Var;
        synchronized (FirebaseMessaging.class) {
            e59Var = l;
            if (e59Var == null) {
                e59Var = new e59(context);
                l = e59Var;
            }
        }
        return e59Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(ml4 ml4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) ml4Var.b(FirebaseMessaging.class);
            n4f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        k30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = kk7.b(this.a);
        nm4 nm4Var = this.e;
        synchronized (nm4Var) {
            task = (Task) ((ct) nm4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                rn2 rn2Var = this.d;
                task = rn2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new sw7("Firebase-Messaging-Task")), new x35((Object) rn2Var, (byte) 0)).onSuccessTask(this.h, new bw2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) nm4Var.b, new ue8((Object) nm4Var, (Object) b, (byte) 20));
                ((ct) nm4Var.c).put(b, task);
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

    public final k30 d() {
        k30 c;
        e59 c2 = c(this.b);
        ml4 ml4Var = this.a;
        ml4Var.a();
        String d = "[DEFAULT]".equals(ml4Var.b) ? "" : ml4Var.d();
        String b = kk7.b(this.a);
        synchronized (c2) {
            c = k30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        lw9 lw9Var = (lw9) this.c.c;
        byte b = 1;
        if (lw9Var.c.b() >= 241100000) {
            etf t = etf.t(lw9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new aof(i, 5, bundle, (byte) 1)).continueWith(pq3.d, xid.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new am4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        es.j(context);
        if (!es.k(context)) {
            return false;
        }
        if (this.a.b(zj.class) == null) {
            return b2f.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new ns0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(k30 k30Var) {
        String str;
        if (k30Var != null) {
            String str2 = (String) k30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= k30Var.a + 604800000 && a.equals((String) k30Var.c)) {
                if (!this.d.q()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((ul4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
