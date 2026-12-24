// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d86 {
    public static final /* synthetic */ ha6[] d;
    public final String a;
    public final ThreadLocal b;
    public final y09 c;

    static {
        zd9 zd9Var = new zd9(wc1.NO_RECEIVER, d86.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        iq9.a.getClass();
        d = new ha6[]{zd9Var};
    }

    public d86(Context context, String str) {
        y09 y09Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        eg9 eg9Var = new eg9(new c15(this) { // from class: a86
            public final /* synthetic */ d86 b;

            {
                this.b = this;
            }

            @Override // c15
            public final Object invoke(Object obj) {
                byte b2 = b;
                d86 d86Var = this.b;
                switch (b2) {
                    case 0:
                        x23 x23Var = (x23) obj;
                        x23Var.getClass();
                        Log.w(iq9.a(d86.class).b(), "CorruptionException in " + d86Var.a + " DataStore running in process " + Process.myPid(), x23Var);
                        return new qx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = d86Var.a;
                        LinkedHashSet linkedHashSet = k2b.a;
                        linkedHashSet.getClass();
                        return kq2.a(new i2b(context2, str2, l2b.a, new bd3(linkedHashSet, null, (byte) 3), new j2b(3, null)));
                }
            }
        }, (byte) 4);
        final byte b2 = 1;
        c15 c15Var = new c15(this) { // from class: a86
            public final /* synthetic */ d86 b;

            {
                this.b = this;
            }

            @Override // c15
            public final Object invoke(Object obj) {
                byte b22 = b2;
                d86 d86Var = this.b;
                switch (b22) {
                    case 0:
                        x23 x23Var = (x23) obj;
                        x23Var.getClass();
                        Log.w(iq9.a(d86.class).b(), "CorruptionException in " + d86Var.a + " DataStore running in process " + Process.myPid(), x23Var);
                        return new qx7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = d86Var.a;
                        LinkedHashSet linkedHashSet = k2b.a;
                        linkedHashSet.getClass();
                        return kq2.a(new i2b(context2, str2, l2b.a, new bd3(linkedHashSet, null, (byte) 3), new j2b(3, null)));
                }
            }
        };
        mi3 mi3Var = xv3.a;
        kh3 kh3Var = kh3.c;
        uzb uzbVar = new uzb();
        kh3Var.getClass();
        v13 a = v3f.a(t2f.c(kh3Var, uzbVar));
        of6 of6Var = new of6(str, eg9Var, c15Var, a);
        d[0].getClass();
        y09 y09Var2 = (y09) of6Var.c;
        if (y09Var2 == null) {
            synchronized (of6Var.b) {
                if (((y09) of6Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) c15Var.invoke(applicationContext);
                    z09 z09Var = new z09((byte) 0, applicationContext, of6Var);
                    of6Var.c = new y09(new y09(new td3(new vl4(o7g.d, tl4.c, new ul4(z09Var, (byte) 2)), kq2.a(new nl1(list, null, (byte) 3)), eg9Var, a)));
                }
                y09Var = (y09) of6Var.c;
                y09Var.getClass();
            }
            y09Var2 = y09Var;
        }
        this.c = y09Var2;
    }

    public final void a(c15 c15Var) {
    }

    public final Object b(a19 a19Var, Long l) {
        a19Var.getClass();
        return yie.a(new b86(this, a19Var, l, null, (byte) 0));
    }
}
