// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class izd implements g2e {
    public static final Object d = new Object();
    public static final w86 e = new w86(a4e.class, (byte) 3);
    public static final boolean f;
    public static final ogf h;
    public volatile Object a;
    public volatile uyd b;
    public volatile czd c;

    static {
        boolean z;
        ogf azdVar;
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
                azdVar = new bzd();
            } catch (Error | Exception e2) {
                try {
                    azdVar = new zyd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    azdVar = new azd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                azdVar = new zyd();
            } catch (NoClassDefFoundError unused2) {
                azdVar = new azd();
            }
        }
        th = null;
        th2 = null;
        h = azdVar;
        if (th != null) {
            w86 w86Var = e;
            Logger c = w86Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            w86Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(czd czdVar) {
        czdVar.a = null;
        while (true) {
            czd czdVar2 = this.c;
            if (czdVar2 != czd.c) {
                czd czdVar3 = null;
                while (czdVar2 != null) {
                    czd czdVar4 = czdVar2.b;
                    if (czdVar2.a != null) {
                        czdVar3 = czdVar2;
                    } else if (czdVar3 != null) {
                        czdVar3.b = czdVar4;
                        if (czdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, czdVar2, czdVar4)) {
                    }
                    czdVar2 = czdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
