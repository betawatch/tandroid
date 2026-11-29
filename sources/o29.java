// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o29 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w29 b;
    public final /* synthetic */ String c;

    public /* synthetic */ o29(w29 w29Var, String str, byte b) {
        this.a = b;
        this.b = w29Var;
        this.c = str;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        w29 w29Var = this.b;
        g19 g19Var = (g19) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(w29Var.d, str)) {
                    boolean z = w29Var.u0 == null;
                    w29Var.u0 = g19Var;
                    if (!w29Var.w0) {
                        if (!z) {
                            w29Var.i1(g19Var);
                            break;
                        } else {
                            w29Var.t0.a(g19Var);
                            w29Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(w29Var.e, str)) {
                    w29Var.v0 = g19Var;
                    if (w29Var.w0 && w29Var.x0 && w29Var.B0) {
                        w29Var.B0 = false;
                        w29Var.A0 = System.currentTimeMillis() + 60000;
                        w29Var.C2 = -1;
                    }
                    if (w29Var.w0) {
                        w29Var.i1(g19Var);
                        break;
                    }
                }
                break;
        }
    }
}
