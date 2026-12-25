// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class jbe implements hee {
    public static final Object d = new Object();
    public static final lf6 e = new lf6(age.class, (byte) 3);
    public static final boolean f;
    public static final ysf h;
    public volatile Object a;
    public volatile vae b;
    public volatile dbe c;

    static {
        boolean z;
        ysf bbeVar;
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
                bbeVar = new cbe();
            } catch (Error | Exception e2) {
                try {
                    bbeVar = new abe();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    bbeVar = new bbe();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                bbeVar = new abe();
            } catch (NoClassDefFoundError unused2) {
                bbeVar = new bbe();
            }
        }
        th = null;
        th2 = null;
        h = bbeVar;
        if (th != null) {
            lf6 lf6Var = e;
            Logger c = lf6Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            lf6Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(dbe dbeVar) {
        dbeVar.a = null;
        while (true) {
            dbe dbeVar2 = this.c;
            if (dbeVar2 != dbe.c) {
                dbe dbeVar3 = null;
                while (dbeVar2 != null) {
                    dbe dbeVar4 = dbeVar2.b;
                    if (dbeVar2.a != null) {
                        dbeVar3 = dbeVar2;
                    } else if (dbeVar3 != null) {
                        dbeVar3.b = dbeVar4;
                        if (dbeVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, dbeVar2, dbeVar4)) {
                    }
                    dbeVar2 = dbeVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
