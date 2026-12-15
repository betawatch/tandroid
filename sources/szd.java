// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class szd implements q2e {
    public static final Object d = new Object();
    public static final y86 e = new y86(k4e.class, (byte) 3);
    public static final boolean f;
    public static final ygf h;
    public volatile Object a;
    public volatile ezd b;
    public volatile mzd c;

    static {
        boolean z;
        ygf kzdVar;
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
                kzdVar = new lzd();
            } catch (Error | Exception e2) {
                try {
                    kzdVar = new jzd();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    kzdVar = new kzd();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                kzdVar = new jzd();
            } catch (NoClassDefFoundError unused2) {
                kzdVar = new kzd();
            }
        }
        th = null;
        th2 = null;
        h = kzdVar;
        if (th != null) {
            y86 y86Var = e;
            Logger c = y86Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            y86Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(mzd mzdVar) {
        mzdVar.a = null;
        while (true) {
            mzd mzdVar2 = this.c;
            if (mzdVar2 != mzd.c) {
                mzd mzdVar3 = null;
                while (mzdVar2 != null) {
                    mzd mzdVar4 = mzdVar2.b;
                    if (mzdVar2.a != null) {
                        mzdVar3 = mzdVar2;
                    } else if (mzdVar3 != null) {
                        mzdVar3.b = mzdVar4;
                        if (mzdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, mzdVar2, mzdVar4)) {
                    }
                    mzdVar2 = mzdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
