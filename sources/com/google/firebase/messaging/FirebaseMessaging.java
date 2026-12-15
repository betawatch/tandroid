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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class FirebaseMessaging {
    public static zz8 l;
    public static a69 m = new gt2((byte) 5);
    public static ScheduledThreadPoolExecutor n;
    public final im4 a;
    public final Context b;
    public final eq c;
    public final mo2 d;
    public final xt4 e;
    public final vl4 f;
    public final ScheduledThreadPoolExecutor g;
    public final ThreadPoolExecutor h;
    public final jm7 i;
    public final rm4 j;
    public boolean k;

    public FirebaseMessaging(im4 im4Var, a69 a69Var, a69 a69Var2, rm4 rm4Var, a69 a69Var3, hob hobVar) {
        im4Var.a();
        Context context = im4Var.a;
        jm7 jm7Var = new jm7();
        final byte b = 0;
        jm7Var.a = (byte) 0;
        jm7Var.d = context;
        im4Var.a();
        sy9 sy9Var = new sy9(im4Var.a);
        eq eqVar = new eq();
        eqVar.a = im4Var;
        eqVar.b = jm7Var;
        eqVar.c = sy9Var;
        eqVar.d = a69Var;
        eqVar.e = a69Var2;
        eqVar.f = rm4Var;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ry7("Firebase-Messaging-Task"));
        final byte b2 = 1;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ry7("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ry7("Firebase-Messaging-File-Io"));
        this.k = false;
        m = a69Var3;
        this.a = im4Var;
        vl4 vl4Var = new vl4();
        vl4Var.d = this;
        vl4Var.b = hobVar;
        this.f = vl4Var;
        im4Var.a();
        Context context2 = im4Var.a;
        this.b = context2;
        wb4 wb4Var = new wb4();
        this.i = jm7Var;
        this.c = eqVar;
        this.j = rm4Var;
        mo2 mo2Var = new mo2(context2, im4Var, rm4Var, eqVar, jm7Var);
        this.d = mo2Var;
        this.e = new xt4(newSingleThreadExecutor);
        this.g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        im4Var.a();
        Context context3 = im4Var.a;
        if (context3 instanceof Application) {
            ((Application) context3).registerActivityLifecycleCallbacks(wb4Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + context3 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (mo2Var.r()) {
            um4 um4Var = new um4(this);
            qm4 qm4Var = (qm4) rm4Var;
            synchronized (qm4Var) {
                qm4Var.j.add(um4Var);
            }
        }
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: vm4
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
                            SharedPreferences a = c8f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                sy9 sy9Var2 = (sy9) eqVar2.c;
                                if (sy9Var2.c.b() >= 241100000) {
                                    Bundle j = zu2.j("proxy_retention", g);
                                    yvf t = yvf.t(sy9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new uqf(i, 4, j, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new c61((byte) 12, context4, g));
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
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new ry7("Firebase-Messaging-Topics-Io"));
        Tasks.call(scheduledThreadPoolExecutor2, new uac(context2, scheduledThreadPoolExecutor2, jm7Var, im4Var, this, rm4Var, (byte) 0)).addOnSuccessListener(scheduledThreadPoolExecutor, new wm4(this, b));
        scheduledThreadPoolExecutor.execute(new Runnable(this) { // from class: vm4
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
                            SharedPreferences a = c8f.a(context4);
                            if (!a.contains("proxy_retention") || a.getBoolean("proxy_retention", false) != g) {
                                sy9 sy9Var2 = (sy9) eqVar2.c;
                                if (sy9Var2.c.b() >= 241100000) {
                                    Bundle j = zu2.j("proxy_retention", g);
                                    yvf t = yvf.t(sy9Var2.b);
                                    synchronized (t) {
                                        i = t.a;
                                        t.a = i + 1;
                                    }
                                    forException = t.u(new uqf(i, 4, j, (byte) 0));
                                } else {
                                    forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                                }
                                forException.addOnSuccessListener(new tc((byte) 1), new c61((byte) 12, context4, g));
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
                scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ry7("TAG"));
                n = scheduledThreadPoolExecutor;
            }
            scheduledThreadPoolExecutor.schedule(runnable, j, TimeUnit.SECONDS);
        }
    }

    public static synchronized zz8 c(Context context) {
        zz8 zz8Var;
        synchronized (FirebaseMessaging.class) {
            zz8Var = l;
            if (zz8Var == null) {
                zz8Var = new zz8(context);
                l = zz8Var;
            }
        }
        return zz8Var;
    }

    @Deprecated
    public static synchronized FirebaseMessaging getInstance(im4 im4Var) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) im4Var.b(FirebaseMessaging.class);
            j7f.i(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    public final String a() {
        Task task;
        t30 d = d();
        if (!j(d)) {
            return (String) d.b;
        }
        String b = jm7.b(this.a);
        xt4 xt4Var = this.e;
        synchronized (xt4Var) {
            task = (Task) ((pt) xt4Var.c).get(b);
            if (task == null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + b);
                }
                mo2 mo2Var = this.d;
                task = mo2Var.F().continueWithTask(Executors.newSingleThreadExecutor(new ry7("Firebase-Messaging-Task")), new z55((Object) mo2Var, (byte) 0)).onSuccessTask(this.h, new ww2((Object) this, (Object) b, (Object) d, (byte) 12)).continueWithTask((ExecutorService) xt4Var.b, new pe8((Object) xt4Var, (Object) b, (byte) 21));
                ((pt) xt4Var.c).put(b, task);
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
        zz8 c2 = c(this.b);
        im4 im4Var = this.a;
        im4Var.a();
        String d = "[DEFAULT]".equals(im4Var.b) ? "" : im4Var.d();
        String b = jm7.b(this.a);
        synchronized (c2) {
            c = t30.c(((SharedPreferences) c2.b).getString(d + "|T|" + b + "|*", null));
        }
        return c;
    }

    public final void e() {
        Task forException;
        int i;
        sy9 sy9Var = (sy9) this.c.c;
        byte b = 1;
        if (sy9Var.c.b() >= 241100000) {
            yvf t = yvf.t(sy9Var.b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (t) {
                i = t.a;
                t.a = i + 1;
            }
            forException = t.u(new uqf(i, 5, bundle, (byte) 1)).continueWith(mr3.d, rld.a);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.g, new wm4(this, b));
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
            return b5f.a() && m != null;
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
                    str = (String) Tasks.await(((qm4) this.j).e());
                } catch (InterruptedException | ExecutionException unused) {
                    str = null;
                }
                return !str2.equalsIgnoreCase(str);
            }
        }
        return true;
    }
}
