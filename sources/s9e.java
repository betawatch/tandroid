// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s9e {
    public static volatile ra3 e;
    public final xn2 a;
    public final xn2 b;
    public final ei3 c;
    public final tc0 d;

    public s9e(xn2 xn2Var, xn2 xn2Var2, ei3 ei3Var, tc0 tc0Var, ira iraVar) {
        this.a = xn2Var;
        this.b = xn2Var2;
        this.c = ei3Var;
        this.d = tc0Var;
        ((Executor) iraVar.b).execute(new t7f(iraVar, (byte) 3));
    }

    public static s9e a() {
        ra3 ra3Var = e;
        if (ra3Var != null) {
            return (s9e) ra3Var.f.get();
        }
        dld.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (s9e.class) {
                if (e == null) {
                    qa3 qa3Var = new qa3();
                    context.getClass();
                    qa3Var.a = context;
                    e = qa3Var.a();
                }
            }
        }
    }

    public final q9e c(n81 n81Var) {
        byte[] bytes;
        Set unmodifiableSet = g19.B(n81Var) ? DesugarCollections.unmodifiableSet(n81.d) : Collections.singleton(new la4("proto"));
        ta7 a = ld0.a();
        n81Var.getClass();
        a.b = "cct";
        String str = n81Var.a;
        String str2 = n81Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = qz6.o("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new q9e(unmodifiableSet, a.q(), this);
    }
}
