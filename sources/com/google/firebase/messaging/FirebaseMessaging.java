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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static qp4 l;
    public static x79 m = new et2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final dm4 a;
    public final Context b;
    public final eq c;
    public final ko2 d;
    public final fn4 e;
    public final sl4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final on7 i;
    public final lm4 j;
    public boolean k;

    public FirebaseMessaging(dm4 dm4Var, x79 x79Var, x79 x79Var2, lm4 lm4Var, x79 x79Var3, tqb tqbVar) {
        dm4Var.a();
        Context context = dm4Var.a;
        on7 on7Var = new on7();
        final byte b = 0;
        on7Var.a = (byte) 0;
        on7Var.d = context;
        dm4Var.a();
        p0a p0aVar = new p0a(dm4Var.a);
        eq eqVar = new eq();
        eqVar.a = dm4Var;
        eqVar.b = on7Var;
        eqVar.c = p0aVar;
        eqVar.d = x79Var;
        eqVar.e = x79Var2;
        eqVar.f = lm4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new xz7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new xz7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new xz7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = x79Var3;
        this.a = dm4Var;
        sl4 sl4Var = new sl4();
        sl4Var.d = this;
        sl4Var.b = tqbVar;
        this.f = sl4Var;
        dm4Var.a();
        Context context2 = dm4Var.a;
        this.b = context2;
        ub4 ub4Var = new ub4();
        this.i = on7Var;
        this.c = eqVar;
        this.j = lm4Var;
        ko2 ko2Var = new ko2(context2, dm4Var, lm4Var, eqVar, on7Var);
        this.d = ko2Var;
        this.e = new fn4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        dm4Var.a();
        Context context3 = dm4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(ub4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (ko2Var.r()) {
            pm4 pm4Var = new pm4(this);
            km4 km4Var = (km4) lm4Var;
            synchronized (km4Var) {
                km4Var.j.add(pm4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: qm4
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
                        td.j(context4);
                        eq eqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = nbf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                p0a p0aVar2 = (p0a) eqVar2.c;
                                if (p0aVar2.c.b() >= 241100000) {
                                    Bundle j = xu2.j("proxy_retention", g);
                                    kzf t = kzf.t(p0aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new guf(i, 4, j, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new z51((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new xz7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new ndc(context2, scheduledThreadPoolExecutor2, on7Var, dm4Var, this, lm4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new rm4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: qm4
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
                        td.j(context4);
                        eq eqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = nbf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                p0a p0aVar2 = (p0a) eqVar2.c;
                                if (p0aVar2.c.b() >= 241100000) {
                                    Bundle j = xu2.j("proxy_retention", g);
                                    kzf t = kzf.t(p0aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new guf(i, 4, j, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new z51((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new xz7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized qp4 c(Context context) {
        qp4 qp4Var;
        synchronized (FirebaseMessaging.class) {
            qp4Var = l;
            if (qp4Var == null) {
                qp4Var = new qp4(context);
                l = qp4Var;
            }
        }
        return qp4Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(dm4 dm4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) dm4Var.b(FirebaseMessaging.class);
            saf.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        t30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = on7.b(this.a);
        fn4 fn4Var = this.e;
        synchronized (fn4Var) {
            task = (Task) ((pt) fn4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                ko2 ko2Var = this.d;
                task = ko2Var.D().continueWithTask(Executors.newSingleThreadExecutor(new xz7("Firebase-Messaging-Task")), new c45((Object) ko2Var, (byte) 1)).onSuccessTask(this.h, new tw2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) fn4Var.b, new if8((Object) fn4Var, (Object) b, (byte) 22));
                ((pt) fn4Var.c).put(b, task);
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

    public final t30 d() {
        t30 c;
        qp4 c2 = c(this.b);
        dm4 dm4Var = this.a;
        dm4Var.a();
        String d = "[DEFAULT]".equals(dm4Var.b) ? "" : dm4Var.d();
        String b = on7.b(this.a);
        synchronized (c2) {
            c = t30.c(c2.a.getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        p0a p0aVar = (p0a) this.c.c;
        byte b = 1;
        if (p0aVar.c.b() >= 241100000) {
            kzf t = kzf.t(p0aVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new guf(i, 5, bundle, (byte) 1)).continueWith(qr3.d, dpd.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new rm4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        td.j(context);
        if (!td.k(context)) {
            return false;
        }
        if (this.a.b(lk.class) == null) {
            return g8f.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new ts0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(t30 t30Var) {
        String str;
        if (t30Var != null) {
            String str2 = (String) t30Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= t30Var.a + 604800000 && a.equals((String) t30Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((km4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
