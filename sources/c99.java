// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c99 implements zmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k99 b;
    public final /* synthetic */ String c;

    public /* synthetic */ c99(k99 k99Var, String str, byte b) {
        this.a = b;
        this.b = k99Var;
        this.c = str;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        k99 k99Var = this.b;
        v79 v79Var = (v79) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(k99Var.d, str)) {
                    boolean z = k99Var.u0 == null;
                    k99Var.u0 = v79Var;
                    if (!k99Var.w0) {
                        if (!z) {
                            k99Var.i1(v79Var);
                            break;
                        } else {
                            k99Var.t0.a(v79Var);
                            k99Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(k99Var.e, str)) {
                    k99Var.v0 = v79Var;
                    if (k99Var.w0 && k99Var.x0 && k99Var.B0) {
                        k99Var.B0 = false;
                        k99Var.A0 = System.currentTimeMillis() + 60000;
                        k99Var.C2 = -1;
                    }
                    if (k99Var.w0) {
                        k99Var.i1(v79Var);
                        break;
                    }
                }
                break;
        }
    }
}
