// default package

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class o16 {
    public static final /* synthetic */ t36[] d;
    public final String a;
    public final ThreadLocal b;
    public final ss8 c;

    static {
        n59 n59Var = new n59(gb1.NO_RECEIVER, o16.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        sh9.a.getClass();
        d = new t36[]{n59Var};
    }

    public o16(Context context, String str) {
        ss8 ss8Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        lx8 lx8Var = new lx8((Object) new tv4(this) { // from class: l16
            public final /* synthetic */ o16 b;

            {
                this.b = this;
            }

            @Override // tv4
            public final Object invoke(Object obj) {
                byte b2 = b;
                o16 o16Var = this.b;
                switch (b2) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        Log.w(sh9.a(o16.class).b(), "CorruptionException in " + o16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new eq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = o16Var.a;
                        LinkedHashSet linkedHashSet = bta.a;
                        linkedHashSet.getClass();
                        return fo2.a(new zsa(context2, str2, cta.a, new ra3(linkedHashSet, null, (byte) 3), new ata(3, null)));
                }
            }
        }, (byte) 7);
        final byte b2 = 1;
        tv4 tv4Var = new tv4(this) { // from class: l16
            public final /* synthetic */ o16 b;

            {
                this.b = this;
            }

            @Override // tv4
            public final Object invoke(Object obj) {
                byte b22 = b2;
                o16 o16Var = this.b;
                switch (b22) {
                    case 0:
                        q03 q03Var = (q03) obj;
                        q03Var.getClass();
                        Log.w(sh9.a(o16.class).b(), "CorruptionException in " + o16Var.a + " DataStore running in process " + Process.myPid(), q03Var);
                        return new eq7(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = o16Var.a;
                        LinkedHashSet linkedHashSet = bta.a;
                        linkedHashSet.getClass();
                        return fo2.a(new zsa(context2, str2, cta.a, new ra3(linkedHashSet, null, (byte) 3), new ata(3, null)));
                }
            }
        };
        mf3 mf3Var = bs3.a;
        me3 me3Var = me3.c;
        qpb qpbVar = new qpb();
        me3Var.getClass();
        oz2 a = xpe.a(zoe.c(me3Var, qpbVar));
        z86 z86Var = new z86(str, lx8Var, tv4Var, a);
        d[0].getClass();
        ss8 ss8Var2 = (ss8) z86Var.c;
        if (ss8Var2 == null) {
            synchronized (z86Var.b) {
                if (((ss8) z86Var.c) == null) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    List list = (List) tv4Var.invoke(applicationContext);
                    ts8 ts8Var = new ts8((byte) 0, applicationContext, z86Var);
                    z86Var.c = new ss8(new ss8(new jb3(new ch4(wtf.d, ah4.c, new bh4(ts8Var, (byte) 2)), fo2.a(new uj1(list, null, (byte) 3)), lx8Var, a)));
                }
                ss8Var = (ss8) z86Var.c;
                ss8Var.getClass();
            }
            ss8Var2 = ss8Var;
        }
        this.c = ss8Var2;
    }

    public final void a(tv4 tv4Var) {
    }

    public final Object b(us8 us8Var, Long l) {
        us8Var.getClass();
        return p5e.a(new m16(this, us8Var, l, null, (byte) 0));
    }
}
