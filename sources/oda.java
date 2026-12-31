// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oda extends ajb implements vu4 {
    public wt5 a;
    public qda b;
    public nda c;
    public rk4 d;
    public kda e;
    public rea f;
    public byte h;
    public final /* synthetic */ qda n;
    public final /* synthetic */ kda r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oda(qda qdaVar, kda kdaVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.n = qdaVar;
        this.r = kdaVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new oda(this.n, this.r, hx2Var);
    }

    @Override // vu4
    public final Object invoke(Object obj, Object obj2) {
        return ((oda) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0059, code lost:
    
        if (r1 != r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0045, code lost:
    
        if (r1 != r6) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b3  */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object f;
        wt5 wt5Var;
        nda ndaVar;
        rk4 rk4Var;
        rea reaVar;
        Object b;
        kda kdaVar;
        bz2 bz2Var;
        String str;
        e73 e73Var;
        bz2 bz2Var2;
        byte b2 = this.h;
        qda qdaVar = this.n;
        dy2 dy2Var = dy2.a;
        if (b2 == 0) {
            x7i.b(obj);
            this.h = (byte) 1;
            int i = qda.g;
            a = qdaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    x7i.b(obj);
                    f = obj;
                    wt5Var = (wt5) f;
                    ndaVar = nda.a;
                    rk4Var = qdaVar.a;
                    reaVar = qdaVar.c;
                    ul4 ul4Var = ul4.a;
                    this.a = wt5Var;
                    this.b = qdaVar;
                    this.c = ndaVar;
                    this.d = rk4Var;
                    kda kdaVar2 = this.r;
                    this.e = kdaVar2;
                    this.f = reaVar;
                    this.h = (byte) 3;
                    b = ul4Var.b(this);
                    if (b != dy2Var) {
                        kdaVar = kdaVar2;
                        Map map = (Map) b;
                        String str2 = wt5Var.a;
                        String str3 = wt5Var.b;
                        ndaVar.getClass();
                        rk4Var.getClass();
                        kdaVar.getClass();
                        reaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = kdaVar.a;
                        String str5 = kdaVar.b;
                        int i2 = kdaVar.c;
                        long j = kdaVar.d;
                        bz2Var = (bz2) map.get(aea.b);
                        e73 e73Var2 = e73.d;
                        e73 e73Var3 = e73.c;
                        e73 e73Var4 = e73.b;
                        if (bz2Var != null) {
                        }
                        bz2Var2 = (bz2) map.get(aea.a);
                        if (bz2Var2 != null) {
                        }
                        mda mdaVar = new mda(new sda(str4, str5, i2, j, new f73(e73Var, e73Var2, reaVar.a()), str2, str), nda.a(rk4Var));
                        int i3 = qda.g;
                        qdaVar.getClass();
                        qdaVar.d.a(mdaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return fgf.a;
                    }
                    return dy2Var;
                }
                if (b2 != 3) {
                    une.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rea reaVar2 = this.f;
                kdaVar = this.e;
                rk4Var = this.d;
                ndaVar = this.c;
                qdaVar = this.b;
                wt5 wt5Var2 = this.a;
                x7i.b(obj);
                reaVar = reaVar2;
                wt5Var = wt5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = wt5Var.a;
                String str32 = wt5Var.b;
                ndaVar.getClass();
                rk4Var.getClass();
                kdaVar.getClass();
                reaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = kdaVar.a;
                String str52 = kdaVar.b;
                int i22 = kdaVar.c;
                long j2 = kdaVar.d;
                bz2Var = (bz2) map2.get(aea.b);
                e73 e73Var22 = e73.d;
                e73 e73Var32 = e73.c;
                e73 e73Var42 = e73.b;
                if (bz2Var != null) {
                    str = str32;
                    e73Var = e73Var42;
                } else {
                    str = str32;
                    e73Var = bz2Var.a.a() ? e73Var32 : e73Var22;
                }
                bz2Var2 = (bz2) map2.get(aea.a);
                if (bz2Var2 != null) {
                    e73Var22 = e73Var42;
                } else if (bz2Var2.a.a()) {
                    e73Var22 = e73Var32;
                }
                mda mdaVar2 = new mda(new sda(str42, str52, i22, j2, new f73(e73Var, e73Var22, reaVar.a()), str22, str), nda.a(rk4Var));
                int i32 = qda.g;
                qdaVar.getClass();
                try {
                    qdaVar.d.a(mdaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return fgf.a;
            }
            x7i.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            al4 al4Var = qdaVar.b;
            this.h = (byte) 2;
            f = wt5.c.f(al4Var, this);
        }
        return fgf.a;
    }
}
