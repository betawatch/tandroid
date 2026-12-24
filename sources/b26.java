// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class b26 {
    public static final /* synthetic */ g46[] d;
    public final String a;
    public final ThreadLocal b;
    public final ku8 c;

    static {
        j79 j79Var = new j79(db1.NO_RECEIVER, b26.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        pj9.a.getClass();
        d = new g46[]{j79Var};
    }

    public b26(Context context, String str) {
        ku8 ku8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        wh8 wh8Var = new wh8((Object) new aw4(this) { // from class: y16
            public final /* synthetic */ b26 b;

            {
                this.b = this;
            }

            @Override // aw4
            public final Object invoke(Object obj) {
                byte b2 = b;
                b26 b26Var = this.b;
                switch (b2) {
                    case 0:
                        n03 n03Var = (n03) obj;
                        n03Var.getClass();
                        Log.w(pj9.a(b26.class).b(), "CorruptionException in " + b26Var.a + " DataStore running in process " + Process.myPid(), n03Var);
                        return new ir7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = b26Var.a;
                        LinkedHashSet linkedHashSet = uua.a;
                        linkedHashSet.getClass();
                        return do2.a(new sua(context2, str2, vua.a, new ma3(linkedHashSet, null, (byte) 3), new tua(3, null)));
                }
            }
        }, (byte) 8);
        final byte b2 = 1;
        aw4 aw4Var = new aw4(this) { // from class: y16
            public final /* synthetic */ b26 b;

            {
                this.b = this;
            }

            @Override // aw4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                b26 b26Var = this.b;
                switch (b22) {
                    case 0:
                        n03 n03Var = (n03) obj;
                        n03Var.getClass();
                        Log.w(pj9.a(b26.class).b(), "CorruptionException in " + b26Var.a + " DataStore running in process " + Process.myPid(), n03Var);
                        return new ir7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = b26Var.a;
                        LinkedHashSet linkedHashSet = uua.a;
                        linkedHashSet.getClass();
                        return do2.a(new sua(context2, str2, vua.a, new ma3(linkedHashSet, null, (byte) 3), new tua(3, null)));
                }
            }
        };
        if3 if3Var = es3.a;
        he3 he3Var = he3.c;
        yrb yrbVar = new yrb();
        he3Var.getClass();
        lz2 a = use.a(yre.c(he3Var, yrbVar));
        n96 n96Var = new n96(str, wh8Var, aw4Var, a);
        d[0].getClass();
        ku8 ku8Var2 = (ku8) n96Var.c;
        if (ku8Var2 == null) {
            synchronized (n96Var.b) {
                if (((ku8) n96Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) aw4Var.invoke(applicationContext);
                    lu8 lu8Var = new lu8((byte) 0, applicationContext, n96Var);
                    n96Var.c = new ku8(new ku8(new eb3(new zg4(gxf.d, xg4.c, new yg4(lu8Var, (byte) 2)), do2.a(new rj1(list, null, (byte) 3)), wh8Var, a)));
                }
                ku8Var = (ku8) n96Var.c;
                ku8Var.getClass();
            }
            ku8Var2 = ku8Var;
        }
        this.c = ku8Var2;
    }

    public final void a(aw4 aw4Var) {
    }

    public final Object b(mu8 mu8Var, Long l) {
        mu8Var.getClass();
        return s8e.a(new z16(this, mu8Var, l, null, (byte) 0));
    }
}
