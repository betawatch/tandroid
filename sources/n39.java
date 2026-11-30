// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n39 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v39 b;
    public final /* synthetic */ String c;

    public /* synthetic */ n39(v39 v39Var, String str, byte b) {
        this.a = b;
        this.b = v39Var;
        this.c = str;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        v39 v39Var = this.b;
        f29 f29Var = (f29) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(v39Var.d, str)) {
                    boolean z = v39Var.u0 == null;
                    v39Var.u0 = f29Var;
                    if (!v39Var.w0) {
                        if (!z) {
                            v39Var.i1(f29Var);
                            break;
                        } else {
                            v39Var.t0.a(f29Var);
                            v39Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(v39Var.e, str)) {
                    v39Var.v0 = f29Var;
                    if (v39Var.w0 && v39Var.x0 && v39Var.B0) {
                        v39Var.B0 = false;
                        v39Var.A0 = System.currentTimeMillis() + 60000;
                        v39Var.C2 = -1;
                    }
                    if (v39Var.w0) {
                        v39Var.i1(f29Var);
                        break;
                    }
                }
                break;
        }
    }
}
