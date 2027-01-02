// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qw5 {
    public static final /* synthetic */ qy5[] d;
    public final String a;
    public final ThreadLocal b;
    public final fm8 c;

    static {
        ay8 ay8Var = new ay8(oa1.NO_RECEIVER, qw5.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        m99.a.getClass();
        d = new qy5[]{ay8Var};
    }

    public qw5(Context context, String str) {
        fm8 fm8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        dk8 dk8Var = new dk8(new ns4(this) { // from class: nw5
            public final /* synthetic */ qw5 b;

            {
                this.b = this;
            }

            @Override // ns4
            public final Object invoke(Object obj) {
                byte b2 = b;
                qw5 qw5Var = this.b;
                switch (b2) {
                    case 0:
                        hx2 hx2Var = (hx2) obj;
                        hx2Var.getClass();
                        Log.w(m99.a(qw5.class).b(), "CorruptionException in " + qw5Var.a + " DataStore running in process " + Process.myPid(), hx2Var);
                        return new tk7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = qw5Var.a;
                        LinkedHashSet linkedHashSet = iha.a;
                        linkedHashSet.getClass();
                        return el2.a(new gha(context2, str2, jha.a, new e73(linkedHashSet, null, (byte) 3), new hha(3, null)));
                }
            }
        }, (byte) 8);
        final byte b2 = 1;
        ns4 ns4Var = new ns4(this) { // from class: nw5
            public final /* synthetic */ qw5 b;

            {
                this.b = this;
            }

            @Override // ns4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                qw5 qw5Var = this.b;
                switch (b22) {
                    case 0:
                        hx2 hx2Var = (hx2) obj;
                        hx2Var.getClass();
                        Log.w(m99.a(qw5.class).b(), "CorruptionException in " + qw5Var.a + " DataStore running in process " + Process.myPid(), hx2Var);
                        return new tk7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = qw5Var.a;
                        LinkedHashSet linkedHashSet = iha.a;
                        linkedHashSet.getClass();
                        return el2.a(new gha(context2, str2, jha.a, new e73(linkedHashSet, null, (byte) 3), new hha(3, null)));
                }
            }
        };
        oc3 oc3Var = sp3.a;
        nb3 nb3Var = nb3.c;
        edb edbVar = new edb();
        nb3Var.getClass();
        gw2 a = uqh.a(lqh.c(nb3Var, edbVar));
        s36 s36Var = new s36(str, dk8Var, ns4Var, a);
        d[0].getClass();
        fm8 fm8Var2 = (fm8) s36Var.c;
        if (fm8Var2 == null) {
            synchronized (s36Var.b) {
                if (((fm8) s36Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) ns4Var.invoke(applicationContext);
                    gm8 gm8Var = new gm8((byte) 0, applicationContext, s36Var);
                    s36Var.c = new fm8(new fm8(new w73(new zd4(asi.d, xd4.c, new yd4(gm8Var, (byte) 2)), el2.a(new zi1(list, null, (byte) 3)), dk8Var, a)));
                }
                fm8Var = (fm8) s36Var.c;
                fm8Var.getClass();
            }
            fm8Var2 = fm8Var;
        }
        this.c = fm8Var2;
    }

    public final void a(ns4 ns4Var) {
    }

    public final Object b(hm8 hm8Var, Long l) {
        hm8Var.getClass();
        return p4h.a(new ow5(this, hm8Var, l, null, (byte) 0));
    }
}
