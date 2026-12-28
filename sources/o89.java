// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o89 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w89 b;
    public final /* synthetic */ String c;

    public /* synthetic */ o89(w89 w89Var, String str, byte b) {
        this.a = b;
        this.b = w89Var;
        this.c = str;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        w89 w89Var = this.b;
        f79 f79Var = (f79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(w89Var.d, str)) {
                    boolean z = w89Var.x0 == null;
                    w89Var.x0 = f79Var;
                    if (!w89Var.z0) {
                        if (!z) {
                            w89Var.i1(f79Var);
                            break;
                        } else {
                            w89Var.w0.a(f79Var);
                            w89Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(w89Var.e, str)) {
                    w89Var.y0 = f79Var;
                    if (w89Var.z0 && w89Var.A0 && w89Var.E0) {
                        w89Var.E0 = false;
                        w89Var.D0 = System.currentTimeMillis() + 60000;
                        w89Var.F2 = -1;
                    }
                    if (w89Var.z0) {
                        w89Var.i1(f79Var);
                        break;
                    }
                }
                break;
        }
    }
}
