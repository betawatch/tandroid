// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rfc {
    public static volatile p83 e;
    public final zl2 a;
    public final zl2 b;
    public final nf3 c;
    public final kb0 d;

    public rfc(zl2 zl2Var, zl2 zl2Var2, nf3 nf3Var, kb0 kb0Var, q9d q9dVar) {
        this.a = zl2Var;
        this.b = zl2Var2;
        this.c = nf3Var;
        this.d = kb0Var;
        ((Executor) q9dVar.a).execute(new b3d(q9dVar, (byte) 16));
    }

    public static rfc a() {
        p83 p83Var = e;
        if (p83Var != null) {
            return (rfc) p83Var.f.get();
        }
        trb.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (rfc.class) {
                if (e == null) {
                    gl0 gl0Var = new gl0();
                    context.getClass();
                    gl0Var.a = context;
                    e = gl0Var.b();
                }
            }
        }
    }

    public final ofc c(c71 c71Var) {
        byte[] bytes;
        Set unmodifiableSet = dt8.B(c71Var) ? DesugarCollections.unmodifiableSet(c71.d) : Collections.singleton(new o64("proto"));
        w37 a = cc0.a();
        c71Var.getClass();
        a.b = "cct";
        String str = c71Var.a;
        String str2 = c71Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = jo4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new ofc(unmodifiableSet, a.r(), this);
    }
}
