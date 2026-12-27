// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ng5 implements ege {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ng5(ug5 ug5Var, rg5 rg5Var, de5 de5Var, boolean z, qe5 qe5Var) {
        this.c = ug5Var;
        this.d = rg5Var;
        this.e = de5Var;
        this.b = z;
        this.f = qe5Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                ug5 ug5Var = (ug5) obj5;
                rg5 rg5Var = (rg5) obj4;
                de5 de5Var = (de5) obj3;
                qe5 qe5Var = (qe5) obj2;
                byte[] bArr = (byte[]) obj;
                if (!ug5Var.i(rg5Var) && ug5Var.A(rg5Var)) {
                    ejd ejdVar = new ejd();
                    ejdVar.session_id = rg5Var.a.id;
                    ejdVar.msg_id = rg5Var.b;
                    ejdVar.app_request_id = rg5Var.d;
                    boolean z = this.b;
                    ejdVar.declined = z;
                    ejdVar.challenge_answer = bArr;
                    ug5Var.f.sendRequestTyped(ejdVar, new oc(b2), new mg5(ug5Var, bArr, rg5Var, de5Var, z, qe5Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    de5Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                hdb hdbVar = (hdb) obj5;
                e31 e31Var = (e31) obj4;
                Runnable runnable = (Runnable) obj3;
                df dfVar = (df) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    e31Var.c(false);
                    dfVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    aee h = aee.h(hdbVar.a);
                    h.y = null;
                    h.u(false);
                    hdbVar.Z1(this.b, e31Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ ng5(hdb hdbVar, boolean z, e31 e31Var, Runnable runnable, df dfVar) {
        this.c = hdbVar;
        this.b = z;
        this.d = e31Var;
        this.e = runnable;
        this.f = dfVar;
    }
}
