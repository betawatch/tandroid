// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r69 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z69 b;
    public final /* synthetic */ String c;

    public /* synthetic */ r69(z69 z69Var, String str, byte b) {
        this.a = b;
        this.b = z69Var;
        this.c = str;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        z69 z69Var = this.b;
        k59 k59Var = (k59) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(z69Var.d, str)) {
                    boolean z = z69Var.u0 == null;
                    z69Var.u0 = k59Var;
                    if (!z69Var.w0) {
                        if (!z) {
                            z69Var.i1(k59Var);
                            break;
                        } else {
                            z69Var.t0.a(k59Var);
                            z69Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(z69Var.e, str)) {
                    z69Var.v0 = k59Var;
                    if (z69Var.w0 && z69Var.x0 && z69Var.B0) {
                        z69Var.B0 = false;
                        z69Var.A0 = System.currentTimeMillis() + 60000;
                        z69Var.C2 = -1;
                    }
                    if (z69Var.w0) {
                        z69Var.i1(k59Var);
                        break;
                    }
                }
                break;
        }
    }
}
