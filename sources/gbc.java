// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class gbc {
    public static volatile u73 e;
    public final fl2 a;
    public final fl2 b;
    public final re3 c;
    public final za0 d;

    public gbc(fl2 fl2Var, fl2 fl2Var2, re3 re3Var, za0 za0Var, hea heaVar) {
        this.a = fl2Var;
        this.b = fl2Var2;
        this.c = re3Var;
        this.d = za0Var;
        ((Executor) heaVar.a).execute(new y6d(heaVar, (byte) 4));
    }

    public static gbc a() {
        u73 u73Var = e;
        if (u73Var != null) {
            return (gbc) u73Var.f.get();
        }
        knb.g("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (gbc.class) {
                if (e == null) {
                    uk0 uk0Var = new uk0();
                    context.getClass();
                    uk0Var.a = context;
                    e = uk0Var.a();
                }
            }
        }
    }

    public final ebc c(p61 p61Var) {
        byte[] bytes;
        Set unmodifiableSet = op8.A(p61Var) ? DesugarCollections.unmodifiableSet(p61.d) : Collections.singleton(new r54("proto"));
        p17 a = rb0.a();
        p61Var.getClass();
        a.b = "cct";
        String str = p61Var.a;
        String str2 = p61Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = en4.q("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        a.c = bytes;
        return new ebc(unmodifiableSet, a.v(), this);
    }
}
