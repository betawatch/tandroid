// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh9 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi9 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sh9(bi9 bi9Var, String str, byte b) {
        this.a = b;
        this.b = bi9Var;
        this.c = str;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        bi9 bi9Var = this.b;
        kg9 kg9Var = (kg9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(bi9Var.d, str)) {
                    boolean z = bi9Var.x0 == null;
                    bi9Var.x0 = kg9Var;
                    if (!bi9Var.z0) {
                        if (!z) {
                            bi9Var.i1(kg9Var);
                            break;
                        } else {
                            bi9Var.w0.a(kg9Var);
                            bi9Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(bi9Var.e, str)) {
                    bi9Var.y0 = kg9Var;
                    if (bi9Var.z0 && bi9Var.A0 && bi9Var.E0) {
                        bi9Var.E0 = false;
                        bi9Var.D0 = System.currentTimeMillis() + 60000;
                        bi9Var.F2 = -1;
                    }
                    if (bi9Var.z0) {
                        bi9Var.i1(kg9Var);
                        break;
                    }
                }
                break;
        }
    }
}
