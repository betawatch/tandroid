// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og9 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg9 b;
    public final /* synthetic */ String c;

    public /* synthetic */ og9(wg9 wg9Var, String str, byte b) {
        this.a = b;
        this.b = wg9Var;
        this.c = str;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        wg9 wg9Var = this.b;
        ff9 ff9Var = (ff9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(wg9Var.d, str)) {
                    boolean z = wg9Var.x0 == null;
                    wg9Var.x0 = ff9Var;
                    if (!wg9Var.z0) {
                        if (!z) {
                            wg9Var.i1(ff9Var);
                            break;
                        } else {
                            wg9Var.w0.a(ff9Var);
                            wg9Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(wg9Var.e, str)) {
                    wg9Var.y0 = ff9Var;
                    if (wg9Var.z0 && wg9Var.A0 && wg9Var.E0) {
                        wg9Var.E0 = false;
                        wg9Var.D0 = System.currentTimeMillis() + 60000;
                        wg9Var.F2 = -1;
                    }
                    if (wg9Var.z0) {
                        wg9Var.i1(ff9Var);
                        break;
                    }
                }
                break;
        }
    }
}
