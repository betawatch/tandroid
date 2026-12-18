// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ioc {
    public static volatile v93 e;
    public final cn2 a;
    public final cn2 b;
    public final jh3 c;
    public final vb0 d;

    public ioc(cn2 cn2Var, cn2 cn2Var2, jh3 jh3Var, vb0 vb0Var, zjd zjdVar) {
        this.a = cn2Var;
        this.b = cn2Var2;
        this.c = jh3Var;
        this.d = vb0Var;
        ((Executor) zjdVar.b).execute(new m6d(zjdVar, (byte) 29));
    }

    public static ioc a() {
        v93 v93Var = e;
        if (v93Var != null) {
            return (ioc) v93Var.f.get();
        }
        wzb.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (ioc.class) {
                if (e == null) {
                    zk0 zk0Var = new zk0();
                    context.getClass();
                    zk0Var.a = context;
                    e = zk0Var.a();
                }
            }
        }
    }

    public final goc c(t71 t71Var) {
        byte[] bytes;
        Set unmodifiableSet = wz8.B(t71Var) ? DesugarCollections.unmodifiableSet(t71.d) : Collections.singleton(new k94("proto"));
        p97 a = nc0.a();
        t71Var.getClass();
        a.b = "cct";
        String str = t71Var.a;
        String str2 = t71Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ny6.n("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new goc(unmodifiableSet, a.n(), this);
    }
}
