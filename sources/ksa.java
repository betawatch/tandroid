// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ksa extends b0c implements k15 {
    public v26 a;
    public msa b;
    public jsa c;
    public yq4 d;
    public gsa e;
    public rta f;
    public byte h;
    public final /* synthetic */ msa n;
    public final /* synthetic */ gsa r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksa(msa msaVar, gsa gsaVar, p13 p13Var) {
        super(2, p13Var);
        this.n = msaVar;
        this.r = gsaVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new ksa(this.n, this.r, p13Var);
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        return ((ksa) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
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
        v26 v26Var;
        jsa jsaVar;
        yq4 yq4Var;
        rta rtaVar;
        Object b;
        gsa gsaVar;
        j33 j33Var;
        String str;
        pb3 pb3Var;
        j33 j33Var2;
        byte b2 = this.h;
        msa msaVar = this.n;
        l23 l23Var = l23.a;
        if (b2 == 0) {
            q5h.b(obj);
            this.h = (byte) 1;
            int i = msa.g;
            a = msaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    q5h.b(obj);
                    g = obj;
                    v26Var = (v26) g;
                    jsaVar = jsa.a;
                    yq4Var = msaVar.a;
                    rtaVar = msaVar.c;
                    cs4 cs4Var = cs4.a;
                    this.a = v26Var;
                    this.b = msaVar;
                    this.c = jsaVar;
                    this.d = yq4Var;
                    gsa gsaVar2 = this.r;
                    this.e = gsaVar2;
                    this.f = rtaVar;
                    this.h = (byte) 3;
                    b = cs4Var.b(this);
                    if (b != l23Var) {
                        gsaVar = gsaVar2;
                        Map map = (Map) b;
                        String str2 = v26Var.a;
                        String str3 = v26Var.b;
                        jsaVar.getClass();
                        yq4Var.getClass();
                        gsaVar.getClass();
                        rtaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = gsaVar.a;
                        String str5 = gsaVar.b;
                        int i2 = gsaVar.c;
                        long j = gsaVar.d;
                        j33Var = (j33) map.get(wsa.b);
                        pb3 pb3Var2 = pb3.d;
                        pb3 pb3Var3 = pb3.c;
                        pb3 pb3Var4 = pb3.b;
                        if (j33Var != null) {
                        }
                        j33Var2 = (j33) map.get(wsa.a);
                        if (j33Var2 != null) {
                        }
                        isa isaVar = new isa(new osa(str4, str5, i2, j, new qb3(pb3Var, pb3Var2, rtaVar.a()), str2, str), jsa.a(yq4Var));
                        int i3 = msa.g;
                        msaVar.getClass();
                        msaVar.d.a(isaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return rde.a;
                    }
                    return l23Var;
                }
                if (b2 != 3) {
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rta rtaVar2 = this.f;
                gsaVar = this.e;
                yq4Var = this.d;
                jsaVar = this.c;
                msaVar = this.b;
                v26 v26Var2 = this.a;
                q5h.b(obj);
                rtaVar = rtaVar2;
                v26Var = v26Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = v26Var.a;
                String str32 = v26Var.b;
                jsaVar.getClass();
                yq4Var.getClass();
                gsaVar.getClass();
                rtaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = gsaVar.a;
                String str52 = gsaVar.b;
                int i22 = gsaVar.c;
                long j2 = gsaVar.d;
                j33Var = (j33) map2.get(wsa.b);
                pb3 pb3Var22 = pb3.d;
                pb3 pb3Var32 = pb3.c;
                pb3 pb3Var42 = pb3.b;
                if (j33Var != null) {
                    str = str32;
                    pb3Var = pb3Var42;
                } else {
                    str = str32;
                    pb3Var = j33Var.a.a() ? pb3Var32 : pb3Var22;
                }
                j33Var2 = (j33) map2.get(wsa.a);
                if (j33Var2 != null) {
                    pb3Var22 = pb3Var42;
                } else if (j33Var2.a.a()) {
                    pb3Var22 = pb3Var32;
                }
                isa isaVar2 = new isa(new osa(str42, str52, i22, j2, new qb3(pb3Var, pb3Var22, rtaVar.a()), str22, str), jsa.a(yq4Var));
                int i32 = msa.g;
                msaVar.getClass();
                try {
                    msaVar.d.a(isaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return rde.a;
            }
            q5h.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            hr4 hr4Var = msaVar.b;
            this.h = (byte) 2;
            g = v26.c.g(hr4Var, this);
        }
        return rde.a;
    }
}
