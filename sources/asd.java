// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class asd implements yud {
    public static final Object d = new Object();
    public static final g46 e = new g46(twd.class, (byte) 3);
    public static final boolean f;
    public static final y8f h;
    public volatile Object a;
    public volatile mrd b;
    public volatile urd c;

    static {
        boolean z;
        y8f srdVar;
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
                srdVar = new trd();
            } catch (Error | Exception e2) {
                try {
                    srdVar = new rrd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    srdVar = new srd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                srdVar = new rrd();
            } catch (NoClassDefFoundError unused2) {
                srdVar = new srd();
            }
        }
        th = null;
        th2 = null;
        h = srdVar;
        if (th != null) {
            g46 g46Var = e;
            Logger c = g46Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            g46Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(urd urdVar) {
        urdVar.a = null;
        while (true) {
            urd urdVar2 = this.c;
            if (urdVar2 != urd.c) {
                urd urdVar3 = null;
                while (urdVar2 != null) {
                    urd urdVar4 = urdVar2.b;
                    if (urdVar2.a != null) {
                        urdVar3 = urdVar2;
                    } else if (urdVar3 != null) {
                        urdVar3.b = urdVar4;
                        if (urdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, urdVar2, urdVar4)) {
                    }
                    urdVar2 = urdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
