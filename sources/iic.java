// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class iic {
    public static volatile k83 e;
    public final zl2 a;
    public final zl2 b;
    public final jf3 c;
    public final kb0 d;

    public iic(zl2 zl2Var, zl2 zl2Var2, jf3 jf3Var, kb0 kb0Var, xcd xcdVar) {
        this.a = zl2Var;
        this.b = zl2Var2;
        this.c = jf3Var;
        this.d = kb0Var;
        ((Executor) xcdVar.a).execute(new j6d(xcdVar, (byte) 17));
    }

    public static iic a() {
        k83 k83Var = e;
        if (k83Var != null) {
            return (iic) k83Var.f.get();
        }
        cub.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (iic.class) {
                if (e == null) {
                    nk0 nk0Var = new nk0();
                    context.getClass();
                    nk0Var.a = context;
                    e = nk0Var.a();
                }
            }
        }
    }

    public final gic c(z61 z61Var) {
        byte[] bytes;
        Set unmodifiableSet = vu8.B(z61Var) ? DesugarCollections.unmodifiableSet(z61.d) : Collections.singleton(new m64("proto"));
        b57 a = cc0.a();
        z61Var.getClass();
        a.b = "cct";
        String str = z61Var.a;
        String str2 = z61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ho4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new gic(unmodifiableSet, a.l(), this);
    }
}
