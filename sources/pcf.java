// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pcf {
    public static volatile b53 e;
    public final aj2 a;
    public final aj2 b;
    public final pc3 c;
    public final xb0 d;

    public pcf(aj2 aj2Var, aj2 aj2Var2, pc3 pc3Var, xb0 xb0Var, m7g m7gVar) {
        this.a = aj2Var;
        this.b = aj2Var2;
        this.c = pc3Var;
        this.d = xb0Var;
        ((Executor) m7gVar.b).execute(new e5g(m7gVar, (byte) 10));
    }

    public static pcf a() {
        b53 b53Var = e;
        if (b53Var != null) {
            return (pcf) b53Var.f.get();
        }
        fce.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (pcf.class) {
                if (e == null) {
                    jl0 jl0Var = new jl0();
                    context.getClass();
                    jl0Var.a = context;
                    e = jl0Var.c();
                }
            }
        }
    }

    public final ncf c(s61 s61Var) {
        byte[] bytes;
        Set unmodifiableSet = qm8.B(s61Var) ? DesugarCollections.unmodifiableSet(s61.d) : Collections.singleton(new g34("proto"));
        yy6 a = pc0.a();
        s61Var.getClass();
        a.b = "cct";
        String str = s61Var.a;
        String str2 = s61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = tm6.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new ncf(unmodifiableSet, a.q(), this);
    }
}
