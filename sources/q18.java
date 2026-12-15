// default package

import org.telegram.messenger.voip.OpusDred;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q18 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ uv7 b;
    public final /* synthetic */ qv7[] c;

    public /* synthetic */ q18(uv7 uv7Var, qv7[] qv7VarArr) {
        this.b = uv7Var;
        this.c = qv7VarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qv7[] qv7VarArr = this.c;
        uv7 uv7Var = this.b;
        switch (b) {
            case 0:
                qv7 qv7Var = qv7VarArr[0];
                if (qv7Var != null) {
                    uv7Var.n(qv7Var, 1);
                    qv7VarArr[0] = null;
                    break;
                }
                break;
            default:
                OpusDred.lambda$loadDocument$12(uv7Var, qv7VarArr);
                break;
        }
    }

    public /* synthetic */ q18(qv7[] qv7VarArr, uv7 uv7Var) {
        this.c = qv7VarArr;
        this.b = uv7Var;
    }
}
