// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p49 implements shc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x49 b;
    public final /* synthetic */ String c;

    public /* synthetic */ p49(x49 x49Var, String str, byte b) {
        this.a = b;
        this.b = x49Var;
        this.c = str;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        x49 x49Var = this.b;
        i39 i39Var = (i39) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(x49Var.d, str)) {
                    boolean z = x49Var.u0 == null;
                    x49Var.u0 = i39Var;
                    if (!x49Var.w0) {
                        if (!z) {
                            x49Var.i1(i39Var);
                            break;
                        } else {
                            x49Var.t0.a(i39Var);
                            x49Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(x49Var.e, str)) {
                    x49Var.v0 = i39Var;
                    if (x49Var.w0 && x49Var.x0 && x49Var.B0) {
                        x49Var.B0 = false;
                        x49Var.A0 = System.currentTimeMillis() + 60000;
                        x49Var.C2 = -1;
                    }
                    if (x49Var.w0) {
                        x49Var.i1(i39Var);
                        break;
                    }
                }
                break;
        }
    }
}
