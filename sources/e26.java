// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e26 {
    public static final /* synthetic */ d46[] d;
    public final String a;
    public final ThreadLocal b;
    public final cu8 c;

    static {
        q69 q69Var = new q69(jb1.NO_RECEIVER, e26.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        pi9.a.getClass();
        d = new d46[]{q69Var};
    }

    public e26(Context context, String str) {
        cu8 cu8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        xa8 xa8Var = new xa8((Object) new xw4(this) { // from class: b26
            public final /* synthetic */ e26 b;

            {
                this.b = this;
            }

            @Override // xw4
            public final Object invoke(Object obj) {
                byte b2 = b;
                e26 e26Var = this.b;
                switch (b2) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        Log.w(pi9.a(e26.class).b(), "CorruptionException in " + e26Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new nr7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = e26Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return on2.a(new vsa(context2, str2, ysa.a, new x93(linkedHashSet, null, (byte) 3), new wsa(3, null)));
                }
            }
        }, (byte) 13);
        final byte b2 = 1;
        xw4 xw4Var = new xw4(this) { // from class: b26
            public final /* synthetic */ e26 b;

            {
                this.b = this;
            }

            @Override // xw4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                e26 e26Var = this.b;
                switch (b22) {
                    case 0:
                        wz2 wz2Var = (wz2) obj;
                        wz2Var.getClass();
                        Log.w(pi9.a(e26.class).b(), "CorruptionException in " + e26Var.a + " DataStore running in process " + Process.myPid(), wz2Var);
                        return new nr7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = e26Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return on2.a(new vsa(context2, str2, ysa.a, new x93(linkedHashSet, null, (byte) 3), new wsa(3, null)));
                }
            }
        };
        kf3 kf3Var = rs3.a;
        ie3 ie3Var = ie3.c;
        xpb xpbVar = new xpb();
        ie3Var.getClass();
        uy2 a = pih.a(ghh.c(ie3Var, xpbVar));
        i96 i96Var = new i96(str, xa8Var, xw4Var, a);
        d[0].getClass();
        cu8 cu8Var2 = (cu8) i96Var.c;
        if (cu8Var2 == null) {
            synchronized (i96Var.b) {
                if (((cu8) i96Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) xw4Var.invoke(applicationContext);
                    du8 du8Var = new du8((byte) 0, applicationContext, i96Var);
                    i96Var.c = new cu8(new cu8(new pa3(new wh4(wki.d, uh4.c, new vh4(du8Var, (byte) 2)), on2.a(new xj1(list, null, (byte) 3)), xa8Var, a)));
                }
                cu8Var = (cu8) i96Var.c;
                cu8Var.getClass();
            }
            cu8Var2 = cu8Var;
        }
        this.c = cu8Var2;
    }

    public final void a(xw4 xw4Var) {
    }

    public final Object b(eu8 eu8Var, Long l) {
        eu8Var.getClass();
        return rwg.a(new c26(this, eu8Var, l, null, (byte) 0));
    }
}
