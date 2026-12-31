// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ja2 implements xq5 {
    public boolean a;
    public final /* synthetic */ f51 b;
    public final /* synthetic */ h51 c;

    public ja2(h51 h51Var, f51 f51Var) {
        this.c = h51Var;
        this.b = f51Var;
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
        a79 a79Var;
        zl0 zl0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof a79;
            f51 f51Var = this.b;
            if (z && (zl0Var = (a79Var = (a79) drawable).D0) != null && zl0Var.h()) {
                a79Var.C0 = new ay1(this, f51Var, (byte) 28);
            } else {
                this.c.d();
                f51Var.run();
            }
        }
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
