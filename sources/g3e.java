// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class g3e implements d6e {
    public static final Object d = new Object();
    public static final n96 e = new n96(w7e.class, (byte) 3);
    public static final boolean f;
    public static final jkf h;
    public volatile Object a;
    public volatile s2e b;
    public volatile a3e c;

    static {
        boolean z;
        jkf y2eVar;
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
                y2eVar = new z2e();
            } catch (Error | Exception e2) {
                try {
                    y2eVar = new x2e();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    y2eVar = new y2e();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                y2eVar = new x2e();
            } catch (NoClassDefFoundError unused2) {
                y2eVar = new y2e();
            }
        }
        th = null;
        th2 = null;
        h = y2eVar;
        if (th != null) {
            n96 n96Var = e;
            Logger c = n96Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            n96Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(a3e a3eVar) {
        a3eVar.a = null;
        while (true) {
            a3e a3eVar2 = this.c;
            if (a3eVar2 != a3e.c) {
                a3e a3eVar3 = null;
                while (a3eVar2 != null) {
                    a3e a3eVar4 = a3eVar2.b;
                    if (a3eVar2.a != null) {
                        a3eVar3 = a3eVar2;
                    } else if (a3eVar3 != null) {
                        a3eVar3.b = a3eVar4;
                        if (a3eVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, a3eVar2, a3eVar4)) {
                    }
                    a3eVar2 = a3eVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
