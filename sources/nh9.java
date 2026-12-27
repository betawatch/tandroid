// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh9 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh9 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nh9(vh9 vh9Var, String str, byte b) {
        this.a = b;
        this.b = vh9Var;
        this.c = str;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        vh9 vh9Var = this.b;
        fg9 fg9Var = (fg9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(vh9Var.d, str)) {
                    boolean z = vh9Var.x0 == null;
                    vh9Var.x0 = fg9Var;
                    if (!vh9Var.z0) {
                        if (!z) {
                            vh9Var.i1(fg9Var);
                            break;
                        } else {
                            vh9Var.w0.a(fg9Var);
                            vh9Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(vh9Var.e, str)) {
                    vh9Var.y0 = fg9Var;
                    if (vh9Var.z0 && vh9Var.A0 && vh9Var.E0) {
                        vh9Var.E0 = false;
                        vh9Var.D0 = System.currentTimeMillis() + 60000;
                        vh9Var.F2 = -1;
                    }
                    if (vh9Var.z0) {
                        vh9Var.i1(fg9Var);
                        break;
                    }
                }
                break;
        }
    }
}
