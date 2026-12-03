// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class lb2 implements hr5 {
    public boolean a;
    public final /* synthetic */ x41 b;
    public final /* synthetic */ z41 c;

    public lb2(z41 z41Var, x41 x41Var) {
        this.c = z41Var;
        this.b = x41Var;
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
        k79 k79Var;
        bl0 bl0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof k79;
            x41 x41Var = this.b;
            if (z && (bl0Var = (k79Var = (k79) drawable).C0) != null && bl0Var.h()) {
                k79Var.B0 = new fz1(this, x41Var, (byte) 27);
            } else {
                this.c.d();
                x41Var.run();
            }
        }
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
