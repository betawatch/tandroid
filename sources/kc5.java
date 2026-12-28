// default package

import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc5 implements d8f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ kc5(sc5 sc5Var, pc5 pc5Var, aa5 aa5Var, boolean z, oa5 oa5Var) {
        this.c = sc5Var;
        this.d = pc5Var;
        this.e = aa5Var;
        this.b = z;
        this.f = oa5Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                sc5 sc5Var = (sc5) obj5;
                pc5 pc5Var = (pc5) obj4;
                aa5 aa5Var = (aa5) obj3;
                oa5 oa5Var = (oa5) obj2;
                byte[] bArr = (byte[]) obj;
                if (!sc5Var.i(pc5Var) && sc5Var.A(pc5Var)) {
                    ice iceVar = new ice();
                    iceVar.session_id = pc5Var.a.id;
                    iceVar.msg_id = pc5Var.b;
                    iceVar.app_request_id = pc5Var.d;
                    boolean z = this.b;
                    iceVar.declined = z;
                    iceVar.challenge_answer = bArr;
                    sc5Var.f.sendRequestTyped(iceVar, new lc((byte) 0), new jc5(sc5Var, bArr, pc5Var, aa5Var, z, oa5Var));
                    break;
                } else {
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                    }
                    aa5Var.a("Request expired or wallet changed");
                    break;
                }
            default:
                c3b c3bVar = (c3b) obj5;
                d21 d21Var = (d21) obj4;
                Runnable runnable = (Runnable) obj3;
                ze zeVar = (ze) obj2;
                if (!((Boolean) obj).booleanValue()) {
                    d21Var.c(false);
                    zeVar.dismiss();
                    runnable.run();
                    break;
                } else {
                    b6f h = b6f.h(c3bVar.a);
                    h.y = null;
                    h.u(false);
                    c3bVar.Z1(this.b, d21Var, runnable);
                    break;
                }
        }
    }

    public /* synthetic */ kc5(c3b c3bVar, boolean z, d21 d21Var, Runnable runnable, ze zeVar) {
        this.c = c3bVar;
        this.b = z;
        this.d = d21Var;
        this.e = runnable;
        this.f = zeVar;
    }
}
