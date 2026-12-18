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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class aq4 {
    public static final Object k = new Object();
    public static final rt l = new rt(0);
    public final Context a;
    public final String b;
    public final pq4 c;
    public final nu2 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final ee6 g;
    public final vc9 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public aq4(Context context, String str, pq4 pq4Var) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        mif.f(str);
        this.b = str;
        this.c = pq4Var;
        hc0 hc0Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList p = new yk2((Object) context, (Object) new uu6(ComponentDiscoveryService.class), (byte) 17).p();
        Trace.endSection();
        Trace.beginSection("Runtime");
        jrc jrcVar = jrc.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(p);
        arrayList.add(new iu2(new FirebaseCommonRegistrar(), 1 == true ? 1 : 0));
        arrayList.add(new iu2(new ExecutorsRegistrar(), 1 == true ? 1 : 0));
        arrayList2.add(vt2.c(context, Context.class, new Class[0]));
        arrayList2.add(vt2.c(this, aq4.class, new Class[0]));
        arrayList2.add(vt2.c(pq4Var, pq4.class, new Class[0]));
        uq5 uq5Var = new uq5();
        if ((Build.VERSION.SDK_INT >= 24 ? gj0.k(context) : true) && FirebaseInitProvider.b.get()) {
            arrayList2.add(vt2.c(hc0Var, hc0.class, new Class[0]));
        }
        nu2 nu2Var = new nu2(jrcVar, arrayList, arrayList2, uq5Var);
        this.d = nu2Var;
        Trace.endSection();
        this.g = new ee6(new mu2(this, context, (byte) 2));
        this.h = nu2Var.e(yf3.class);
        xp4 xp4Var = new xp4(this);
        a();
        if (atomicBoolean.get()) {
            kf0.e.a.get();
        }
        copyOnWriteArrayList.add(xp4Var);
        Trace.endSection();
    }

    public static aq4 c() {
        aq4 aq4Var;
        synchronized (k) {
            aq4Var = (aq4) l.get("[DEFAULT]");
            if (aq4Var == null) {
                throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + hp.j() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
            }
            ((yf3) aq4Var.h.get()).c();
        }
        return aq4Var;
    }

    public static aq4 f(Context context) {
        synchronized (k) {
            if (l.containsKey("[DEFAULT]")) {
                return c();
            }
            pq4 a = pq4.a(context);
            if (a == null) {
                Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                return null;
            }
            return g(context, a);
        }
    }

    public static aq4 g(Context context, pq4 pq4Var) {
        aq4 aq4Var;
        AtomicReference atomicReference = yp4.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = yp4.a;
            if (atomicReference2.get() == null) {
                yp4 yp4Var = new yp4();
                while (true) {
                    if (atomicReference2.compareAndSet(null, yp4Var)) {
                        kf0.b(application);
                        kf0.e.a(yp4Var);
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
            rt rtVar = l;
            mif.j("FirebaseApp name [DEFAULT] already exists!", !rtVar.containsKey("[DEFAULT]"));
            mif.i(context, "Application context cannot be null.");
            aq4Var = new aq4(context, "[DEFAULT]", pq4Var);
            rtVar.put("[DEFAULT]", aq4Var);
        }
        aq4Var.e();
        return aq4Var;
    }

    public final void a() {
        mif.j("FirebaseApp was deleted", !this.f.get());
    }

    public final Object b(Class cls) {
        a();
        return this.d.b(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(oee.b(this.b.getBytes(Charset.defaultCharset())));
        sb.append("+");
        a();
        sb.append(oee.b(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        boolean k2 = i >= 24 ? gj0.k(context) : true;
        String str = this.b;
        if (k2) {
            StringBuilder sb = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            a();
            this.d.m("[DEFAULT]".equals(str));
            ((yf3) this.h.get()).c();
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        AtomicReference atomicReference = zp4.b;
        if (atomicReference.get() == null) {
            zp4 zp4Var = new zp4(context);
            while (!atomicReference.compareAndSet(null, zp4Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(zp4Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof aq4)) {
            return false;
        }
        aq4 aq4Var = (aq4) obj;
        aq4Var.a();
        return this.b.equals(aq4Var.b);
    }

    public final boolean h() {
        boolean z;
        a();
        ra3 ra3Var = (ra3) this.g.get();
        synchronized (ra3Var) {
            z = ra3Var.a;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        lu4 lu4Var = new lu4(this);
        lu4Var.f(this.b, "name");
        lu4Var.f(this.c, "options");
        return lu4Var.toString();
    }
}
