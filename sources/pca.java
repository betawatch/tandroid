// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pca extends yib implements kt4 {
    public is5 a;
    public rca b;
    public oca c;
    public oj4 d;
    public lca e;
    public uda f;
    public byte h;
    public final /* synthetic */ rca n;
    public final /* synthetic */ lca r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pca(rca rcaVar, lca lcaVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.n = rcaVar;
        this.r = lcaVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new pca(this.n, this.r, fy2Var);
    }

    @Override // kt4
    public final Object invoke(Object obj, Object obj2) {
        return ((pca) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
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
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object A;
        is5 is5Var;
        oca ocaVar;
        oj4 oj4Var;
        uda udaVar;
        Object b;
        lca lcaVar;
        zz2 zz2Var;
        String str;
        a83 a83Var;
        zz2 zz2Var2;
        byte b2 = this.h;
        rca rcaVar = this.n;
        bz2 bz2Var = bz2.a;
        if (b2 == 0) {
            w0f.b(obj);
            this.h = (byte) 1;
            int i = rca.g;
            a = rcaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    w0f.b(obj);
                    A = obj;
                    is5Var = (is5) A;
                    ocaVar = oca.a;
                    oj4Var = rcaVar.a;
                    udaVar = rcaVar.c;
                    sk4 sk4Var = sk4.a;
                    this.a = is5Var;
                    this.b = rcaVar;
                    this.c = ocaVar;
                    this.d = oj4Var;
                    lca lcaVar2 = this.r;
                    this.e = lcaVar2;
                    this.f = udaVar;
                    this.h = (byte) 3;
                    b = sk4Var.b(this);
                    if (b != bz2Var) {
                        lcaVar = lcaVar2;
                        Map map = (Map) b;
                        String str2 = is5Var.a;
                        String str3 = is5Var.b;
                        ocaVar.getClass();
                        oj4Var.getClass();
                        lcaVar.getClass();
                        udaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = lcaVar.a;
                        String str5 = lcaVar.b;
                        int i2 = lcaVar.c;
                        long j = lcaVar.d;
                        zz2Var = (zz2) map.get(bda.b);
                        a83 a83Var2 = a83.d;
                        a83 a83Var3 = a83.c;
                        a83 a83Var4 = a83.b;
                        if (zz2Var != null) {
                        }
                        zz2Var2 = (zz2) map.get(bda.a);
                        if (zz2Var2 != null) {
                        }
                        nca ncaVar = new nca(new tca(str4, str5, i2, j, new b83(a83Var, a83Var2, udaVar.a()), str2, str), oca.a(oj4Var));
                        int i3 = rca.g;
                        rcaVar.getClass();
                        rcaVar.d.a(ncaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return icc.a;
                    }
                    return bz2Var;
                }
                if (b2 != 3) {
                    okb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uda udaVar2 = this.f;
                lcaVar = this.e;
                oj4Var = this.d;
                ocaVar = this.c;
                rcaVar = this.b;
                is5 is5Var2 = this.a;
                w0f.b(obj);
                udaVar = udaVar2;
                is5Var = is5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = is5Var.a;
                String str32 = is5Var.b;
                ocaVar.getClass();
                oj4Var.getClass();
                lcaVar.getClass();
                udaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = lcaVar.a;
                String str52 = lcaVar.b;
                int i22 = lcaVar.c;
                long j2 = lcaVar.d;
                zz2Var = (zz2) map2.get(bda.b);
                a83 a83Var22 = a83.d;
                a83 a83Var32 = a83.c;
                a83 a83Var42 = a83.b;
                if (zz2Var != null) {
                    str = str32;
                    a83Var = a83Var42;
                } else {
                    str = str32;
                    a83Var = zz2Var.a.a() ? a83Var32 : a83Var22;
                }
                zz2Var2 = (zz2) map2.get(bda.a);
                if (zz2Var2 != null) {
                    a83Var22 = a83Var42;
                } else if (zz2Var2.a.a()) {
                    a83Var22 = a83Var32;
                }
                nca ncaVar2 = new nca(new tca(str42, str52, i22, j2, new b83(a83Var, a83Var22, udaVar.a()), str22, str), oca.a(oj4Var));
                int i32 = rca.g;
                rcaVar.getClass();
                try {
                    rcaVar.d.a(ncaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return icc.a;
            }
            w0f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            xj4 xj4Var = rcaVar.b;
            this.h = (byte) 2;
            A = is5.c.A(xj4Var, this);
        }
        return icc.a;
    }
}
