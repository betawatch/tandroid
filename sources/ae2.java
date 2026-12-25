// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ae2 implements xz5 {
    public boolean a;
    public final /* synthetic */ x61 b;
    public final /* synthetic */ z61 c;

    public ae2(z61 z61Var, x61 x61Var) {
        this.c = z61Var;
        this.b = x61Var;
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
        vi9 vi9Var;
        en0 en0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof vi9;
            x61 x61Var = this.b;
            if (z && (en0Var = (vi9Var = (vi9) drawable).D0) != null && en0Var.h()) {
                vi9Var.C0 = new a12(this, x61Var, (byte) 28);
            } else {
                this.c.d();
                x61Var.run();
            }
        }
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
