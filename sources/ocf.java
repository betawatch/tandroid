// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ocf {
    public static volatile g63 e;
    public final wj2 a;
    public final wj2 b;
    public final td3 c;
    public final yb0 d;

    public ocf(wj2 wj2Var, wj2 wj2Var2, td3 td3Var, yb0 yb0Var, sca scaVar) {
        this.a = wj2Var;
        this.b = wj2Var2;
        this.c = td3Var;
        this.d = yb0Var;
        ((Executor) scaVar.b).execute(new b5g(scaVar, (byte) 11));
    }

    public static ocf a() {
        g63 g63Var = e;
        if (g63Var != null) {
            return (ocf) g63Var.f.get();
        }
        une.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (ocf.class) {
                if (e == null) {
                    f63 f63Var = new f63();
                    context.getClass();
                    f63Var.a = context;
                    e = f63Var.b();
                }
            }
        }
    }

    public final mcf c(y61 y61Var) {
        byte[] bytes;
        Set unmodifiableSet = qp8.B(y61Var) ? DesugarCollections.unmodifiableSet(y61.d) : Collections.singleton(new y44("proto"));
        f17 a = qc0.a();
        y61Var.getClass();
        a.b = "cct";
        String str = y61Var.a;
        String str2 = y61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = zo6.p("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new mcf(unmodifiableSet, a.n(), this);
    }
}
