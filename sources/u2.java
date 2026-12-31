// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class u2 implements ib6 {
    public static final Object d = new Object();
    public static final x56 e = new x56(o2.class, (byte) 0);
    public static final boolean f;
    public static final bzg h;
    public volatile Object a;
    public volatile l2 b;
    public volatile t2 c;

    static {
        bzg q2Var;
        Throwable th;
        bzg bzgVar;
        boolean z = false;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable e2 = null;
        if (property == null || property.contains("Android")) {
            try {
                bzgVar = new s2();
            } catch (Error | Exception e3) {
                try {
                    q2Var = new p2();
                } catch (Error | Exception e4) {
                    e2 = e4;
                    q2Var = new q2();
                }
                bzg bzgVar2 = q2Var;
                th = e3;
                bzgVar = bzgVar2;
            }
        } else {
            try {
                bzgVar = new p2();
            } catch (NoClassDefFoundError unused2) {
                bzgVar = new q2();
            }
        }
        th = null;
        h = bzgVar;
        if (e2 != null) {
            x56 x56Var = e;
            Logger a = x56Var.a();
            Level level = Level.SEVERE;
            a.log(level, "UnsafeAtomicHelper is broken!", th);
            x56Var.a().log(level, "AtomicReferenceFieldUpdaterAtomicHelper is broken!", e2);
        }
    }

    public final void a(t2 t2Var) {
        t2Var.a = null;
        while (true) {
            t2 t2Var2 = this.c;
            if (t2Var2 != t2.c) {
                t2 t2Var3 = null;
                while (t2Var2 != null) {
                    t2 t2Var4 = t2Var2.b;
                    if (t2Var2.a != null) {
                        t2Var3 = t2Var2;
                    } else if (t2Var3 != null) {
                        t2Var3.b = t2Var4;
                        if (t2Var3.a == null) {
                            break;
                        }
                    } else if (h.c(this, t2Var2, t2Var4)) {
                    }
                    t2Var2 = t2Var4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
