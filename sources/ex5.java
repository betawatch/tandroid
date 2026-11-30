// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ex5 {
    public static final /* synthetic */ kz5[] d;
    public final String a;
    public final ThreadLocal b;
    public final in8 c;

    static {
        wz8 wz8Var = new wz8(u91.NO_RECEIVER, ex5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        hc9.a.getClass();
        d = new kz5[]{wz8Var};
    }

    public ex5(Context context, String str) {
        in8 in8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        final byte b2 = 1;
        eb9 eb9Var = new eb9(new ws4(this) { // from class: bx5
            public final /* synthetic */ ex5 b;

            {
                this.b = this;
            }

            @Override // ws4
            public final Object invoke(Object obj) {
                byte b3 = b;
                ex5 ex5Var = this.b;
                switch (b3) {
                    case 0:
                        ky2 ky2Var = (ky2) obj;
                        ky2Var.getClass();
                        Log.w(hc9.a(ex5.class).b(), "CorruptionException in " + ex5Var.a + " DataStore running in process " + Process.myPid(), ky2Var);
                        return new dm7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ex5Var.a;
                        LinkedHashSet linkedHashSet = jna.a;
                        linkedHashSet.getClass();
                        return dm2.a(new hna(context2, str2, kna.a, new i83(linkedHashSet, null, (byte) 3), new ina(3, null)));
                }
            }
        }, b2);
        ws4 ws4Var = new ws4(this) { // from class: bx5
            public final /* synthetic */ ex5 b;

            {
                this.b = this;
            }

            @Override // ws4
            public final Object invoke(Object obj) {
                byte b3 = b2;
                ex5 ex5Var = this.b;
                switch (b3) {
                    case 0:
                        ky2 ky2Var = (ky2) obj;
                        ky2Var.getClass();
                        Log.w(hc9.a(ex5.class).b(), "CorruptionException in " + ex5Var.a + " DataStore running in process " + Process.myPid(), ky2Var);
                        return new dm7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = ex5Var.a;
                        LinkedHashSet linkedHashSet = jna.a;
                        linkedHashSet.getClass();
                        return dm2.a(new hna(context2, str2, kna.a, new i83(linkedHashSet, null, (byte) 3), new ina(3, null)));
                }
            }
        };
        cd3 cd3Var = op3.a;
        cc3 cc3Var = cc3.c;
        ijb ijbVar = new ijb();
        cc3Var.getClass();
        ix2 a = yie.a(cie.c(cc3Var, ijbVar));
        o46 o46Var = new o46(str, eb9Var, ws4Var, a);
        d[0].getClass();
        in8 in8Var2 = (in8) o46Var.c;
        if (in8Var2 == null) {
            synchronized (o46Var.b) {
                if (((in8) o46Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) ws4Var.invoke(applicationContext);
                    jn8 jn8Var = new jn8((byte) 0, applicationContext, o46Var);
                    o46Var.c = new in8(new in8(new a93(new de4(jnf.d, be4.c, new ce4(jn8Var, (byte) 2)), dm2.a(new ki1(list, null, (byte) 3)), eb9Var, a)));
                }
                in8Var = (in8) o46Var.c;
                in8Var.getClass();
            }
            in8Var2 = in8Var;
        }
        this.c = in8Var2;
    }

    public final void a(ws4 ws4Var) {
    }

    public final Object b(kn8 kn8Var, Long l) {
        kn8Var.getClass();
        return bzd.a(new cx5(this, kn8Var, l, null, (byte) 0));
    }
}
