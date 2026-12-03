// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class jvd implements hyd {
    public static final Object d = new Object();
    public static final h66 e = new h66(b0e.class, (byte) 3);
    public static final boolean f;
    public static final kcf h;
    public volatile Object a;
    public volatile vud b;
    public volatile dvd c;

    static {
        boolean z;
        kcf bvdVar;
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
                bvdVar = new cvd();
            } catch (Error | Exception e2) {
                try {
                    bvdVar = new avd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    bvdVar = new bvd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                bvdVar = new avd();
            } catch (NoClassDefFoundError unused2) {
                bvdVar = new bvd();
            }
        }
        th = null;
        th2 = null;
        h = bvdVar;
        if (th != null) {
            h66 h66Var = e;
            Logger c = h66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            h66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(dvd dvdVar) {
        dvdVar.a = null;
        while (true) {
            dvd dvdVar2 = this.c;
            if (dvdVar2 != dvd.c) {
                dvd dvdVar3 = null;
                while (dvdVar2 != null) {
                    dvd dvdVar4 = dvdVar2.b;
                    if (dvdVar2.a != null) {
                        dvdVar3 = dvdVar2;
                    } else if (dvdVar3 != null) {
                        dvdVar3.b = dvdVar4;
                        if (dvdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, dvdVar2, dvdVar4)) {
                    }
                    dvdVar2 = dvdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
