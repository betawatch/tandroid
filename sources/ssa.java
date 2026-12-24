// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ssa extends i0c implements q15 {
    public d36 a;
    public usa b;
    public rsa c;
    public hr4 d;
    public osa e;
    public yta f;
    public byte h;
    public final /* synthetic */ usa n;
    public final /* synthetic */ osa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ssa(usa usaVar, osa osaVar, x13 x13Var) {
        super(2, x13Var);
        this.n = usaVar;
        this.r = osaVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new ssa(this.n, this.r, x13Var);
    }

    @Override // q15
    public final Object invoke(Object obj, Object obj2) {
        return ((ssa) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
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
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object d;
        d36 d36Var;
        rsa rsaVar;
        hr4 hr4Var;
        yta ytaVar;
        Object b;
        osa osaVar;
        r33 r33Var;
        String str;
        xb3 xb3Var;
        r33 r33Var2;
        byte b2 = this.h;
        usa usaVar = this.n;
        t23 t23Var = t23.a;
        if (b2 == 0) {
            jmf.b(obj);
            this.h = (byte) 1;
            int i = usa.g;
            a = usaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    jmf.b(obj);
                    d = obj;
                    d36Var = (d36) d;
                    rsaVar = rsa.a;
                    hr4Var = usaVar.a;
                    ytaVar = usaVar.c;
                    ks4 ks4Var = ks4.a;
                    this.a = d36Var;
                    this.b = usaVar;
                    this.c = rsaVar;
                    this.d = hr4Var;
                    osa osaVar2 = this.r;
                    this.e = osaVar2;
                    this.f = ytaVar;
                    this.h = (byte) 3;
                    b = ks4Var.b(this);
                    if (b != t23Var) {
                        osaVar = osaVar2;
                        Map map = (Map) b;
                        String str2 = d36Var.a;
                        String str3 = d36Var.b;
                        rsaVar.getClass();
                        hr4Var.getClass();
                        osaVar.getClass();
                        ytaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = osaVar.a;
                        String str5 = osaVar.b;
                        int i2 = osaVar.c;
                        long j = osaVar.d;
                        r33Var = (r33) map.get(eta.b);
                        xb3 xb3Var2 = xb3.d;
                        xb3 xb3Var3 = xb3.c;
                        xb3 xb3Var4 = xb3.b;
                        if (r33Var != null) {
                        }
                        r33Var2 = (r33) map.get(eta.a);
                        if (r33Var2 != null) {
                        }
                        qsa qsaVar = new qsa(new wsa(str4, str5, i2, j, new yb3(xb3Var, xb3Var2, ytaVar.a()), str2, str), rsa.a(hr4Var));
                        int i3 = usa.g;
                        usaVar.getClass();
                        usaVar.d.a(qsaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return nuc.a;
                    }
                    return t23Var;
                }
                if (b2 != 3) {
                    w5c.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yta ytaVar2 = this.f;
                osaVar = this.e;
                hr4Var = this.d;
                rsaVar = this.c;
                usaVar = this.b;
                d36 d36Var2 = this.a;
                jmf.b(obj);
                ytaVar = ytaVar2;
                d36Var = d36Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = d36Var.a;
                String str32 = d36Var.b;
                rsaVar.getClass();
                hr4Var.getClass();
                osaVar.getClass();
                ytaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = osaVar.a;
                String str52 = osaVar.b;
                int i22 = osaVar.c;
                long j2 = osaVar.d;
                r33Var = (r33) map2.get(eta.b);
                xb3 xb3Var22 = xb3.d;
                xb3 xb3Var32 = xb3.c;
                xb3 xb3Var42 = xb3.b;
                if (r33Var != null) {
                    str = str32;
                    xb3Var = xb3Var42;
                } else {
                    str = str32;
                    xb3Var = r33Var.a.a() ? xb3Var32 : xb3Var22;
                }
                r33Var2 = (r33) map2.get(eta.a);
                if (r33Var2 != null) {
                    xb3Var22 = xb3Var42;
                } else if (r33Var2.a.a()) {
                    xb3Var22 = xb3Var32;
                }
                qsa qsaVar2 = new qsa(new wsa(str42, str52, i22, j2, new yb3(xb3Var, xb3Var22, ytaVar.a()), str22, str), rsa.a(hr4Var));
                int i32 = usa.g;
                usaVar.getClass();
                try {
                    usaVar.d.a(qsaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return nuc.a;
            }
            jmf.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            qr4 qr4Var = usaVar.b;
            this.h = (byte) 2;
            d = d36.c.d(qr4Var, this);
        }
        return nuc.a;
    }
}
