// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class l16 {
    public static final /* synthetic */ q36[] d;
    public final String a;
    public final ThreadLocal b;
    public final os8 c;

    static {
        j59 j59Var = new j59(gb1.NO_RECEIVER, l16.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        oh9.a.getClass();
        d = new q36[]{j59Var};
    }

    public l16(Context context, String str) {
        os8 os8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        hx8 hx8Var = new hx8((Object) new qv4(this) { // from class: i16
            public final /* synthetic */ l16 b;

            {
                this.b = this;
            }

            @Override // qv4
            public final Object invoke(Object obj) {
                byte b2 = b;
                l16 l16Var = this.b;
                switch (b2) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        Log.w(oh9.a(l16.class).b(), "CorruptionException in " + l16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new aq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = l16Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return fo2.a(new vsa(context2, str2, ysa.a, new ra3(linkedHashSet, null, (byte) 3), new wsa(3, null)));
                }
            }
        }, (byte) 7);
        final byte b2 = 1;
        qv4 qv4Var = new qv4(this) { // from class: i16
            public final /* synthetic */ l16 b;

            {
                this.b = this;
            }

            @Override // qv4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                l16 l16Var = this.b;
                switch (b22) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        Log.w(oh9.a(l16.class).b(), "CorruptionException in " + l16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new aq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = l16Var.a;
                        LinkedHashSet linkedHashSet = xsa.a;
                        linkedHashSet.getClass();
                        return fo2.a(new vsa(context2, str2, ysa.a, new ra3(linkedHashSet, null, (byte) 3), new wsa(3, null)));
                }
            }
        };
        mf3 mf3Var = yr3.a;
        me3 me3Var = me3.c;
        fpb fpbVar = new fpb();
        me3Var.getClass();
        oz2 a = lpe.a(noe.c(me3Var, fpbVar));
        w86 w86Var = new w86(str, hx8Var, qv4Var, a);
        d[0].getClass();
        os8 os8Var2 = (os8) w86Var.c;
        if (os8Var2 == null) {
            synchronized (w86Var.b) {
                if (((os8) w86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) qv4Var.invoke(applicationContext);
                    ps8 ps8Var = new ps8((byte) 0, applicationContext, w86Var);
                    w86Var.c = new os8(new os8(new jb3(new zg4(ktf.d, xg4.c, new yg4(ps8Var, (byte) 2)), fo2.a(new uj1(list, null, (byte) 3)), hx8Var, a)));
                }
                os8Var = (os8) w86Var.c;
                os8Var.getClass();
            }
            os8Var2 = os8Var;
        }
        this.c = os8Var2;
    }

    public final void a(qv4 qv4Var) {
    }

    public final Object b(qs8 qs8Var, Long l) {
        qs8Var.getClass();
        return d5e.a(new j16(this, qs8Var, l, null, (byte) 0));
    }
}
