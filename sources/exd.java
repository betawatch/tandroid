// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class exd implements b0e {
    public static final Object d = new Object();
    public static final v66 e = new v66(w1e.class, (byte) 3);
    public static final boolean f;
    public static final jef h;
    public volatile Object a;
    public volatile qwd b;
    public volatile ywd c;

    static {
        boolean z;
        jef wwdVar;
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
                wwdVar = new xwd();
            } catch (Error | Exception e2) {
                try {
                    wwdVar = new vwd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    wwdVar = new wwd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                wwdVar = new vwd();
            } catch (NoClassDefFoundError unused2) {
                wwdVar = new wwd();
            }
        }
        th = null;
        th2 = null;
        h = wwdVar;
        if (th != null) {
            v66 v66Var = e;
            Logger c = v66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            v66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(ywd ywdVar) {
        ywdVar.a = null;
        while (true) {
            ywd ywdVar2 = this.c;
            if (ywdVar2 != ywd.c) {
                ywd ywdVar3 = null;
                while (ywdVar2 != null) {
                    ywd ywdVar4 = ywdVar2.b;
                    if (ywdVar2.a != null) {
                        ywdVar3 = ywdVar2;
                    } else if (ywdVar3 != null) {
                        ywdVar3.b = ywdVar4;
                        if (ywdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, ywdVar2, ywdVar4)) {
                    }
                    ywdVar2 = ywdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
