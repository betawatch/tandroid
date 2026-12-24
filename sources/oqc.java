// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class oqc {
    public static volatile za3 e;
    public final fo2 a;
    public final fo2 b;
    public final ni3 c;
    public final vc0 d;

    public oqc(fo2 fo2Var, fo2 fo2Var2, ni3 ni3Var, vc0 vc0Var, omd omdVar) {
        this.a = fo2Var;
        this.b = fo2Var2;
        this.c = ni3Var;
        this.d = vc0Var;
        ((Executor) omdVar.b).execute(new rod(omdVar, (byte) 2));
    }

    public static oqc a() {
        za3 za3Var = e;
        if (za3Var != null) {
            return (oqc) za3Var.f.get();
        }
        w5c.h("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (oqc.class) {
                if (e == null) {
                    zl0 zl0Var = new zl0();
                    context.getClass();
                    zl0Var.a = context;
                    e = zl0Var.a();
                }
            }
        }
    }

    public final mqc c(t81 t81Var) {
        byte[] bytes;
        Set unmodifiableSet = j19.B(t81Var) ? DesugarCollections.unmodifiableSet(t81.d) : Collections.singleton(new ra4("proto"));
        bb7 a = nd0.a();
        t81Var.getClass();
        a.b = "cct";
        String str = t81Var.a;
        String str2 = t81Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = yz6.n("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new mqc(unmodifiableSet, a.o(), this);
    }
}
