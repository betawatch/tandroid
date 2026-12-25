// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fpc {
    public static volatile xa3 e;
    public final do2 a;
    public final do2 b;
    public final li3 c;
    public final vc0 d;

    public fpc(do2 do2Var, do2 do2Var2, li3 li3Var, vc0 vc0Var, fld fldVar) {
        this.a = do2Var;
        this.b = do2Var2;
        this.c = li3Var;
        this.d = vc0Var;
        ((Executor) fldVar.b).execute(new hld(fldVar, (byte) 5));
    }

    public static fpc a() {
        xa3 xa3Var = e;
        if (xa3Var != null) {
            return (fpc) xa3Var.f.get();
        }
        qac.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (fpc.class) {
                if (e == null) {
                    zl0 zl0Var = new zl0();
                    context.getClass();
                    zl0Var.a = context;
                    e = zl0Var.a();
                }
            }
        }
    }

    public final dpc c(r81 r81Var) {
        byte[] bytes;
        Set unmodifiableSet = k09.B(r81Var) ? DesugarCollections.unmodifiableSet(r81.d) : Collections.singleton(new pa4("proto"));
        ma7 a = nd0.a();
        r81Var.getClass();
        a.b = "cct";
        String str = r81Var.a;
        String str2 = r81Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = jz6.o("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new dpc(unmodifiableSet, a.o(), this);
    }
}
