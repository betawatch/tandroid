// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class be2 implements b06 {
    public boolean a;
    public final /* synthetic */ z61 b;
    public final /* synthetic */ b71 c;

    public be2(b71 b71Var, z61 z61Var) {
        this.c = b71Var;
        this.b = z61Var;
    }

    @Override // b06
    public final void A(int i, Drawable drawable) {
        vj9 vj9Var;
        fn0 fn0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof vj9;
            z61 z61Var = this.b;
            if (z && (fn0Var = (vj9Var = (vj9) drawable).D0) != null && fn0Var.h()) {
                vj9Var.C0 = new c12(this, z61Var, (byte) 28);
            } else {
                this.c.d();
                z61Var.run();
            }
        }
    }

    @Override // b06
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // b06
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
