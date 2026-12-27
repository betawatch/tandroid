// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lra extends uyb implements j15 {
    public t26 a;
    public nra b;
    public kra c;
    public xq4 d;
    public hra e;
    public rsa f;
    public byte h;
    public final /* synthetic */ nra n;
    public final /* synthetic */ hra r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lra(nra nraVar, hra hraVar, o13 o13Var) {
        super(2, o13Var);
        this.n = nraVar;
        this.r = hraVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new lra(this.n, this.r, o13Var);
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        return ((lra) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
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
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object g;
        t26 t26Var;
        kra kraVar;
        xq4 xq4Var;
        rsa rsaVar;
        Object b;
        hra hraVar;
        i33 i33Var;
        String str;
        ob3 ob3Var;
        i33 i33Var2;
        byte b2 = this.h;
        nra nraVar = this.n;
        k23 k23Var = k23.a;
        if (b2 == 0) {
            c4h.b(obj);
            this.h = (byte) 1;
            int i = nra.g;
            a = nraVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    c4h.b(obj);
                    g = obj;
                    t26Var = (t26) g;
                    kraVar = kra.a;
                    xq4Var = nraVar.a;
                    rsaVar = nraVar.c;
                    bs4 bs4Var = bs4.a;
                    this.a = t26Var;
                    this.b = nraVar;
                    this.c = kraVar;
                    this.d = xq4Var;
                    hra hraVar2 = this.r;
                    this.e = hraVar2;
                    this.f = rsaVar;
                    this.h = (byte) 3;
                    b = bs4Var.b(this);
                    if (b != k23Var) {
                        hraVar = hraVar2;
                        Map map = (Map) b;
                        String str2 = t26Var.a;
                        String str3 = t26Var.b;
                        kraVar.getClass();
                        xq4Var.getClass();
                        hraVar.getClass();
                        rsaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = hraVar.a;
                        String str5 = hraVar.b;
                        int i2 = hraVar.c;
                        long j = hraVar.d;
                        i33Var = (i33) map.get(xra.b);
                        ob3 ob3Var2 = ob3.d;
                        ob3 ob3Var3 = ob3.c;
                        ob3 ob3Var4 = ob3.b;
                        if (i33Var != null) {
                        }
                        i33Var2 = (i33) map.get(xra.a);
                        if (i33Var2 != null) {
                        }
                        jra jraVar = new jra(new pra(str4, str5, i2, j, new pb3(ob3Var, ob3Var2, rsaVar.a()), str2, str), kra.a(xq4Var));
                        int i3 = nra.g;
                        nraVar.getClass();
                        nraVar.d.a(jraVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return fce.a;
                    }
                    return k23Var;
                }
                if (b2 != 3) {
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rsa rsaVar2 = this.f;
                hraVar = this.e;
                xq4Var = this.d;
                kraVar = this.c;
                nraVar = this.b;
                t26 t26Var2 = this.a;
                c4h.b(obj);
                rsaVar = rsaVar2;
                t26Var = t26Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = t26Var.a;
                String str32 = t26Var.b;
                kraVar.getClass();
                xq4Var.getClass();
                hraVar.getClass();
                rsaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = hraVar.a;
                String str52 = hraVar.b;
                int i22 = hraVar.c;
                long j2 = hraVar.d;
                i33Var = (i33) map2.get(xra.b);
                ob3 ob3Var22 = ob3.d;
                ob3 ob3Var32 = ob3.c;
                ob3 ob3Var42 = ob3.b;
                if (i33Var != null) {
                    str = str32;
                    ob3Var = ob3Var42;
                } else {
                    str = str32;
                    ob3Var = i33Var.a.a() ? ob3Var32 : ob3Var22;
                }
                i33Var2 = (i33) map2.get(xra.a);
                if (i33Var2 != null) {
                    ob3Var22 = ob3Var42;
                } else if (i33Var2.a.a()) {
                    ob3Var22 = ob3Var32;
                }
                jra jraVar2 = new jra(new pra(str42, str52, i22, j2, new pb3(ob3Var, ob3Var22, rsaVar.a()), str22, str), kra.a(xq4Var));
                int i32 = nra.g;
                nraVar.getClass();
                try {
                    nraVar.d.a(jraVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return fce.a;
            }
            c4h.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            gr4 gr4Var = nraVar.b;
            this.h = (byte) 2;
            g = t26.c.g(gr4Var, this);
        }
        return fce.a;
    }
}
