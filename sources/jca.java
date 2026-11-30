// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jca extends oib implements ft4 {
    public nr5 a;
    public lca b;
    public ica c;
    public gj4 d;
    public fca e;
    public oda f;
    public byte h;
    public final /* synthetic */ lca n;
    public final /* synthetic */ fca r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jca(lca lcaVar, fca fcaVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.n = lcaVar;
        this.r = fcaVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new jca(this.n, this.r, ix2Var);
    }

    @Override // ft4
    public final Object invoke(Object obj, Object obj2) {
        return ((jca) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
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
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object B;
        nr5 nr5Var;
        ica icaVar;
        gj4 gj4Var;
        oda odaVar;
        Object b;
        fca fcaVar;
        cz2 cz2Var;
        String str;
        b73 b73Var;
        cz2 cz2Var2;
        byte b2 = this.h;
        lca lcaVar = this.n;
        ey2 ey2Var = ey2.a;
        if (b2 == 0) {
            k0f.b(obj);
            this.h = (byte) 1;
            int i = lca.g;
            a = lcaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    k0f.b(obj);
                    B = obj;
                    nr5Var = (nr5) B;
                    icaVar = ica.a;
                    gj4Var = lcaVar.a;
                    odaVar = lcaVar.c;
                    kk4 kk4Var = kk4.a;
                    this.a = nr5Var;
                    this.b = lcaVar;
                    this.c = icaVar;
                    this.d = gj4Var;
                    fca fcaVar2 = this.r;
                    this.e = fcaVar2;
                    this.f = odaVar;
                    this.h = (byte) 3;
                    b = kk4Var.b(this);
                    if (b != ey2Var) {
                        fcaVar = fcaVar2;
                        Map map = (Map) b;
                        String str2 = nr5Var.a;
                        String str3 = nr5Var.b;
                        icaVar.getClass();
                        gj4Var.getClass();
                        fcaVar.getClass();
                        odaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = fcaVar.a;
                        String str5 = fcaVar.b;
                        int i2 = fcaVar.c;
                        long j = fcaVar.d;
                        cz2Var = (cz2) map.get(vca.b);
                        b73 b73Var2 = b73.d;
                        b73 b73Var3 = b73.c;
                        b73 b73Var4 = b73.b;
                        if (cz2Var != null) {
                        }
                        cz2Var2 = (cz2) map.get(vca.a);
                        if (cz2Var2 != null) {
                        }
                        hca hcaVar = new hca(new nca(str4, str5, i2, j, new c73(b73Var, b73Var2, odaVar.a()), str2, str), ica.a(gj4Var));
                        int i3 = lca.g;
                        lcaVar.getClass();
                        lcaVar.d.a(hcaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return xbc.a;
                    }
                    return ey2Var;
                }
                if (b2 != 3) {
                    wtb.i("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                oda odaVar2 = this.f;
                fcaVar = this.e;
                gj4Var = this.d;
                icaVar = this.c;
                lcaVar = this.b;
                nr5 nr5Var2 = this.a;
                k0f.b(obj);
                odaVar = odaVar2;
                nr5Var = nr5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = nr5Var.a;
                String str32 = nr5Var.b;
                icaVar.getClass();
                gj4Var.getClass();
                fcaVar.getClass();
                odaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = fcaVar.a;
                String str52 = fcaVar.b;
                int i22 = fcaVar.c;
                long j2 = fcaVar.d;
                cz2Var = (cz2) map2.get(vca.b);
                b73 b73Var22 = b73.d;
                b73 b73Var32 = b73.c;
                b73 b73Var42 = b73.b;
                if (cz2Var != null) {
                    str = str32;
                    b73Var = b73Var42;
                } else {
                    str = str32;
                    b73Var = cz2Var.a.a() ? b73Var32 : b73Var22;
                }
                cz2Var2 = (cz2) map2.get(vca.a);
                if (cz2Var2 != null) {
                    b73Var22 = b73Var42;
                } else if (cz2Var2.a.a()) {
                    b73Var22 = b73Var32;
                }
                hca hcaVar2 = new hca(new nca(str42, str52, i22, j2, new c73(b73Var, b73Var22, odaVar.a()), str22, str), ica.a(gj4Var));
                int i32 = lca.g;
                lcaVar.getClass();
                try {
                    lcaVar.d.a(hcaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return xbc.a;
            }
            k0f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            oj4 oj4Var = lcaVar.b;
            this.h = (byte) 2;
            B = nr5.c.B(oj4Var, this);
        }
        return xbc.a;
    }
}
