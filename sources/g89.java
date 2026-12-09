// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g89 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o89 b;
    public final /* synthetic */ String c;

    public /* synthetic */ g89(o89 o89Var, String str, byte b) {
        this.a = b;
        this.b = o89Var;
        this.c = str;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        o89 o89Var = this.b;
        a79 a79Var = (a79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(o89Var.d, str)) {
                    boolean z = o89Var.u0 == null;
                    o89Var.u0 = a79Var;
                    if (!o89Var.w0) {
                        if (!z) {
                            o89Var.i1(a79Var);
                            break;
                        } else {
                            o89Var.t0.a(a79Var);
                            o89Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(o89Var.e, str)) {
                    o89Var.v0 = a79Var;
                    if (o89Var.w0 && o89Var.x0 && o89Var.B0) {
                        o89Var.B0 = false;
                        o89Var.A0 = System.currentTimeMillis() + 60000;
                        o89Var.C2 = -1;
                    }
                    if (o89Var.w0) {
                        o89Var.i1(a79Var);
                        break;
                    }
                }
                break;
        }
    }
}
