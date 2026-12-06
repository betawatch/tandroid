// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nz5 {
    public static final /* synthetic */ r16[] d;
    public final String a;
    public final ThreadLocal b;
    public final tq8 c;

    static {
        h39 h39Var = new h39(ya1.NO_RECEIVER, nz5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        rf9.a.getClass();
        d = new r16[]{h39Var};
    }

    public nz5(Context context, String str) {
        tq8 tq8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        n59 n59Var = new n59((Object) new av4(this) { // from class: kz5
            public final /* synthetic */ nz5 b;

            {
                this.b = this;
            }

            @Override // av4
            public final Object invoke(Object obj) {
                byte b2 = b;
                nz5 nz5Var = this.b;
                switch (b2) {
                    case 0:
                        b03 b03Var = (b03) obj;
                        b03Var.getClass();
                        Log.w(rf9.a(nz5.class).b(), "CorruptionException in " + nz5Var.a + " DataStore running in process " + Process.myPid(), b03Var);
                        return new ko7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = nz5Var.a;
                        LinkedHashSet linkedHashSet = zqa.a;
                        linkedHashSet.getClass();
                        return on2.a(new xqa(context2, str2, ara.a, new aa3(linkedHashSet, null, (byte) 3), new yqa(3, null)));
                }
            }
        }, (byte) 4);
        final byte b2 = 1;
        av4 av4Var = new av4(this) { // from class: kz5
            public final /* synthetic */ nz5 b;

            {
                this.b = this;
            }

            @Override // av4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                nz5 nz5Var = this.b;
                switch (b22) {
                    case 0:
                        b03 b03Var = (b03) obj;
                        b03Var.getClass();
                        Log.w(rf9.a(nz5.class).b(), "CorruptionException in " + nz5Var.a + " DataStore running in process " + Process.myPid(), b03Var);
                        return new ko7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = nz5Var.a;
                        LinkedHashSet linkedHashSet = zqa.a;
                        linkedHashSet.getClass();
                        return on2.a(new xqa(context2, str2, ara.a, new aa3(linkedHashSet, null, (byte) 3), new yqa(3, null)));
                }
            }
        };
        ve3 ve3Var = ir3.a;
        vd3 vd3Var = vd3.c;
        cnb cnbVar = new cnb();
        vd3Var.getClass();
        zy2 a = cne.a(eme.c(vd3Var, cnbVar));
        v66 v66Var = new v66(str, n59Var, av4Var, a);
        d[0].getClass();
        tq8 tq8Var2 = (tq8) v66Var.c;
        if (tq8Var2 == null) {
            synchronized (v66Var.b) {
                if (((tq8) v66Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) av4Var.invoke(applicationContext);
                    uq8 uq8Var = new uq8((byte) 0, applicationContext, v66Var);
                    v66Var.c = new tq8(new tq8(new sa3(new ig4(grf.d, gg4.c, new hg4(uq8Var, (byte) 2)), on2.a(new pj1(list, null, (byte) 3)), n59Var, a)));
                }
                tq8Var = (tq8) v66Var.c;
                tq8Var.getClass();
            }
            tq8Var2 = tq8Var;
        }
        this.c = tq8Var2;
    }

    public final void a(av4 av4Var) {
    }

    public final Object b(vq8 vq8Var, Long l) {
        vq8Var.getClass();
        return z2e.a(new lz5(this, vq8Var, l, null, (byte) 0));
    }
}
