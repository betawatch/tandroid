// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r49 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z49 b;
    public final /* synthetic */ String c;

    public /* synthetic */ r49(z49 z49Var, String str, byte b) {
        this.a = b;
        this.b = z49Var;
        this.c = str;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        z49 z49Var = this.b;
        j39 j39Var = (j39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(z49Var.d, str)) {
                    boolean z = z49Var.u0 == null;
                    z49Var.u0 = j39Var;
                    if (!z49Var.w0) {
                        if (!z) {
                            z49Var.i1(j39Var);
                            break;
                        } else {
                            z49Var.t0.a(j39Var);
                            z49Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(z49Var.e, str)) {
                    z49Var.v0 = j39Var;
                    if (z49Var.w0 && z49Var.x0 && z49Var.B0) {
                        z49Var.B0 = false;
                        z49Var.A0 = System.currentTimeMillis() + 60000;
                        z49Var.C2 = -1;
                    }
                    if (z49Var.w0) {
                        z49Var.i1(j39Var);
                        break;
                    }
                }
                break;
        }
    }
}
