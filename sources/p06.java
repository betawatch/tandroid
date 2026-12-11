// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class p06 {
    public static final /* synthetic */ u26[] d;
    public final String a;
    public final ThreadLocal b;
    public final or8 c;

    static {
        h49 h49Var = new h49(db1.NO_RECEIVER, p06.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        mg9.a.getClass();
        d = new u26[]{h49Var};
    }

    public p06(Context context, String str) {
        or8 or8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        tf8 tf8Var = new tf8(new dv4(this) { // from class: m06
            public final /* synthetic */ p06 b;

            {
                this.b = this;
            }

            @Override // dv4
            public final Object invoke(Object obj) {
                byte b2 = b;
                p06 p06Var = this.b;
                switch (b2) {
                    case 0:
                        d03 d03Var = (d03) obj;
                        d03Var.getClass();
                        Log.w(mg9.a(p06.class).b(), "CorruptionException in " + p06Var.a + " DataStore running in process " + Process.myPid(), d03Var);
                        return new ep7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = p06Var.a;
                        LinkedHashSet linkedHashSet = ora.a;
                        linkedHashSet.getClass();
                        return tn2.a(new mra(context2, str2, pra.a, new da3(linkedHashSet, null, (byte) 3), new nra(3, null)));
                }
            }
        }, (byte) 11);
        final byte b2 = 1;
        dv4 dv4Var = new dv4(this) { // from class: m06
            public final /* synthetic */ p06 b;

            {
                this.b = this;
            }

            @Override // dv4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                p06 p06Var = this.b;
                switch (b22) {
                    case 0:
                        d03 d03Var = (d03) obj;
                        d03Var.getClass();
                        Log.w(mg9.a(p06.class).b(), "CorruptionException in " + p06Var.a + " DataStore running in process " + Process.myPid(), d03Var);
                        return new ep7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = p06Var.a;
                        LinkedHashSet linkedHashSet = ora.a;
                        linkedHashSet.getClass();
                        return tn2.a(new mra(context2, str2, pra.a, new da3(linkedHashSet, null, (byte) 3), new nra(3, null)));
                }
            }
        };
        ye3 ye3Var = kr3.a;
        yd3 yd3Var = yd3.c;
        unb unbVar = new unb();
        yd3Var.getClass();
        bz2 a = nne.a(pme.c(yd3Var, unbVar));
        a86 a86Var = new a86(str, tf8Var, dv4Var, a);
        d[0].getClass();
        or8 or8Var2 = (or8) a86Var.c;
        if (or8Var2 == null) {
            synchronized (a86Var.b) {
                if (((or8) a86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) dv4Var.invoke(applicationContext);
                    pr8 pr8Var = new pr8((byte) 0, applicationContext, a86Var);
                    a86Var.c = new or8(new or8(new va3(new lg4(rrf.d, jg4.c, new kg4(pr8Var, (byte) 2)), tn2.a(new rj1(list, null, (byte) 3)), tf8Var, a)));
                }
                or8Var = (or8) a86Var.c;
                or8Var.getClass();
            }
            or8Var2 = or8Var;
        }
        this.c = or8Var2;
    }

    public final void a(dv4 dv4Var) {
    }

    public final Object b(qr8 qr8Var, Long l) {
        qr8Var.getClass();
        return l3e.a(new n06(this, qr8Var, l, null, (byte) 0));
    }
}
