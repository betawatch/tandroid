// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dy5 {
    public static final /* synthetic */ i06[] d;
    public final String a;
    public final ThreadLocal b;
    public final no8 c;

    static {
        z09 z09Var = new z09(ga1.NO_RECEIVER, dy5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        ld9.a.getClass();
        d = new i06[]{z09Var};
    }

    public dy5(Context context, String str) {
        no8 no8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        byte b2 = 2;
        ac9 ac9Var = new ac9(new tt4(this) { // from class: ay5
            public final /* synthetic */ dy5 b;

            {
                this.b = this;
            }

            @Override // tt4
            public final Object invoke(Object obj) {
                byte b3 = b;
                dy5 dy5Var = this.b;
                switch (b3) {
                    case 0:
                        dz2 dz2Var = (dz2) obj;
                        dz2Var.getClass();
                        Log.w(ld9.a(dy5.class).b(), "CorruptionException in " + dy5Var.a + " DataStore running in process " + Process.myPid(), dz2Var);
                        return new dn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = dy5Var.a;
                        LinkedHashSet linkedHashSet = poa.a;
                        linkedHashSet.getClass();
                        return wm2.a(new noa(context2, str2, qoa.a, new c93(linkedHashSet, null, (byte) 3), new ooa(3, null)));
                }
            }
        }, b2);
        final byte b3 = 1;
        tt4 tt4Var = new tt4(this) { // from class: ay5
            public final /* synthetic */ dy5 b;

            {
                this.b = this;
            }

            @Override // tt4
            public final Object invoke(Object obj) {
                byte b32 = b3;
                dy5 dy5Var = this.b;
                switch (b32) {
                    case 0:
                        dz2 dz2Var = (dz2) obj;
                        dz2Var.getClass();
                        Log.w(ld9.a(dy5.class).b(), "CorruptionException in " + dy5Var.a + " DataStore running in process " + Process.myPid(), dz2Var);
                        return new dn7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = dy5Var.a;
                        LinkedHashSet linkedHashSet = poa.a;
                        linkedHashSet.getClass();
                        return wm2.a(new noa(context2, str2, qoa.a, new c93(linkedHashSet, null, (byte) 3), new ooa(3, null)));
                }
            }
        };
        wd3 wd3Var = iq3.a;
        wc3 wc3Var = wc3.c;
        nkb nkbVar = new nkb();
        wc3Var.getClass();
        by2 a = ike.a(kje.c(wc3Var, nkbVar));
        m56 m56Var = new m56(str, ac9Var, tt4Var, a);
        d[0].getClass();
        no8 no8Var2 = (no8) m56Var.c;
        if (no8Var2 == null) {
            synchronized (m56Var.b) {
                if (((no8) m56Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) tt4Var.invoke(applicationContext);
                    oo8 oo8Var = new oo8((byte) 0, applicationContext, m56Var);
                    m56Var.c = new no8(new no8(new u93(new ze4(lof.d, xe4.c, new ye4(oo8Var, b2)), wm2.a(new wi1(list, null, (byte) 3)), ac9Var, a)));
                }
                no8Var = (no8) m56Var.c;
                no8Var.getClass();
            }
            no8Var2 = no8Var;
        }
        this.c = no8Var2;
    }

    public final void a(tt4 tt4Var) {
    }

    public final Object b(po8 po8Var, Long l) {
        po8Var.getClass();
        return e0e.a(new by5(this, po8Var, l, null, (byte) 0));
    }
}
