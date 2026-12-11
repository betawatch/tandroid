// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class qxd implements n0e {
    public static final Object d = new Object();
    public static final a86 e = new a86(i2e.class, (byte) 3);
    public static final boolean f;
    public static final vef h;
    public volatile Object a;
    public volatile cxd b;
    public volatile kxd c;

    static {
        boolean z;
        vef ixdVar;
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
                ixdVar = new jxd();
            } catch (Error | Exception e2) {
                try {
                    ixdVar = new hxd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    ixdVar = new ixd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                ixdVar = new hxd();
            } catch (NoClassDefFoundError unused2) {
                ixdVar = new ixd();
            }
        }
        th = null;
        th2 = null;
        h = ixdVar;
        if (th != null) {
            a86 a86Var = e;
            Logger c = a86Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            a86Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(kxd kxdVar) {
        kxdVar.a = null;
        while (true) {
            kxd kxdVar2 = this.c;
            if (kxdVar2 != kxd.c) {
                kxd kxdVar3 = null;
                while (kxdVar2 != null) {
                    kxd kxdVar4 = kxdVar2.b;
                    if (kxdVar2.a != null) {
                        kxdVar3 = kxdVar2;
                    } else if (kxdVar3 != null) {
                        kxdVar3.b = kxdVar4;
                        if (kxdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, kxdVar2, kxdVar4)) {
                    }
                    kxdVar2 = kxdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
