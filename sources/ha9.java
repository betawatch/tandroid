// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ha9 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pa9 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ha9(pa9 pa9Var, String str, byte b) {
        this.a = b;
        this.b = pa9Var;
        this.c = str;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        pa9 pa9Var = this.b;
        z89 z89Var = (z89) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(pa9Var.d, str)) {
                    boolean z = pa9Var.x0 == null;
                    pa9Var.x0 = z89Var;
                    if (!pa9Var.z0) {
                        if (!z) {
                            pa9Var.i1(z89Var);
                            break;
                        } else {
                            pa9Var.w0.a(z89Var);
                            pa9Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(pa9Var.e, str)) {
                    pa9Var.y0 = z89Var;
                    if (pa9Var.z0 && pa9Var.A0 && pa9Var.E0) {
                        pa9Var.E0 = false;
                        pa9Var.D0 = System.currentTimeMillis() + 60000;
                        pa9Var.K2 = -1;
                    }
                    if (pa9Var.z0) {
                        pa9Var.i1(z89Var);
                        break;
                    }
                }
                break;
        }
    }
}
