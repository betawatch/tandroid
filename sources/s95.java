// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s95 implements yjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ s95(aa5 aa5Var, x95 x95Var, i75 i75Var, boolean z, v75 v75Var) {
        this.c = aa5Var;
        this.d = x95Var;
        this.e = i75Var;
        this.b = z;
        this.f = v75Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                aa5 aa5Var = (aa5) obj5;
                x95 x95Var = (x95) obj4;
                i75 i75Var = (i75) obj3;
                v75 v75Var = (v75) obj2;
                byte[] bArr = (byte[]) obj;
                if (!aa5Var.i(x95Var) && aa5Var.A(x95Var)) {
                    foe foeVar = new foe();
                    foeVar.session_id = x95Var.a.id;
                    foeVar.msg_id = x95Var.b;
                    foeVar.app_request_id = x95Var.d;
                    boolean z = this.b;
                    foeVar.declined = z;
                    foeVar.challenge_answer = bArr;
                    aa5Var.f.sendRequestTyped(foeVar, new mc((byte) 0), new r95(aa5Var, bArr, x95Var, i75Var, z, v75Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    i75Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                zxa zxaVar = (zxa) obj5;
                t11 t11Var = (t11) obj4;
                Runnable runnable = (Runnable) obj3;
                bf bfVar = (bf) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    t11Var.c(false);
                    bfVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    zhf h = zhf.h(zxaVar.a);
                    h.y = null;
                    h.u(false);
                    zxaVar.a2(this.b, t11Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ s95(zxa zxaVar, boolean z, t11 t11Var, Runnable runnable, bf bfVar) {
        this.c = zxaVar;
        this.b = z;
        this.d = t11Var;
        this.e = runnable;
        this.f = bfVar;
    }
}
