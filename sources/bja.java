// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bja extends zpb implements gw4 {
    public ww5 a;
    public dja b;
    public aja c;
    public im4 d;
    public xia e;
    public hka f;
    public byte h;
    public final /* synthetic */ dja n;
    public final /* synthetic */ xia r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bja(dja djaVar, xia xiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = djaVar;
        this.r = xiaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new bja(this.n, this.r, qz2Var);
    }

    @Override // gw4
    public final Object invoke(Object obj, Object obj2) {
        return ((bja) create((l03) obj, (qz2) obj2)).invokeSuspend(mjc.a);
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
        ww5 ww5Var;
        aja ajaVar;
        im4 im4Var;
        hka hkaVar;
        Object b;
        xia xiaVar;
        k13 k13Var;
        String str;
        n93 n93Var;
        k13 k13Var2;
        byte b2 = this.h;
        dja djaVar = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            a9f.b(obj);
            this.h = (byte) 1;
            int i = dja.g;
            a = djaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    a9f.b(obj);
                    B = obj;
                    ww5Var = (ww5) B;
                    ajaVar = aja.a;
                    im4Var = djaVar.a;
                    hkaVar = djaVar.c;
                    ln4 ln4Var = ln4.a;
                    this.a = ww5Var;
                    this.b = djaVar;
                    this.c = ajaVar;
                    this.d = im4Var;
                    xia xiaVar2 = this.r;
                    this.e = xiaVar2;
                    this.f = hkaVar;
                    this.h = (byte) 3;
                    b = ln4Var.b(this);
                    if (b != m03Var) {
                        xiaVar = xiaVar2;
                        Map map = (Map) b;
                        String str2 = ww5Var.a;
                        String str3 = ww5Var.b;
                        ajaVar.getClass();
                        im4Var.getClass();
                        xiaVar.getClass();
                        hkaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = xiaVar.a;
                        String str5 = xiaVar.b;
                        int i2 = xiaVar.c;
                        long j = xiaVar.d;
                        k13Var = (k13) map.get(oja.b);
                        n93 n93Var2 = n93.d;
                        n93 n93Var3 = n93.c;
                        n93 n93Var4 = n93.b;
                        if (k13Var != null) {
                        }
                        k13Var2 = (k13) map.get(oja.a);
                        if (k13Var2 != null) {
                        }
                        zia ziaVar = new zia(new fja(str4, str5, i2, j, new o93(n93Var, n93Var2, hkaVar.a()), str2, str), aja.a(im4Var));
                        int i3 = dja.g;
                        djaVar.getClass();
                        djaVar.d.a(ziaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return mjc.a;
                    }
                    return m03Var;
                }
                if (b2 != 3) {
                    prb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hka hkaVar2 = this.f;
                xiaVar = this.e;
                im4Var = this.d;
                ajaVar = this.c;
                djaVar = this.b;
                ww5 ww5Var2 = this.a;
                a9f.b(obj);
                hkaVar = hkaVar2;
                ww5Var = ww5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = ww5Var.a;
                String str32 = ww5Var.b;
                ajaVar.getClass();
                im4Var.getClass();
                xiaVar.getClass();
                hkaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = xiaVar.a;
                String str52 = xiaVar.b;
                int i22 = xiaVar.c;
                long j2 = xiaVar.d;
                k13Var = (k13) map2.get(oja.b);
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
                k13Var2 = (k13) map2.get(oja.a);
                if (k13Var2 != null) {
                    n93Var22 = n93Var42;
                } else if (k13Var2.a.a()) {
                    n93Var22 = n93Var32;
                }
                zia ziaVar2 = new zia(new fja(str42, str52, i22, j2, new o93(n93Var, n93Var22, hkaVar.a()), str22, str), aja.a(im4Var));
                int i32 = dja.g;
                djaVar.getClass();
                try {
                    djaVar.d.a(ziaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return mjc.a;
            }
            a9f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            rm4 rm4Var = djaVar.b;
            this.h = (byte) 2;
            B = ww5.c.B(rm4Var, this);
        }
        return mjc.a;
    }
}
