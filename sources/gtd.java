// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class gtd implements ewd {
    public static final Object d = new Object();
    public static final o46 e = new o46(zxd.class, (byte) 3);
    public static final boolean f;
    public static final gaf h;
    public volatile Object a;
    public volatile ssd b;
    public volatile atd c;

    static {
        boolean z;
        gaf ysdVar;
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
                ysdVar = new zsd();
            } catch (Error | Exception e2) {
                try {
                    ysdVar = new xsd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    ysdVar = new ysd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                ysdVar = new xsd();
            } catch (NoClassDefFoundError unused2) {
                ysdVar = new ysd();
            }
        }
        th = null;
        th2 = null;
        h = ysdVar;
        if (th != null) {
            o46 o46Var = e;
            Logger c = o46Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            o46Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(atd atdVar) {
        atdVar.a = null;
        while (true) {
            atd atdVar2 = this.c;
            if (atdVar2 != atd.c) {
                atd atdVar3 = null;
                while (atdVar2 != null) {
                    atd atdVar4 = atdVar2.b;
                    if (atdVar2.a != null) {
                        atdVar3 = atdVar2;
                    } else if (atdVar3 != null) {
                        atdVar3.b = atdVar4;
                        if (atdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, atdVar2, atdVar4)) {
                    }
                    atdVar2 = atdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
