// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class fbc {
    public static volatile t73 e;
    public final el2 a;
    public final el2 b;
    public final qe3 c;
    public final ya0 d;

    public fbc(el2 el2Var, el2 el2Var2, qe3 qe3Var, ya0 ya0Var, gea geaVar) {
        this.a = el2Var;
        this.b = el2Var2;
        this.c = qe3Var;
        this.d = ya0Var;
        ((Executor) geaVar.a).execute(new z6d(geaVar, (byte) 3));
    }

    public static fbc a() {
        t73 t73Var = e;
        if (t73Var != null) {
            return (fbc) t73Var.f.get();
        }
        jnb.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (fbc.class) {
                if (e == null) {
                    tk0 tk0Var = new tk0();
                    context.getClass();
                    tk0Var.a = context;
                    e = tk0Var.a();
                }
            }
        }
    }

    public final dbc c(o61 o61Var) {
        byte[] bytes;
        Set unmodifiableSet = np8.A(o61Var) ? DesugarCollections.unmodifiableSet(o61.d) : Collections.singleton(new q54("proto"));
        n17 a = qb0.a();
        o61Var.getClass();
        a.b = "cct";
        String str = o61Var.a;
        String str2 = o61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ig4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new dbc(unmodifiableSet, a.v(), this);
    }
}
