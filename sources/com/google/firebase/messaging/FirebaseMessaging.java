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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static f98 l;
    public static n59 m = new rs2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final dn4 a;
    public final Context b;
    public final qq c;
    public final un2 d;
    public final ck9 e;
    public final sm4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final im7 i;
    public final mn4 j;
    public boolean k;

    public FirebaseMessaging(dn4 dn4Var, n59 n59Var, n59 n59Var2, mn4 mn4Var, n59 n59Var3, lmb lmbVar) {
        dn4Var.a();
        Context context = dn4Var.a;
        im7 im7Var = new im7();
        final byte b = 0;
        im7Var.a = (byte) 0;
        im7Var.d = context;
        dn4Var.a();
        gy9 gy9Var = new gy9(dn4Var.a);
        qq qqVar = new qq();
        qqVar.a = dn4Var;
        qqVar.b = im7Var;
        qqVar.c = gy9Var;
        qqVar.d = n59Var;
        qqVar.e = n59Var2;
        qqVar.f = mn4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new zy7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zy7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zy7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = n59Var3;
        this.a = dn4Var;
        this.f = new sm4(this, lmbVar);
        dn4Var.a();
        Context context2 = dn4Var.a;
        this.b = context2;
        rc4 rc4Var = new rc4();
        this.i = im7Var;
        this.c = qqVar;
        this.j = mn4Var;
        un2 un2Var = new un2(context2, dn4Var, mn4Var, qqVar, im7Var);
        this.d = un2Var;
        this.e = new ck9(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        dn4Var.a();
        Context context3 = dn4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(rc4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (un2Var.t()) {
            pn4 pn4Var = new pn4(this);
            ln4 ln4Var = (ln4) mn4Var;
            synchronized (ln4Var) {
                ln4Var.j.add(pn4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: qn4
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
                        if (firebaseMessaging.f.A() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        pe.n(context4);
                        qq qqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = pvh.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                gy9 gy9Var2 = (gy9) qqVar2.c;
                                if (gy9Var2.c.b() >= 241100000) {
                                    Bundle m2 = du2.m("proxy_retention", g);
                                    iii t = iii.t(gy9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new edi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new lc((byte) 1), new j61(context4, g, (byte) 12));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new zy7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new pve(context2, scheduledThreadPoolExecutor2, im7Var, dn4Var, this, mn4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new rn4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: qn4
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
                        if (firebaseMessaging.f.A() && firebaseMessaging.j(firebaseMessaging.d())) {
                            firebaseMessaging.h();
                            return;
                        }
                        return;
                    default:
                        Context context4 = firebaseMessaging.b;
                        pe.n(context4);
                        qq qqVar2 = firebaseMessaging.c;
                        boolean g = firebaseMessaging.g();
                        if (Build.VERSION.SDK_INT >= 29) {
                            SharedPreferences a = pvh.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                gy9 gy9Var2 = (gy9) qqVar2.c;
                                if (gy9Var2.c.b() >= 241100000) {
                                    Bundle m2 = du2.m("proxy_retention", g);
                                    iii t = iii.t(gy9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new edi(i, 4, m2, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new lc((byte) 1), new j61(context4, g, (byte) 12));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new zy7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized f98 c(Context context) {
        f98 f98Var;
        synchronized (FirebaseMessaging.class) {
            f98Var = l;
            if (f98Var == null) {
                f98Var = new f98(context);
                l = f98Var;
            }
        }
        return f98Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(dn4 dn4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) dn4Var.b(FirebaseMessaging.class);
            dvh.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        n40 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = im7.b(this.a);
        ck9 ck9Var = this.e;
        synchronized (ck9Var) {
            task = (Task) ((bu) ck9Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                un2 un2Var = this.d;
                task = un2Var.I().continueWithTask(Executors.newSingleThreadExecutor(new zy7("Firebase-Messaging-Task")), new s15((Object) un2Var, (byte) 4)).onSuccessTask(this.h, new ew2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) ck9Var.b, new ed8((Object) ck9Var, (Object) b, (byte) 24));
                ((bu) ck9Var.c).put(b, task);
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

    public final n40 d() {
        n40 f;
        f98 c = c(this.b);
        dn4 dn4Var = this.a;
        dn4Var.a();
        String d = "[DEFAULT]".equals(dn4Var.b) ? "" : dn4Var.d();
        String b = im7.b(this.a);
        synchronized (c) {
            f = n40.f(((SharedPreferences) c.b).getString(d + "|T|" + b + "|*", null));
        }
        return f;
    }

    public final void e() {
        Task forException;
        int i;
        gy9 gy9Var = (gy9) this.c.c;
        byte b = 1;
        if (gy9Var.c.b() >= 241100000) {
            iii t = iii.t(gy9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new edi(i, 5, bundle, (byte) 1)).continueWith(cs3.d, mhf.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new rn4(this, b));
    }

    public final synchronized void f(boolean z) {
        this.k = z;
    }

    public final boolean g() {
        Context context = this.b;
        pe.n(context);
        if (!pe.p(context)) {
            return false;
        }
        if (this.a.b(xk.class) == null) {
            return fsh.a() && m != null;
        }
        return true;
    }

    public final synchronized void h() {
        if (!this.k) {
            i(0L);
        }
    }

    public final synchronized void i(long j) {
        b(new it0(this, Math.min(Math.max(30L, j << 1), 28800L)), j);
        this.k = true;
    }

    public final boolean j(n40 n40Var) {
        String str;
        if (n40Var != null) {
            String str2 = (String) n40Var.b;
            String a = this.i.a();
            if (System.currentTimeMillis() <= n40Var.a + 604800000 && a.equals((String) n40Var.c)) {
                if (!this.d.t()) {
                    return str2.length() <= 22;
                }
                try {
                    str = (String) Tasks.await(((ln4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
