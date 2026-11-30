// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f29 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n29 b;
    public final /* synthetic */ String c;

    public /* synthetic */ f29(n29 n29Var, String str, byte b) {
        this.a = b;
        this.b = n29Var;
        this.c = str;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        n29 n29Var = this.b;
        y09 y09Var = (y09) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(n29Var.d, str)) {
                    boolean z = n29Var.u0 == null;
                    n29Var.u0 = y09Var;
                    if (!n29Var.w0) {
                        if (!z) {
                            n29Var.i1(y09Var);
                            break;
                        } else {
                            n29Var.t0.a(y09Var);
                            n29Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(n29Var.e, str)) {
                    n29Var.v0 = y09Var;
                    if (n29Var.w0 && n29Var.x0 && n29Var.B0) {
                        n29Var.B0 = false;
                        n29Var.A0 = System.currentTimeMillis() + 60000;
                        n29Var.C2 = -1;
                    }
                    if (n29Var.w0) {
                        n29Var.i1(y09Var);
                        break;
                    }
                }
                break;
        }
    }
}
