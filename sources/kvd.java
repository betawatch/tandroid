// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class kvd implements iyd {
    public static final Object d = new Object();
    public static final g66 e = new g66(c0e.class, (byte) 3);
    public static final boolean f;
    public static final lcf h;
    public volatile Object a;
    public volatile wud b;
    public volatile evd c;

    static {
        boolean z;
        lcf cvdVar;
        Throwable th;
        Throwable th2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property == null || property.contains("Android")) {
            try {
                cvdVar = new dvd();
            } catch (Error | Exception e2) {
                try {
                    cvdVar = new bvd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    cvdVar = new cvd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                cvdVar = new bvd();
            } catch (NoClassDefFoundError unused2) {
                cvdVar = new cvd();
            }
        }
        th = null;
        th2 = null;
        h = cvdVar;
        if (th != null) {
            g66 g66Var = e;
            Logger c = g66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            g66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(evd evdVar) {
        evdVar.a = null;
        while (true) {
            evd evdVar2 = this.c;
            if (evdVar2 != evd.c) {
                evd evdVar3 = null;
                while (evdVar2 != null) {
                    evd evdVar4 = evdVar2.b;
                    if (evdVar2.a != null) {
                        evdVar3 = evdVar2;
                    } else if (evdVar3 != null) {
                        evdVar3.b = evdVar4;
                        if (evdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, evdVar2, evdVar4)) {
                    }
                    evdVar2 = evdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
