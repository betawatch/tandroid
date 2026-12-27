// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class g8e {
    public static volatile qa3 e;
    public final wn2 a;
    public final wn2 b;
    public final di3 c;
    public final tc0 d;

    public g8e(wn2 wn2Var, wn2 wn2Var2, di3 di3Var, tc0 tc0Var, jqa jqaVar) {
        this.a = wn2Var;
        this.b = wn2Var2;
        this.c = di3Var;
        this.d = tc0Var;
        ((Executor) jqaVar.b).execute(new e6f(jqaVar, (byte) 3));
    }

    public static g8e a() {
        qa3 qa3Var = e;
        if (qa3Var != null) {
            return (g8e) qa3Var.f.get();
        }
        ujd.b("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (g8e.class) {
                if (e == null) {
                    pa3 pa3Var = new pa3();
                    context.getClass();
                    pa3Var.a = context;
                    e = pa3Var.a();
                }
            }
        }
    }

    public final e8e c(m81 m81Var) {
        byte[] bytes;
        Set unmodifiableSet = g09.B(m81Var) ? DesugarCollections.unmodifiableSet(m81.d) : Collections.singleton(new ka4("proto"));
        fa7 a = ld0.a();
        m81Var.getClass();
        a.b = "cct";
        String str = m81Var.a;
        String str2 = m81Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = cz6.o("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new e8e(unmodifiableSet, a.q(), this);
    }
}
