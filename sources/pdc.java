// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pdc {
    public static volatile b83 e;
    public final nl2 a;
    public final nl2 b;
    public final ze3 c;
    public final jb0 d;

    public pdc(nl2 nl2Var, nl2 nl2Var2, ze3 ze3Var, jb0 jb0Var, k7d k7dVar) {
        this.a = nl2Var;
        this.b = nl2Var2;
        this.c = ze3Var;
        this.d = jb0Var;
        ((Executor) k7dVar.a).execute(new j2d(k7dVar, (byte) 13));
    }

    public static pdc a() {
        b83 b83Var = e;
        if (b83Var != null) {
            return (pdc) b83Var.f.get();
        }
        xpb.d("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (pdc.class) {
                if (e == null) {
                    a55 a55Var = new a55();
                    context.getClass();
                    a55Var.a = context;
                    e = a55Var.B();
                }
            }
        }
    }

    public final mdc c(z61 z61Var) {
        byte[] bytes;
        Set unmodifiableSet = zr8.A(z61Var) ? DesugarCollections.unmodifiableSet(z61.d) : Collections.singleton(new x54("proto"));
        x27 a = bc0.a();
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
            bytes = ah4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new mdc(unmodifiableSet, a.u(), this);
    }
}
