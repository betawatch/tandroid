// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b99 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j99 b;
    public final /* synthetic */ String c;

    public /* synthetic */ b99(j99 j99Var, String str, byte b) {
        this.a = b;
        this.b = j99Var;
        this.c = str;
    }

    @Override // xmc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        j99 j99Var = this.b;
        u79 u79Var = (u79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(j99Var.d, str)) {
                    boolean z = j99Var.u0 == null;
                    j99Var.u0 = u79Var;
                    if (!j99Var.w0) {
                        if (!z) {
                            j99Var.i1(u79Var);
                            break;
                        } else {
                            j99Var.t0.a(u79Var);
                            j99Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(j99Var.e, str)) {
                    j99Var.v0 = u79Var;
                    if (j99Var.w0 && j99Var.x0 && j99Var.B0) {
                        j99Var.B0 = false;
                        j99Var.A0 = System.currentTimeMillis() + 60000;
                        j99Var.C2 = -1;
                    }
                    if (j99Var.w0) {
                        j99Var.i1(u79Var);
                        break;
                    }
                }
                break;
        }
    }
}
