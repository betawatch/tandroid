// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class adc {
    public static volatile y73 e;
    public final jl2 a;
    public final jl2 b;
    public final we3 c;
    public final eb0 d;

    public adc(jl2 jl2Var, jl2 jl2Var2, we3 we3Var, eb0 eb0Var, zfa zfaVar) {
        this.a = jl2Var;
        this.b = jl2Var2;
        this.c = we3Var;
        this.d = eb0Var;
        ((Executor) zfaVar.a).execute(new p5d(zfaVar, (byte) 9));
    }

    public static adc a() {
        y73 y73Var = e;
        if (y73Var != null) {
            return (adc) y73Var.f.get();
        }
        fpb.c("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (adc.class) {
                if (e == null) {
                    x73 x73Var = new x73();
                    context.getClass();
                    x73Var.a = context;
                    e = x73Var.a();
                }
            }
        }
    }

    public final ycc c(u61 u61Var) {
        byte[] bytes;
        Set unmodifiableSet = er8.A(u61Var) ? DesugarCollections.unmodifiableSet(u61.d) : Collections.singleton(new v54("proto"));
        f27 a = wb0.a();
        u61Var.getClass();
        a.b = "cct";
        String str = u61Var.a;
        String str2 = u61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = xg4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new ycc(unmodifiableSet, a.m(), this);
    }
}
