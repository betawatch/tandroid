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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static kt4 l;
    public static vc9 m = new lu2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final aq4 a;
    public final Context b;
    public final fq c;
    public final pp2 d;
    public final lu4 e;
    public final pp4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final ds7 i;
    public final jq4 j;
    public boolean k;

    public FirebaseMessaging(aq4 aq4Var, vc9 vc9Var, vc9 vc9Var2, jq4 jq4Var, vc9 vc9Var3, mwb mwbVar) {
        aq4Var.a();
        Context context = aq4Var.a;
        ds7 ds7Var = new ds7();
        final byte b = 0;
        ds7Var.a = (byte) 0;
        ds7Var.d = context;
        aq4Var.a();
        i6a i6aVar = new i6a(aq4Var.a);
        fq fqVar = new fq();
        fqVar.a = aq4Var;
        fqVar.b = ds7Var;
        fqVar.c = i6aVar;
        fqVar.d = vc9Var;
        fqVar.e = vc9Var2;
        fqVar.f = jq4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new v48("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new v48("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new v48("Firebase-Messaging-File-Io"));
        this.k = false;
        m = vc9Var3;
        this.a = aq4Var;
        pp4 pp4Var = new pp4();
        pp4Var.d = this;
        pp4Var.b = mwbVar;
        this.f = pp4Var;
        aq4Var.a();
        Context context2 = aq4Var.a;
        this.b = context2;
        kf4 kf4Var = new kf4();
        this.i = ds7Var;
        this.c = fqVar;
        this.j = jq4Var;
        pp2 pp2Var = new pp2(context2, aq4Var, jq4Var, fqVar, ds7Var);
        this.d = pp2Var;
        this.e = new lu4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        aq4Var.a();
        Context context3 = aq4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(kf4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (pp2Var.r()) {
            mq4 mq4Var = new mq4(this);
            iq4 iq4Var = (iq4) jq4Var;
            synchronized (iq4Var) {
                iq4Var.j.add(mq4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: nq4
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
                        if (firebaseMessaging.f.x() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        ud.n(context4);
                        fq fqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = djf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                i6a i6aVar2 = (i6a) fqVar2.c;
                                if (i6aVar2.c.b() >= 241100000) {
                                    Bundle m2 = xv2.m("proxy_retention", g);
                                    i6g t = i6g.t(i6aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new e1g(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new t61((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new v48("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new hjc(context2, scheduledThreadPoolExecutor2, ds7Var, aq4Var, this, jq4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new oq4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: nq4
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
                        if (firebaseMessaging.f.x() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        ud.n(context4);
                        fq fqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = djf.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                i6a i6aVar2 = (i6a) fqVar2.c;
                                if (i6aVar2.c.b() >= 241100000) {
                                    Bundle m2 = xv2.m("proxy_retention", g);
                                    i6g t = i6g.t(i6aVar2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new e1g(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new t61((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new v48("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized kt4 c(Context context) {
        kt4 kt4Var;
        synchronized (FirebaseMessaging.class) {
            kt4Var = l;
            if (kt4Var == null) {
                kt4Var = new kt4(context);
                l = kt4Var;
            }
        }
        return kt4Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(aq4 aq4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) aq4Var.b(FirebaseMessaging.class);
            mif.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        d40 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = ds7.b(this.a);
        lu4 lu4Var = this.e;
        synchronized (lu4Var) {
            task = (Task) ((rt) lu4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                pp2 pp2Var = this.d;
                task = pp2Var.F().continueWithTask(Executors.newSingleThreadExecutor(new v48("Firebase-Messaging-Task")), new qa5((Object) pp2Var, (byte) 0)).onSuccessTask(this.h, new by2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) lu4Var.b, new kk8((Object) lu4Var, (Object) b, (byte) 22));
                ((rt) lu4Var.c).put(b, task);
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

    public final d40 d() {
        d40 c;
        kt4 c2 = c(this.b);
        aq4 aq4Var = this.a;
        aq4Var.a();
        String d = "[DEFAULT]".equals(aq4Var.b) ? "" : aq4Var.d();
        String b = ds7.b(this.a);
        synchronized (c2) {
            c = d40.c(c2.a.getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        i6a i6aVar = (i6a) this.c.c;
        byte b = 1;
        if (i6aVar.c.b() >= 241100000) {
            i6g t = i6g.t(i6aVar.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new e1g(i, 5, bundle, (byte) 1)).continueWith(cu3.d, j5d.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new oq4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        ud.n(context);
        if (!ud.p(context)) {
            return false;
        }
        if (this.a.b(mk.class) == null) {
            return sff.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new lt0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(d40 d40Var) {
        String str;
        if (d40Var != null) {
            String str2 = (String) d40Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= d40Var.a + 604800000 && a.equals((String) d40Var.c)) {
                if (!this.d.r()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((iq4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
