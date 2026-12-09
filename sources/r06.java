// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class r06 {
    public static final /* synthetic */ w26[] d;
    public final String a;
    public final ThreadLocal b;
    public final yr8 c;

    static {
        s49 s49Var = new s49(db1.NO_RECEIVER, r06.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        vg9.a.getClass();
        d = new w26[]{s49Var};
    }

    public r06(Context context, String str) {
        yr8 yr8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        wl8 wl8Var = new wl8((Object) new fv4(this) { // from class: o06
            public final /* synthetic */ r06 b;

            {
                this.b = this;
            }

            @Override // fv4
            public final Object invoke(Object obj) {
                byte b2 = b;
                r06 r06Var = this.b;
                switch (b2) {
                    case 0:
                        g03 g03Var = (g03) obj;
                        g03Var.getClass();
                        Log.w(vg9.a(r06.class).b(), "CorruptionException in " + r06Var.a + " DataStore running in process " + Process.myPid(), g03Var);
                        return new rp7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = r06Var.a;
                        LinkedHashSet linkedHashSet = vra.a;
                        linkedHashSet.getClass();
                        return tn2.a(new tra(context2, str2, wra.a, new fa3(linkedHashSet, null, (byte) 3), new ura(3, null)));
                }
            }
        }, (byte) 8);
        final byte b2 = 1;
        fv4 fv4Var = new fv4(this) { // from class: o06
            public final /* synthetic */ r06 b;

            {
                this.b = this;
            }

            @Override // fv4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                r06 r06Var = this.b;
                switch (b22) {
                    case 0:
                        g03 g03Var = (g03) obj;
                        g03Var.getClass();
                        Log.w(vg9.a(r06.class).b(), "CorruptionException in " + r06Var.a + " DataStore running in process " + Process.myPid(), g03Var);
                        return new rp7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = r06Var.a;
                        LinkedHashSet linkedHashSet = vra.a;
                        linkedHashSet.getClass();
                        return tn2.a(new tra(context2, str2, wra.a, new fa3(linkedHashSet, null, (byte) 3), new ura(3, null)));
                }
            }
        };
        af3 af3Var = lr3.a;
        ae3 ae3Var = ae3.c;
        ynb ynbVar = new ynb();
        ae3Var.getClass();
        ez2 a = vne.a(xme.c(ae3Var, ynbVar));
        c86 c86Var = new c86(str, wl8Var, fv4Var, a);
        d[0].getClass();
        yr8 yr8Var2 = (yr8) c86Var.c;
        if (yr8Var2 == null) {
            synchronized (c86Var.b) {
                if (((yr8) c86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) fv4Var.invoke(applicationContext);
                    zr8 zr8Var = new zr8((byte) 0, applicationContext, c86Var);
                    c86Var.c = new yr8(new yr8(new xa3(new mg4(zrf.d, kg4.c, new lg4(zr8Var, (byte) 2)), tn2.a(new tj1(list, null, (byte) 3)), wl8Var, a)));
                }
                yr8Var = (yr8) c86Var.c;
                yr8Var.getClass();
            }
            yr8Var2 = yr8Var;
        }
        this.c = yr8Var2;
    }

    public final void a(fv4 fv4Var) {
    }

    public final Object b(as8 as8Var, Long l) {
        as8Var.getClass();
        return s3e.a(new p06(this, as8Var, l, null, (byte) 0));
    }
}
