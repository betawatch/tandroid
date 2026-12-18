// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class bra extends gyb implements l05 {
    public w16 a;
    public dra b;
    public ara c;
    public aq4 d;
    public xqa e;
    public gsa f;
    public byte h;
    public final /* synthetic */ dra n;
    public final /* synthetic */ xqa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bra(dra draVar, xqa xqaVar, v03 v03Var) {
        super(2, v03Var);
        this.n = draVar;
        this.r = xqaVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new bra(this.n, this.r, v03Var);
    }

    @Override // l05
    public final Object invoke(Object obj, Object obj2) {
        return ((bra) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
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
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object d;
        w16 w16Var;
        ara araVar;
        aq4 aq4Var;
        gsa gsaVar;
        Object b;
        xqa xqaVar;
        p23 p23Var;
        String str;
        ta3 ta3Var;
        p23 p23Var2;
        byte b2 = this.h;
        dra draVar = this.n;
        r13 r13Var = r13.a;
        if (b2 == 0) {
            wjf.b(obj);
            this.h = (byte) 1;
            int i = dra.g;
            a = draVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    wjf.b(obj);
                    d = obj;
                    w16Var = (w16) d;
                    araVar = ara.a;
                    aq4Var = draVar.a;
                    gsaVar = draVar.c;
                    er4 er4Var = er4.a;
                    this.a = w16Var;
                    this.b = draVar;
                    this.c = araVar;
                    this.d = aq4Var;
                    xqa xqaVar2 = this.r;
                    this.e = xqaVar2;
                    this.f = gsaVar;
                    this.h = (byte) 3;
                    b = er4Var.b(this);
                    if (b != r13Var) {
                        xqaVar = xqaVar2;
                        Map map = (Map) b;
                        String str2 = w16Var.a;
                        String str3 = w16Var.b;
                        araVar.getClass();
                        aq4Var.getClass();
                        xqaVar.getClass();
                        gsaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = xqaVar.a;
                        String str5 = xqaVar.b;
                        int i2 = xqaVar.c;
                        long j = xqaVar.d;
                        p23Var = (p23) map.get(nra.b);
                        ta3 ta3Var2 = ta3.d;
                        ta3 ta3Var3 = ta3.c;
                        ta3 ta3Var4 = ta3.b;
                        if (p23Var != null) {
                        }
                        p23Var2 = (p23) map.get(nra.a);
                        if (p23Var2 != null) {
                        }
                        zqa zqaVar = new zqa(new fra(str4, str5, i2, j, new ua3(ta3Var, ta3Var2, gsaVar.a()), str2, str), ara.a(aq4Var));
                        int i3 = dra.g;
                        draVar.getClass();
                        draVar.d.a(zqaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return fsc.a;
                    }
                    return r13Var;
                }
                if (b2 != 3) {
                    wzb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                gsa gsaVar2 = this.f;
                xqaVar = this.e;
                aq4Var = this.d;
                araVar = this.c;
                draVar = this.b;
                w16 w16Var2 = this.a;
                wjf.b(obj);
                gsaVar = gsaVar2;
                w16Var = w16Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = w16Var.a;
                String str32 = w16Var.b;
                araVar.getClass();
                aq4Var.getClass();
                xqaVar.getClass();
                gsaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = xqaVar.a;
                String str52 = xqaVar.b;
                int i22 = xqaVar.c;
                long j2 = xqaVar.d;
                p23Var = (p23) map2.get(nra.b);
                ta3 ta3Var22 = ta3.d;
                ta3 ta3Var32 = ta3.c;
                ta3 ta3Var42 = ta3.b;
                if (p23Var != null) {
                    str = str32;
                    ta3Var = ta3Var42;
                } else {
                    str = str32;
                    ta3Var = p23Var.a.a() ? ta3Var32 : ta3Var22;
                }
                p23Var2 = (p23) map2.get(nra.a);
                if (p23Var2 != null) {
                    ta3Var22 = ta3Var42;
                } else if (p23Var2.a.a()) {
                    ta3Var22 = ta3Var32;
                }
                zqa zqaVar2 = new zqa(new fra(str42, str52, i22, j2, new ua3(ta3Var, ta3Var22, gsaVar.a()), str22, str), ara.a(aq4Var));
                int i32 = dra.g;
                draVar.getClass();
                try {
                    draVar.d.a(zqaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return fsc.a;
            }
            wjf.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            jq4 jq4Var = draVar.b;
            this.h = (byte) 2;
            d = w16.c.d(jq4Var, this);
        }
        return fsc.a;
    }
}
