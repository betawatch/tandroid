// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ifa extends tlb implements zu4 {
    public gu5 a;
    public kfa b;
    public hfa c;
    public bl4 d;
    public efa e;
    public nga f;
    public byte h;
    public final /* synthetic */ kfa n;
    public final /* synthetic */ efa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ifa(kfa kfaVar, efa efaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = kfaVar;
        this.r = efaVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new ifa(this.n, this.r, wy2Var);
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        return ((ifa) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffc.a);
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
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object C;
        gu5 gu5Var;
        hfa hfaVar;
        bl4 bl4Var;
        nga ngaVar;
        Object b;
        efa efaVar;
        q03 q03Var;
        String str;
        r83 r83Var;
        q03 q03Var2;
        byte b2 = this.h;
        kfa kfaVar = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            j4f.b(obj);
            this.h = (byte) 1;
            int i = kfa.g;
            a = kfaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    j4f.b(obj);
                    C = obj;
                    gu5Var = (gu5) C;
                    hfaVar = hfa.a;
                    bl4Var = kfaVar.a;
                    ngaVar = kfaVar.c;
                    gm4 gm4Var = gm4.a;
                    this.a = gu5Var;
                    this.b = kfaVar;
                    this.c = hfaVar;
                    this.d = bl4Var;
                    efa efaVar2 = this.r;
                    this.e = efaVar2;
                    this.f = ngaVar;
                    this.h = (byte) 3;
                    b = gm4Var.b(this);
                    if (b != sz2Var) {
                        efaVar = efaVar2;
                        Map map = (Map) b;
                        String str2 = gu5Var.a;
                        String str3 = gu5Var.b;
                        hfaVar.getClass();
                        bl4Var.getClass();
                        efaVar.getClass();
                        ngaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = efaVar.a;
                        String str5 = efaVar.b;
                        int i2 = efaVar.c;
                        long j = efaVar.d;
                        q03Var = (q03) map.get(ufa.b);
                        r83 r83Var2 = r83.d;
                        r83 r83Var3 = r83.c;
                        r83 r83Var4 = r83.b;
                        if (q03Var != null) {
                        }
                        q03Var2 = (q03) map.get(ufa.a);
                        if (q03Var2 != null) {
                        }
                        gfa gfaVar = new gfa(new mfa(str4, str5, i2, j, new s83(r83Var, r83Var2, ngaVar.a()), str2, str), hfa.a(bl4Var));
                        int i3 = kfa.g;
                        kfaVar.getClass();
                        kfaVar.d.a(gfaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return ffc.a;
                    }
                    return sz2Var;
                }
                if (b2 != 3) {
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                nga ngaVar2 = this.f;
                efaVar = this.e;
                bl4Var = this.d;
                hfaVar = this.c;
                kfaVar = this.b;
                gu5 gu5Var2 = this.a;
                j4f.b(obj);
                ngaVar = ngaVar2;
                gu5Var = gu5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = gu5Var.a;
                String str32 = gu5Var.b;
                hfaVar.getClass();
                bl4Var.getClass();
                efaVar.getClass();
                ngaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = efaVar.a;
                String str52 = efaVar.b;
                int i22 = efaVar.c;
                long j2 = efaVar.d;
                q03Var = (q03) map2.get(ufa.b);
                r83 r83Var22 = r83.d;
                r83 r83Var32 = r83.c;
                r83 r83Var42 = r83.b;
                if (q03Var != null) {
                    str = str32;
                    r83Var = r83Var42;
                } else {
                    str = str32;
                    r83Var = q03Var.a.a() ? r83Var32 : r83Var22;
                }
                q03Var2 = (q03) map2.get(ufa.a);
                if (q03Var2 != null) {
                    r83Var22 = r83Var42;
                } else if (q03Var2.a.a()) {
                    r83Var22 = r83Var32;
                }
                gfa gfaVar2 = new gfa(new mfa(str42, str52, i22, j2, new s83(r83Var, r83Var22, ngaVar.a()), str22, str), hfa.a(bl4Var));
                int i32 = kfa.g;
                kfaVar.getClass();
                try {
                    kfaVar.d.a(gfaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return ffc.a;
            }
            j4f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            kl4 kl4Var = kfaVar.b;
            this.h = (byte) 2;
            C = gu5.c.C(kl4Var, this);
        }
        return ffc.a;
    }
}
