// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class eja extends fqb implements jw4 {
    public zw5 a;
    public gja b;
    public dja c;
    public jm4 d;
    public aja e;
    public kka f;
    public byte h;
    public final /* synthetic */ gja n;
    public final /* synthetic */ aja r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eja(gja gjaVar, aja ajaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = gjaVar;
        this.r = ajaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new eja(this.n, this.r, qz2Var);
    }

    @Override // jw4
    public final Object invoke(Object obj, Object obj2) {
        return ((eja) create((l03) obj, (qz2) obj2)).invokeSuspend(qjc.a);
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
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object B;
        zw5 zw5Var;
        dja djaVar;
        jm4 jm4Var;
        kka kkaVar;
        Object b;
        aja ajaVar;
        k13 k13Var;
        String str;
        n93 n93Var;
        k13 k13Var2;
        byte b2 = this.h;
        gja gjaVar = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            e9f.b(obj);
            this.h = (byte) 1;
            int i = gja.g;
            a = gjaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    e9f.b(obj);
                    B = obj;
                    zw5Var = (zw5) B;
                    djaVar = dja.a;
                    jm4Var = gjaVar.a;
                    kkaVar = gjaVar.c;
                    mn4 mn4Var = mn4.a;
                    this.a = zw5Var;
                    this.b = gjaVar;
                    this.c = djaVar;
                    this.d = jm4Var;
                    aja ajaVar2 = this.r;
                    this.e = ajaVar2;
                    this.f = kkaVar;
                    this.h = (byte) 3;
                    b = mn4Var.b(this);
                    if (b != m03Var) {
                        ajaVar = ajaVar2;
                        Map map = (Map) b;
                        String str2 = zw5Var.a;
                        String str3 = zw5Var.b;
                        djaVar.getClass();
                        jm4Var.getClass();
                        ajaVar.getClass();
                        kkaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = ajaVar.a;
                        String str5 = ajaVar.b;
                        int i2 = ajaVar.c;
                        long j = ajaVar.d;
                        k13Var = (k13) map.get(rja.b);
                        n93 n93Var2 = n93.d;
                        n93 n93Var3 = n93.c;
                        n93 n93Var4 = n93.b;
                        if (k13Var != null) {
                        }
                        k13Var2 = (k13) map.get(rja.a);
                        if (k13Var2 != null) {
                        }
                        cja cjaVar = new cja(new ija(str4, str5, i2, j, new o93(n93Var, n93Var2, kkaVar.a()), str2, str), dja.a(jm4Var));
                        int i3 = gja.g;
                        gjaVar.getClass();
                        gjaVar.d.a(cjaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return qjc.a;
                    }
                    return m03Var;
                }
                if (b2 != 3) {
                    vrb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kka kkaVar2 = this.f;
                ajaVar = this.e;
                jm4Var = this.d;
                djaVar = this.c;
                gjaVar = this.b;
                zw5 zw5Var2 = this.a;
                e9f.b(obj);
                kkaVar = kkaVar2;
                zw5Var = zw5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = zw5Var.a;
                String str32 = zw5Var.b;
                djaVar.getClass();
                jm4Var.getClass();
                ajaVar.getClass();
                kkaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = ajaVar.a;
                String str52 = ajaVar.b;
                int i22 = ajaVar.c;
                long j2 = ajaVar.d;
                k13Var = (k13) map2.get(rja.b);
                n93 n93Var22 = n93.d;
                n93 n93Var32 = n93.c;
                n93 n93Var42 = n93.b;
                if (k13Var != null) {
                    str = str32;
                    n93Var = n93Var42;
                } else {
                    str = str32;
                    n93Var = k13Var.a.a() ? n93Var32 : n93Var22;
                }
                k13Var2 = (k13) map2.get(rja.a);
                if (k13Var2 != null) {
                    n93Var22 = n93Var42;
                } else if (k13Var2.a.a()) {
                    n93Var22 = n93Var32;
                }
                cja cjaVar2 = new cja(new ija(str42, str52, i22, j2, new o93(n93Var, n93Var22, kkaVar.a()), str22, str), dja.a(jm4Var));
                int i32 = gja.g;
                gjaVar.getClass();
                try {
                    gjaVar.d.a(cjaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return qjc.a;
            }
            e9f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            sm4 sm4Var = gjaVar.b;
            this.h = (byte) 2;
            B = zw5.c.B(sm4Var, this);
        }
        return qjc.a;
    }
}
