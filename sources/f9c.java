// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f9c {
    public static volatile g63 e;
    public final yj2 a;
    public final yj2 b;
    public final dd3 c;
    public final ba0 d;

    public f9c(yj2 yj2Var, yj2 yj2Var2, dd3 dd3Var, ba0 ba0Var, nca ncaVar) {
        this.a = yj2Var;
        this.b = yj2Var2;
        this.c = dd3Var;
        this.d = ba0Var;
        ((Executor) ncaVar.a).execute(new s7d(ncaVar, (byte) 1));
    }

    public static f9c a() {
        g63 g63Var = e;
        if (g63Var != null) {
            return (f9c) g63Var.f.get();
        }
        llb.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (f9c.class) {
                if (e == null) {
                    f63 f63Var = new f63();
                    context.getClass();
                    f63Var.a = context;
                    e = f63Var.b();
                }
            }
        }
    }

    public final d9c c(r51 r51Var) {
        byte[] bytes;
        Set unmodifiableSet = tn8.A(r51Var) ? DesugarCollections.unmodifiableSet(r51.d) : Collections.singleton(new z34("proto"));
        wz6 a = ta0.a();
        r51Var.getClass();
        a.b = "cct";
        String str = r51Var.a;
        String str2 = r51Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = se4.r("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new d9c(unmodifiableSet, a.u(), this);
    }
}
