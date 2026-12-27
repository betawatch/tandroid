// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kuf implements hxf {
    public static final Object d = new Object();
    public static final ef6 e = new ef6(azf.class, (byte) 3);
    public static final boolean f;
    public static final cch h;
    public volatile Object a;
    public volatile wtf b;
    public volatile euf c;

    static {
        boolean z;
        cch cufVar;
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
                cufVar = new duf();
            } catch (Error | Exception e2) {
                try {
                    cufVar = new buf();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    cufVar = new cuf();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                cufVar = new buf();
            } catch (NoClassDefFoundError unused2) {
                cufVar = new cuf();
            }
        }
        th = null;
        th2 = null;
        h = cufVar;
        if (th != null) {
            ef6 ef6Var = e;
            Logger c = ef6Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            ef6Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(euf eufVar) {
        eufVar.a = null;
        while (true) {
            euf eufVar2 = this.c;
            if (eufVar2 != euf.c) {
                euf eufVar3 = null;
                while (eufVar2 != null) {
                    euf eufVar4 = eufVar2.b;
                    if (eufVar2.a != null) {
                        eufVar3 = eufVar2;
                    } else if (eufVar3 != null) {
                        eufVar3.b = eufVar4;
                        if (eufVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, eufVar2, eufVar4)) {
                    }
                    eufVar2 = eufVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
