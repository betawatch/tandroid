// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t76 {
    public static final /* synthetic */ x96[] d;
    public final String a;
    public final ThreadLocal b;
    public final vz8 c;

    static {
        vc9 vc9Var = new vc9(pc1.NO_RECEIVER, t76.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        dp9.a.getClass();
        d = new x96[]{vc9Var};
    }

    public t76(Context context, String str) {
        vz8 vz8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        jc5 jc5Var = new jc5(new v05(this) { // from class: q76
            public final /* synthetic */ t76 b;

            {
                this.b = this;
            }

            @Override // v05
            public final Object invoke(Object obj) {
                byte b2 = b;
                t76 t76Var = this.b;
                switch (b2) {
                    case 0:
                        o23 o23Var = (o23) obj;
                        o23Var.getClass();
                        Log.w(dp9.a(t76.class).b(), "CorruptionException in " + t76Var.a + " DataStore running in process " + Process.myPid(), o23Var);
                        return new yw7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = t76Var.a;
                        LinkedHashSet linkedHashSet = d1b.a;
                        linkedHashSet.getClass();
                        return bq2.a(new b1b(context2, str2, e1b.a, new sc3(linkedHashSet, null, (byte) 3), new c1b(3, null)));
                }
            }
        }, (byte) 25);
        final byte b2 = 1;
        v05 v05Var = new v05(this) { // from class: q76
            public final /* synthetic */ t76 b;

            {
                this.b = this;
            }

            @Override // v05
            public final Object invoke(Object obj) {
                byte b22 = b2;
                t76 t76Var = this.b;
                switch (b22) {
                    case 0:
                        o23 o23Var = (o23) obj;
                        o23Var.getClass();
                        Log.w(dp9.a(t76.class).b(), "CorruptionException in " + t76Var.a + " DataStore running in process " + Process.myPid(), o23Var);
                        return new yw7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = t76Var.a;
                        LinkedHashSet linkedHashSet = d1b.a;
                        linkedHashSet.getClass();
                        return bq2.a(new b1b(context2, str2, e1b.a, new sc3(linkedHashSet, null, (byte) 3), new c1b(3, null)));
                }
            }
        };
        ci3 ci3Var = qv3.a;
        bh3 bh3Var = bh3.c;
        gyb gybVar = new gyb();
        bh3Var.getClass();
        m13 a = amg.a(wkg.c(bh3Var, gybVar));
        ef6 ef6Var = new ef6(str, jc5Var, v05Var, a);
        d[0].getClass();
        vz8 vz8Var2 = (vz8) ef6Var.c;
        if (vz8Var2 == null) {
            synchronized (ef6Var.b) {
                if (((vz8) ef6Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) v05Var.invoke(applicationContext);
                    wz8 wz8Var = new wz8((byte) 0, applicationContext, ef6Var);
                    ef6Var.c = new vz8(new vz8(new kd3(new nl4(gph.d, ll4.c, new ml4(wz8Var, (byte) 2)), bq2.a(new gl1(list, null, (byte) 3)), jc5Var, a)));
                }
                vz8Var = (vz8) ef6Var.c;
                vz8Var.getClass();
            }
            vz8Var2 = vz8Var;
        }
        this.c = vz8Var2;
    }

    public final void a(v05 v05Var) {
    }

    public final Object b(xz8 xz8Var, Long l) {
        xz8Var.getClass();
        return t0g.a(new r76(this, xz8Var, l, null, (byte) 0));
    }
}
