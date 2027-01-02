// default package

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class hxg implements e0h {
    public static final Object d = new Object();
    public static final s36 e = new s36(y1h.class, (byte) 3);
    public static final boolean f;
    public static final xji h;
    public volatile Object a;
    public volatile twg b;
    public volatile bxg c;

    static {
        boolean z;
        xji zwgVar;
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
                zwgVar = new axg();
            } catch (Error | Exception e2) {
                try {
                    zwgVar = new ywg();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    zwgVar = new zwg();
                }
                th = th3;
                th2 = e2;
            }
        } else {
            try {
                zwgVar = new ywg();
            } catch (NoClassDefFoundError unused2) {
                zwgVar = new zwg();
            }
        }
        th = null;
        th2 = null;
        h = zwgVar;
        if (th != null) {
            s36 s36Var = e;
            Logger c = s36Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            s36Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(bxg bxgVar) {
        bxgVar.a = null;
        while (true) {
            bxg bxgVar2 = this.c;
            if (bxgVar2 != bxg.c) {
                bxg bxgVar3 = null;
                while (bxgVar2 != null) {
                    bxg bxgVar4 = bxgVar2.b;
                    if (bxgVar2.a != null) {
                        bxgVar3 = bxgVar2;
                    } else if (bxgVar3 != null) {
                        bxgVar3.b = bxgVar4;
                        if (bxgVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, bxgVar2, bxgVar4)) {
                    }
                    bxgVar2 = bxgVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
