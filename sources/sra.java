// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sra extends bzb implements o15 {
    public z26 a;
    public ura b;
    public rra c;
    public fr4 d;
    public ora e;
    public ysa f;
    public byte h;
    public final /* synthetic */ ura n;
    public final /* synthetic */ ora r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sra(ura uraVar, ora oraVar, v13 v13Var) {
        super(2, v13Var);
        this.n = uraVar;
        this.r = oraVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new sra(this.n, this.r, v13Var);
    }

    @Override // o15
    public final Object invoke(Object obj, Object obj2) {
        return ((sra) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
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
        z26 z26Var;
        rra rraVar;
        fr4 fr4Var;
        ysa ysaVar;
        Object b;
        ora oraVar;
        p33 p33Var;
        String str;
        vb3 vb3Var;
        p33 p33Var2;
        byte b2 = this.h;
        ura uraVar = this.n;
        r23 r23Var = r23.a;
        if (b2 == 0) {
            blf.b(obj);
            this.h = (byte) 1;
            int i = ura.g;
            a = uraVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    blf.b(obj);
                    d = obj;
                    z26Var = (z26) d;
                    rraVar = rra.a;
                    fr4Var = uraVar.a;
                    ysaVar = uraVar.c;
                    is4 is4Var = is4.a;
                    this.a = z26Var;
                    this.b = uraVar;
                    this.c = rraVar;
                    this.d = fr4Var;
                    ora oraVar2 = this.r;
                    this.e = oraVar2;
                    this.f = ysaVar;
                    this.h = (byte) 3;
                    b = is4Var.b(this);
                    if (b != r23Var) {
                        oraVar = oraVar2;
                        Map map = (Map) b;
                        String str2 = z26Var.a;
                        String str3 = z26Var.b;
                        rraVar.getClass();
                        fr4Var.getClass();
                        oraVar.getClass();
                        ysaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = oraVar.a;
                        String str5 = oraVar.b;
                        int i2 = oraVar.c;
                        long j = oraVar.d;
                        p33Var = (p33) map.get(esa.b);
                        vb3 vb3Var2 = vb3.d;
                        vb3 vb3Var3 = vb3.c;
                        vb3 vb3Var4 = vb3.b;
                        if (p33Var != null) {
                        }
                        p33Var2 = (p33) map.get(esa.a);
                        if (p33Var2 != null) {
                        }
                        qra qraVar = new qra(new wra(str4, str5, i2, j, new wb3(vb3Var, vb3Var2, ysaVar.a()), str2, str), rra.a(fr4Var));
                        int i3 = ura.g;
                        uraVar.getClass();
                        uraVar.d.a(qraVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return etc.a;
                    }
                    return r23Var;
                }
                if (b2 != 3) {
                    qac.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ysa ysaVar2 = this.f;
                oraVar = this.e;
                fr4Var = this.d;
                rraVar = this.c;
                uraVar = this.b;
                z26 z26Var2 = this.a;
                blf.b(obj);
                ysaVar = ysaVar2;
                z26Var = z26Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = z26Var.a;
                String str32 = z26Var.b;
                rraVar.getClass();
                fr4Var.getClass();
                oraVar.getClass();
                ysaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = oraVar.a;
                String str52 = oraVar.b;
                int i22 = oraVar.c;
                long j2 = oraVar.d;
                p33Var = (p33) map2.get(esa.b);
                vb3 vb3Var22 = vb3.d;
                vb3 vb3Var32 = vb3.c;
                vb3 vb3Var42 = vb3.b;
                if (p33Var != null) {
                    str = str32;
                    vb3Var = vb3Var42;
                } else {
                    str = str32;
                    vb3Var = p33Var.a.a() ? vb3Var32 : vb3Var22;
                }
                p33Var2 = (p33) map2.get(esa.a);
                if (p33Var2 != null) {
                    vb3Var22 = vb3Var42;
                } else if (p33Var2.a.a()) {
                    vb3Var22 = vb3Var32;
                }
                qra qraVar2 = new qra(new wra(str42, str52, i22, j2, new wb3(vb3Var, vb3Var22, ysaVar.a()), str22, str), rra.a(fr4Var));
                int i32 = ura.g;
                uraVar.getClass();
                try {
                    uraVar.d.a(qraVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return etc.a;
            }
            blf.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            or4 or4Var = uraVar.b;
            this.h = (byte) 2;
            d = z26.c.d(or4Var, this);
        }
        return etc.a;
    }
}
