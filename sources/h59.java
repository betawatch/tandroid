// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h59 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p59 b;
    public final /* synthetic */ String c;

    public /* synthetic */ h59(p59 p59Var, String str, byte b) {
        this.a = b;
        this.b = p59Var;
        this.c = str;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        p59 p59Var = this.b;
        z39 z39Var = (z39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(p59Var.d, str)) {
                    boolean z = p59Var.u0 == null;
                    p59Var.u0 = z39Var;
                    if (!p59Var.w0) {
                        if (!z) {
                            p59Var.i1(z39Var);
                            break;
                        } else {
                            p59Var.t0.a(z39Var);
                            p59Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(p59Var.e, str)) {
                    p59Var.v0 = z39Var;
                    if (p59Var.w0 && p59Var.x0 && p59Var.B0) {
                        p59Var.B0 = false;
                        p59Var.A0 = System.currentTimeMillis() + 60000;
                        p59Var.C2 = -1;
                    }
                    if (p59Var.w0) {
                        p59Var.i1(z39Var);
                        break;
                    }
                }
                break;
        }
    }
}
