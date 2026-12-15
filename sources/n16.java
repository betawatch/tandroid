// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class n16 {
    public static final /* synthetic */ s36[] d;
    public final String a;
    public final ThreadLocal b;
    public final rs8 c;

    static {
        m59 m59Var = new m59(gb1.NO_RECEIVER, n16.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        rh9.a.getClass();
        d = new s36[]{m59Var};
    }

    public n16(Context context, String str) {
        rs8 rs8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        kx8 kx8Var = new kx8((Object) new sv4(this) { // from class: k16
            public final /* synthetic */ n16 b;

            {
                this.b = this;
            }

            @Override // sv4
            public final Object invoke(Object obj) {
                byte b2 = b;
                n16 n16Var = this.b;
                switch (b2) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        Log.w(rh9.a(n16.class).b(), "CorruptionException in " + n16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new dq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = n16Var.a;
                        LinkedHashSet linkedHashSet = ata.a;
                        linkedHashSet.getClass();
                        return fo2.a(new ysa(context2, str2, bta.a, new ra3(linkedHashSet, null, (byte) 3), new zsa(3, null)));
                }
            }
        }, (byte) 7);
        final byte b2 = 1;
        sv4 sv4Var = new sv4(this) { // from class: k16
            public final /* synthetic */ n16 b;

            {
                this.b = this;
            }

            @Override // sv4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                n16 n16Var = this.b;
                switch (b22) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        Log.w(rh9.a(n16.class).b(), "CorruptionException in " + n16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new dq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = n16Var.a;
                        LinkedHashSet linkedHashSet = ata.a;
                        linkedHashSet.getClass();
                        return fo2.a(new ysa(context2, str2, bta.a, new ra3(linkedHashSet, null, (byte) 3), new zsa(3, null)));
                }
            }
        };
        mf3 mf3Var = as3.a;
        me3 me3Var = me3.c;
        mpb mpbVar = new mpb();
        me3Var.getClass();
        oz2 a = vpe.a(xoe.c(me3Var, mpbVar));
        y86 y86Var = new y86(str, kx8Var, sv4Var, a);
        d[0].getClass();
        rs8 rs8Var2 = (rs8) y86Var.c;
        if (rs8Var2 == null) {
            synchronized (y86Var.b) {
                if (((rs8) y86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) sv4Var.invoke(applicationContext);
                    ss8 ss8Var = new ss8((byte) 0, applicationContext, y86Var);
                    y86Var.c = new rs8(new rs8(new jb3(new bh4(utf.d, zg4.c, new ah4(ss8Var, (byte) 2)), fo2.a(new uj1(list, null, (byte) 3)), kx8Var, a)));
                }
                rs8Var = (rs8) y86Var.c;
                rs8Var.getClass();
            }
            rs8Var2 = rs8Var;
        }
        this.c = rs8Var2;
    }

    public final void a(sv4 sv4Var) {
    }

    public final Object b(ts8 ts8Var, Long l) {
        ts8Var.getClass();
        return n5e.a(new l16(this, ts8Var, l, null, (byte) 0));
    }
}
