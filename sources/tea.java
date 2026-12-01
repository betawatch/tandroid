// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class tea extends alb implements hu4 {
    public nt5 a;
    public vea b;
    public sea c;
    public ik4 d;
    public pea e;
    public yfa f;
    public byte h;
    public final /* synthetic */ vea n;
    public final /* synthetic */ pea r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tea(vea veaVar, pea peaVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.n = veaVar;
        this.r = peaVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new tea(this.n, this.r, dy2Var);
    }

    @Override // hu4
    public final Object invoke(Object obj, Object obj2) {
        return ((tea) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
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
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object C;
        nt5 nt5Var;
        sea seaVar;
        ik4 ik4Var;
        yfa yfaVar;
        Object b;
        pea peaVar;
        xz2 xz2Var;
        String str;
        y73 y73Var;
        xz2 xz2Var2;
        byte b2 = this.h;
        vea veaVar = this.n;
        zy2 zy2Var = zy2.a;
        if (b2 == 0) {
            l3f.b(obj);
            this.h = (byte) 1;
            int i = vea.g;
            a = veaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    l3f.b(obj);
                    C = obj;
                    nt5Var = (nt5) C;
                    seaVar = sea.a;
                    ik4Var = veaVar.a;
                    yfaVar = veaVar.c;
                    ml4 ml4Var = ml4.a;
                    this.a = nt5Var;
                    this.b = veaVar;
                    this.c = seaVar;
                    this.d = ik4Var;
                    pea peaVar2 = this.r;
                    this.e = peaVar2;
                    this.f = yfaVar;
                    this.h = (byte) 3;
                    b = ml4Var.b(this);
                    if (b != zy2Var) {
                        peaVar = peaVar2;
                        Map map = (Map) b;
                        String str2 = nt5Var.a;
                        String str3 = nt5Var.b;
                        seaVar.getClass();
                        ik4Var.getClass();
                        peaVar.getClass();
                        yfaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = peaVar.a;
                        String str5 = peaVar.b;
                        int i2 = peaVar.c;
                        long j = peaVar.d;
                        xz2Var = (xz2) map.get(ffa.b);
                        y73 y73Var2 = y73.d;
                        y73 y73Var3 = y73.c;
                        y73 y73Var4 = y73.b;
                        if (xz2Var != null) {
                        }
                        xz2Var2 = (xz2) map.get(ffa.a);
                        if (xz2Var2 != null) {
                        }
                        rea reaVar = new rea(new xea(str4, str5, i2, j, new z73(y73Var, y73Var2, yfaVar.a()), str2, str), sea.a(ik4Var));
                        int i3 = vea.g;
                        veaVar.getClass();
                        veaVar.d.a(reaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return jec.a;
                    }
                    return zy2Var;
                }
                if (b2 != 3) {
                    qmb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yfa yfaVar2 = this.f;
                peaVar = this.e;
                ik4Var = this.d;
                seaVar = this.c;
                veaVar = this.b;
                nt5 nt5Var2 = this.a;
                l3f.b(obj);
                yfaVar = yfaVar2;
                nt5Var = nt5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = nt5Var.a;
                String str32 = nt5Var.b;
                seaVar.getClass();
                ik4Var.getClass();
                peaVar.getClass();
                yfaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = peaVar.a;
                String str52 = peaVar.b;
                int i22 = peaVar.c;
                long j2 = peaVar.d;
                xz2Var = (xz2) map2.get(ffa.b);
                y73 y73Var22 = y73.d;
                y73 y73Var32 = y73.c;
                y73 y73Var42 = y73.b;
                if (xz2Var != null) {
                    str = str32;
                    y73Var = y73Var42;
                } else {
                    str = str32;
                    y73Var = xz2Var.a.a() ? y73Var32 : y73Var22;
                }
                xz2Var2 = (xz2) map2.get(ffa.a);
                if (xz2Var2 != null) {
                    y73Var22 = y73Var42;
                } else if (xz2Var2.a.a()) {
                    y73Var22 = y73Var32;
                }
                rea reaVar2 = new rea(new xea(str42, str52, i22, j2, new z73(y73Var, y73Var22, yfaVar.a()), str22, str), sea.a(ik4Var));
                int i32 = vea.g;
                veaVar.getClass();
                try {
                    veaVar.d.a(reaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return jec.a;
            }
            l3f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            rk4 rk4Var = veaVar.b;
            this.h = (byte) 2;
            C = nt5.c.C(rk4Var, this);
        }
        return jec.a;
    }
}
