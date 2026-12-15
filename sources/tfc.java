// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tfc {
    public static volatile p83 e;
    public final zl2 a;
    public final zl2 b;
    public final nf3 c;
    public final kb0 d;

    public tfc(zl2 zl2Var, zl2 zl2Var2, nf3 nf3Var, kb0 kb0Var, s9d s9dVar) {
        this.a = zl2Var;
        this.b = zl2Var2;
        this.c = nf3Var;
        this.d = kb0Var;
        ((Executor) s9dVar.a).execute(new i2d(s9dVar, (byte) 17));
    }

    public static tfc a() {
        p83 p83Var = e;
        if (p83Var != null) {
            return (tfc) p83Var.f.get();
        }
        vrb.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (tfc.class) {
                if (e == null) {
                    gl0 gl0Var = new gl0();
                    context.getClass();
                    gl0Var.a = context;
                    e = gl0Var.b();
                }
            }
        }
    }

    public final qfc c(c71 c71Var) {
        byte[] bytes;
        Set unmodifiableSet = ft8.B(c71Var) ? DesugarCollections.unmodifiableSet(c71.d) : Collections.singleton(new o64("proto"));
        y37 a = cc0.a();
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
        return new qfc(unmodifiableSet, a.r(), this);
    }
}
