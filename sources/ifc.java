// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ifc {
    public static volatile p83 e;
    public final zl2 a;
    public final zl2 b;
    public final nf3 c;
    public final kb0 d;

    public ifc(zl2 zl2Var, zl2 zl2Var2, nf3 nf3Var, kb0 kb0Var, f9d f9dVar) {
        this.a = zl2Var;
        this.b = zl2Var2;
        this.c = nf3Var;
        this.d = kb0Var;
        ((Executor) f9dVar.a).execute(new q2d(f9dVar, (byte) 16));
    }

    public static ifc a() {
        p83 p83Var = e;
        if (p83Var != null) {
            return (ifc) p83Var.f.get();
        }
        irb.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (ifc.class) {
                if (e == null) {
                    gl0 gl0Var = new gl0();
                    context.getClass();
                    gl0Var.a = context;
                    e = gl0Var.b();
                }
            }
        }
    }

    public final ffc c(c71 c71Var) {
        byte[] bytes;
        Set unmodifiableSet = zs8.B(c71Var) ? DesugarCollections.unmodifiableSet(c71.d) : Collections.singleton(new l64("proto"));
        s37 a = cc0.a();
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
            bytes = go4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new ffc(unmodifiableSet, a.r(), this);
    }
}
