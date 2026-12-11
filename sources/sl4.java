// default package

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sl4 {
    public static final Object k = new Object();
    public static final ot l = new ot(0);
    public final Context a;
    public final String b;
    public final hm4 c;
    public final ws2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final z76 g;
    public final v49 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public sl4(Context context, String str, hm4 hm4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        f5f.f(str);
        this.b = str;
        this.c = hm4Var;
        vb0 vb0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        byte b = 15;
        ArrayList x = new w27(context, new ou9((Object) ComponentDiscoveryService.class, (byte) 25), false, b).x();
        Trace.endSection();
        Trace.beginSection("Runtime");
        qgc qgcVar = qgc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(x);
        arrayList.add(new rs2(new FirebaseCommonRegistrar(), 1 == true ? 1 : 0));
        arrayList.add(new rs2(new ExecutorsRegistrar(), 1 == true ? 1 : 0));
        arrayList2.add(es2.c(context, Context.class, new Class[0]));
        arrayList2.add(es2.c(this, sl4.class, new Class[0]));
        arrayList2.add(es2.c(hm4Var, hm4.class, new Class[0]));
        cjf cjfVar = new cjf(b);
        if ((Build.VERSION.SDK_INT >= 24 ? ui0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(es2.c(vb0Var, vb0.class, new Class[0]));
        }
        ws2 ws2Var = new ws2(qgcVar, arrayList, arrayList2, cjfVar);
        this.d = ws2Var;
        Trace.endSection();
        this.g = new z76(new vs2(this, context, (byte) 2));
        this.h = ws2Var.c(pd3.class);
        pl4 pl4Var = new pl4(this);
        a();
        if (atomicBoolean.get()) {
            ye0.e.a.get();
        }
        copyOnWriteArrayList.add(pl4Var);
        Trace.endSection();
    }

    public static sl4 c() {
        sl4 sl4Var;
        synchronized (k) {
            sl4Var = (sl4) l.get("[DEFAULT]");
            if (sl4Var == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + fp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((pd3) sl4Var.h.get()).c();
        }
        return sl4Var;
    }

    public static sl4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            hm4 a = hm4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static sl4 g(Context context, hm4 hm4Var) {
        sl4 sl4Var;
        AtomicReference atomicReference = ql4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = ql4.a;
            if (atomicReference2.get() == null) {
                ql4 ql4Var = new ql4();
                while (true) {
                    if (atomicReference2.compareAndSet(null, ql4Var)) {
                        ye0.b(application);
                        ye0.e.a(ql4Var);
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            ot otVar = l;
            f5f.j("FirebaseApp name [DEFAULT] already exists!", !otVar.containsKey("[DEFAULT]"));
            f5f.i(context, "Application context cannot be null.");
            sl4Var = new sl4(context, "[DEFAULT]", hm4Var);
            otVar.put("[DEFAULT]", sl4Var);
        }
        sl4Var.e();
        return sl4Var;
    }

    public final void a() {
        f5f.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(q1e.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(q1e.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        boolean k2 = i >= 24 ? ui0.k(context) : true;
        String str = this.b;
        if (k2) {
            StringBuilder sb = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            a();
            this.d.m("[DEFAULT]".equals(str));
            ((pd3) this.h.get()).c();
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        AtomicReference atomicReference = rl4.b;
        if (atomicReference.get() == null) {
            rl4 rl4Var = new rl4(context);
            while (!atomicReference.compareAndSet(null, rl4Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(rl4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sl4)) {
            return false;
        }
        sl4 sl4Var = (sl4) obj;
        sl4Var.a();
        return this.b.equals(sl4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        x83 x83Var = (x83) this.g.get();
        synchronized (x83Var) {
            z = x83Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        it4 it4Var = new it4(this);
        it4Var.d(this.b, "name");
        it4Var.d(this.c, "options");
        return it4Var.toString();
    }
}
