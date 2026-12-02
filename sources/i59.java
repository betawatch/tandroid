// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i59 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q59 b;
    public final /* synthetic */ String c;

    public /* synthetic */ i59(q59 q59Var, String str, byte b) {
        this.a = b;
        this.b = q59Var;
        this.c = str;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        q59 q59Var = this.b;
        a49 a49Var = (a49) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(q59Var.d, str)) {
                    boolean z = q59Var.u0 == null;
                    q59Var.u0 = a49Var;
                    if (!q59Var.w0) {
                        if (!z) {
                            q59Var.i1(a49Var);
                            break;
                        } else {
                            q59Var.t0.a(a49Var);
                            q59Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(q59Var.e, str)) {
                    q59Var.v0 = a49Var;
                    if (q59Var.w0 && q59Var.x0 && q59Var.B0) {
                        q59Var.B0 = false;
                        q59Var.A0 = System.currentTimeMillis() + 60000;
                        q59Var.C2 = -1;
                    }
                    if (q59Var.w0) {
                        q59Var.i1(a49Var);
                        break;
                    }
                }
                break;
        }
    }
}
