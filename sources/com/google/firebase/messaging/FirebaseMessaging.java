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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static zl8 l;
    public static ke9 m = new gv2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final yq4 a;
    public final Context b;
    public final dr c;
    public final jq2 d;
    public final ti4 e;
    public final mq4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final lt7 i;
    public final hr4 j;
    public boolean k;

    public FirebaseMessaging(yq4 yq4Var, ke9 ke9Var, ke9 ke9Var2, hr4 hr4Var, ke9 ke9Var3, hyb hybVar) {
        yq4Var.a();
        Context context = yq4Var.a;
        lt7 lt7Var = new lt7();
        final byte b = 0;
        lt7Var.a = (byte) 0;
        lt7Var.d = context;
        yq4Var.a();
        p7a p7aVar = new p7a(yq4Var.a);
        dr drVar = new dr();
        drVar.a = yq4Var;
        drVar.b = lt7Var;
        drVar.c = p7aVar;
        drVar.d = ke9Var;
        drVar.e = ke9Var2;
        drVar.f = hr4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new f68("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new f68("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new f68("Firebase-Messaging-File-Io"));
        this.k = false;
        m = ke9Var3;
        this.a = yq4Var;
        mq4 mq4Var = new mq4();
        mq4Var.d = this;
        mq4Var.b = hybVar;
        this.f = mq4Var;
        yq4Var.a();
        Context context2 = yq4Var.a;
        this.b = context2;
        hg4 hg4Var = new hg4();
        this.i = lt7Var;
        this.c = drVar;
        this.j = hr4Var;
        jq2 jq2Var = new jq2(context2, yq4Var, hr4Var, drVar, lt7Var);
        this.d = jq2Var;
        this.e = new ti4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        yq4Var.a();
        Context context3 = yq4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(hg4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (jq2Var.n()) {
            kr4 kr4Var = new kr4(this);
            gr4 gr4Var = (gr4) hr4Var;
            synchronized (gr4Var) {
                gr4Var.j.add(kr4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: lr4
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
                        if (firebaseMessaging.f.y() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        te.n(context4);
                        dr drVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = x4h.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                p7a p7aVar2 = (p7a) drVar2.c;
                                if (p7aVar2.c.b() >= 241100000) {
                                    Bundle m2 = sw2.m("proxy_retention", g);
                                    bsh t = bsh.t(p7aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new wmh(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new n71((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new f68("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new p4e(context2, scheduledThreadPoolExecutor2, lt7Var, yq4Var, this, hr4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new mr4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: lr4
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
                        if (firebaseMessaging.f.y() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        te.n(context4);
                        dr drVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = x4h.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                p7a p7aVar2 = (p7a) drVar2.c;
                                if (p7aVar2.c.b() >= 241100000) {
                                    Bundle m2 = sw2.m("proxy_retention", g);
                                    bsh t = bsh.t(p7aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new wmh(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new oc((byte) 1), new n71((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new f68("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized zl8 c(Context context) {
        zl8 zl8Var;
        synchronized (FirebaseMessaging.class) {
            zl8Var = l;
            if (zl8Var == null) {
                zl8Var = new zl8(context);
                l = zl8Var;
            }
        }
        return zl8Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(yq4 yq4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) yq4Var.b(FirebaseMessaging.class);
            g4h.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        c50 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = lt7.b(this.a);
        ti4 ti4Var = this.e;
        synchronized (ti4Var) {
            task = (Task) ((pu) ti4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                jq2 jq2Var = this.d;
                task = jq2Var.E().continueWithTask(Executors.newSingleThreadExecutor(new f68("Firebase-Messaging-Task")), new t55((Object) jq2Var, (byte) 4)).onSuccessTask(this.h, new wy2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) ti4Var.b, new il8((Object) ti4Var, (Object) b, (byte) 24));
                ((pu) ti4Var.c).put(b, task);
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

    public final c50 d() {
        c50 f;
        zl8 c = c(this.b);
        yq4 yq4Var = this.a;
        yq4Var.a();
        String d = "[DEFAULT]".equals(yq4Var.b) ? "" : yq4Var.d();
        String b = lt7.b(this.a);
        synchronized (c) {
            f = c50.f(((SharedPreferences) c.b).getString(d + "|T|" + b + "|*", null));
        }
        return f;
    }

    public final void e() {
        Task forException;
        int i;
        p7a p7aVar = (p7a) this.c.c;
        byte b = 1;
        if (p7aVar.c.b() >= 241100000) {
            bsh t = bsh.t(p7aVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new wmh(i, 5, bundle, (byte) 1)).continueWith(dv3.d, zqe.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new mr4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        te.n(context);
        if (!te.p(context)) {
            return false;
        }
        if (this.a.b(kl.class) == null) {
            return m1h.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new gu0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(c50 c50Var) {
        String str;
        if (c50Var != null) {
            String str2 = (String) c50Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= c50Var.a + 604800000 && a.equals((String) c50Var.c)) {
                if (!this.d.n()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((gr4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
