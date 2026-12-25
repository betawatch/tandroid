// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg9 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bh9 b;
    public final /* synthetic */ String c;

    public /* synthetic */ tg9(bh9 bh9Var, String str, byte b) {
        this.a = b;
        this.b = bh9Var;
        this.c = str;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        bh9 bh9Var = this.b;
        kf9 kf9Var = (kf9) obj;
        switch (b) {
            case 0:
                if (TextUtils.equals(bh9Var.d, str)) {
                    boolean z = bh9Var.x0 == null;
                    bh9Var.x0 = kf9Var;
                    if (!bh9Var.z0) {
                        if (!z) {
                            bh9Var.i1(kf9Var);
                            break;
                        } else {
                            bh9Var.w0.a(kf9Var);
                            bh9Var.invalidate();
                            break;
                        }
                    }
                }
                break;
            default:
                if (TextUtils.equals(bh9Var.e, str)) {
                    bh9Var.y0 = kf9Var;
                    if (bh9Var.z0 && bh9Var.A0 && bh9Var.E0) {
                        bh9Var.E0 = false;
                        bh9Var.D0 = System.currentTimeMillis() + 60000;
                        bh9Var.F2 = -1;
                    }
                    if (bh9Var.z0) {
                        bh9Var.i1(kf9Var);
                        break;
                    }
                }
                break;
        }
    }
}
