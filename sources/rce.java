// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class rce implements qfe {
    public static final Object d = new Object();
    public static final of6 e = new of6(jhe.class, (byte) 3);
    public static final boolean f;
    public static final fuf h;
    public volatile Object a;
    public volatile dce b;
    public volatile lce c;

    static {
        boolean z;
        fuf jceVar;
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
                jceVar = new kce();
            } catch (Error | Exception e2) {
                try {
                    jceVar = new ice();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    jceVar = new jce();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                jceVar = new ice();
            } catch (NoClassDefFoundError unused2) {
                jceVar = new jce();
            }
        }
        th = null;
        th2 = null;
        h = jceVar;
        if (th != null) {
            of6 of6Var = e;
            Logger c = of6Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            of6Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(lce lceVar) {
        lceVar.a = null;
        while (true) {
            lce lceVar2 = this.c;
            if (lceVar2 != lce.c) {
                lce lceVar3 = null;
                while (lceVar2 != null) {
                    lce lceVar4 = lceVar2.b;
                    if (lceVar2.a != null) {
                        lceVar3 = lceVar2;
                    } else if (lceVar3 != null) {
                        lceVar3.b = lceVar4;
                        if (lceVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, lceVar2, lceVar4)) {
                    }
                    lceVar2 = lceVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
