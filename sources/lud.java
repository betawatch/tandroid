// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class lud implements ixd {
    public static final Object d = new Object();
    public static final l56 e = new l56(czd.class, (byte) 3);
    public static final boolean f;
    public static final lbf h;
    public volatile Object a;
    public volatile xtd b;
    public volatile fud c;

    static {
        boolean z;
        lbf dudVar;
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
                dudVar = new eud();
            } catch (Error | Exception e2) {
                try {
                    dudVar = new cud();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    dudVar = new dud();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                dudVar = new cud();
            } catch (NoClassDefFoundError unused2) {
                dudVar = new dud();
            }
        }
        th = null;
        th2 = null;
        h = dudVar;
        if (th != null) {
            l56 l56Var = e;
            Logger c = l56Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            l56Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(fud fudVar) {
        fudVar.a = null;
        while (true) {
            fud fudVar2 = this.c;
            if (fudVar2 != fud.c) {
                fud fudVar3 = null;
                while (fudVar2 != null) {
                    fud fudVar4 = fudVar2.b;
                    if (fudVar2.a != null) {
                        fudVar3 = fudVar2;
                    } else if (fudVar3 != null) {
                        fudVar3.b = fudVar4;
                        if (fudVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, fudVar2, fudVar4)) {
                    }
                    fudVar2 = fudVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
