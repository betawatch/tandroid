// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class i8c {
    public static volatile c73 e;
    public final wk2 a;
    public final wk2 b;
    public final zd3 c;
    public final bb0 d;

    public i8c(wk2 wk2Var, wk2 wk2Var2, zd3 zd3Var, bb0 bb0Var, nba nbaVar) {
        this.a = wk2Var;
        this.b = wk2Var2;
        this.c = zd3Var;
        this.d = bb0Var;
        ((Executor) nbaVar.a).execute(new n6d(nbaVar, (byte) 0));
    }

    public static i8c a() {
        c73 c73Var = e;
        if (c73Var != null) {
            return (i8c) c73Var.f.get();
        }
        okb.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (i8c.class) {
                if (e == null) {
                    b73 b73Var = new b73();
                    context.getClass();
                    b73Var.a = context;
                    e = b73Var.b();
                }
            }
        }
    }

    public final g8c c(q61 q61Var) {
        byte[] bytes;
        Set unmodifiableSet = um8.A(q61Var) ? DesugarCollections.unmodifiableSet(q61.d) : Collections.singleton(new s44("proto"));
        oz6 a = tb0.a();
        q61Var.getClass();
        a.b = "cct";
        String str = q61Var.a;
        String str2 = q61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = te4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new g8c(unmodifiableSet, a.u(), this);
    }
}
