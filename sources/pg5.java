// default package

import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pg5 implements qhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ pg5(wg5 wg5Var, tg5 tg5Var, ee5 ee5Var, boolean z, re5 re5Var) {
        this.c = wg5Var;
        this.d = tg5Var;
        this.e = ee5Var;
        this.b = z;
        this.f = re5Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                wg5 wg5Var = (wg5) obj5;
                tg5 tg5Var = (tg5) obj4;
                ee5 ee5Var = (ee5) obj3;
                re5 re5Var = (re5) obj2;
                byte[] bArr = (byte[]) obj;
                if (!wg5Var.i(tg5Var) && wg5Var.A(tg5Var)) {
                    okd okdVar = new okd();
                    okdVar.session_id = tg5Var.a.id;
                    okdVar.msg_id = tg5Var.b;
                    okdVar.app_request_id = tg5Var.d;
                    boolean z = this.b;
                    okdVar.declined = z;
                    okdVar.challenge_answer = bArr;
                    wg5Var.f.sendRequestTyped(okdVar, new oc(b2), new og5(wg5Var, bArr, tg5Var, ee5Var, z, re5Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    ee5Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                geb gebVar = (geb) obj5;
                f31 f31Var = (f31) obj4;
                Runnable runnable = (Runnable) obj3;
                df dfVar = (df) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    f31Var.c(false);
                    dfVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    mfe h = mfe.h(gebVar.a);
                    h.y = null;
                    h.u(false);
                    gebVar.Z1(this.b, f31Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ pg5(geb gebVar, boolean z, f31 f31Var, Runnable runnable, df dfVar) {
        this.c = gebVar;
        this.b = z;
        this.d = f31Var;
        this.e = runnable;
        this.f = dfVar;
    }
}
